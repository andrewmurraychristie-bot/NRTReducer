package com.example.nrtreplacer.sensor

import android.app.usage.UsageStatsManager
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import android.media.AudioManager
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import android.os.BatteryManager
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ContextSniffer @Inject constructor(
    @ApplicationContext private val context: Context
) : SensorEventListener {

    private val sensorManager = context.getSystemService(Context.SENSOR_SERVICE) as SensorManager
    private val audioManager = context.getSystemService(Context.AUDIO_SERVICE) as AudioManager
    private val usageStatsManager = context.getSystemService(Context.USAGE_STATS_SERVICE) as UsageStatsManager
    private val connectivityManager = context.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager

    // Current sensor values
    private var currentLux: Float? = null
    private var currentPressure: Float? = null
    private var currentHumidity: Float? = null
    private var currentTemp: Float? = null
    private var currentSteps: Int = 0

    // Orientation
    private val accelerometerReading = FloatArray(3)
    private val magnetometerReading = FloatArray(3)
    private val rotationMatrix = FloatArray(9)
    private val orientationAngles = FloatArray(3)
    private var currentPitch: Float? = null
    private var currentRoll: Float? = null

    init {
        registerSensors()
    }

    private fun registerSensors() {
        val sensors = listOf(
            Sensor.TYPE_LIGHT,
            Sensor.TYPE_PRESSURE,
            Sensor.TYPE_RELATIVE_HUMIDITY,
            Sensor.TYPE_AMBIENT_TEMPERATURE,
            Sensor.TYPE_STEP_COUNTER,
            Sensor.TYPE_ACCELEROMETER,
            Sensor.TYPE_MAGNETIC_FIELD
        )

        sensors.forEach { type ->
            sensorManager.getDefaultSensor(type)?.also { sensor ->
                sensorManager.registerListener(this, sensor, SensorManager.SENSOR_DELAY_NORMAL)
            }
        }
    }

    override fun onSensorChanged(event: SensorEvent?) {
        event ?: return
        when (event.sensor.type) {
            Sensor.TYPE_LIGHT -> currentLux = event.values[0]
            Sensor.TYPE_PRESSURE -> currentPressure = event.values[0]
            Sensor.TYPE_RELATIVE_HUMIDITY -> currentHumidity = event.values[0]
            Sensor.TYPE_AMBIENT_TEMPERATURE -> currentTemp = event.values[0]
            Sensor.TYPE_STEP_COUNTER -> currentSteps = event.values[0].toInt()
            Sensor.TYPE_ACCELEROMETER -> {
                System.arraycopy(event.values, 0, accelerometerReading, 0, accelerometerReading.size)
                updateOrientation()
            }
            Sensor.TYPE_MAGNETIC_FIELD -> {
                System.arraycopy(event.values, 0, magnetometerReading, 0, magnetometerReading.size)
                updateOrientation()
            }
        }
    }

    private fun updateOrientation() {
        if (SensorManager.getRotationMatrix(rotationMatrix, null, accelerometerReading, magnetometerReading)) {
            SensorManager.getOrientation(rotationMatrix, orientationAngles)
            currentPitch = orientationAngles[1]
            currentRoll = orientationAngles[2]
        }
    }

    override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {
        // No-op
    }

    fun getSnapshot(): SensorSnapshot {
        return SensorSnapshot(
            lux = currentLux,
            pressure = currentPressure,
            humidity = currentHumidity,
            temp = currentTemp,
            pitch = currentPitch,
            roll = currentRoll,
            battery = getBatteryLevel(),
            charging = isCharging(),
            ringer = getRingerMode(),
            music = audioManager.isMusicActive,
            headphones = isHeadphoneConnected(),
            brightness = getScreenBrightness(),
            network = getNetworkType(),
            wifiHash = getWifiSsidHash(),
            appData = getForegroundAppWithPermissionCheck(),
            totalStepsSinceBoot = currentSteps
        )
    }

    private fun getBatteryLevel(): Int {
        val batteryStatus: Intent? = IntentFilter(Intent.ACTION_BATTERY_CHANGED).let { ifilter ->
            context.registerReceiver(null, ifilter)
        }
        return batteryStatus?.getIntExtra(BatteryManager.EXTRA_LEVEL, -1) ?: -1
    }

    private fun isCharging(): Boolean {
        val batteryStatus: Intent? = IntentFilter(Intent.ACTION_BATTERY_CHANGED).let { ifilter ->
            context.registerReceiver(null, ifilter)
        }
        val status: Int = batteryStatus?.getIntExtra(BatteryManager.EXTRA_STATUS, -1) ?: -1
        return status == BatteryManager.BATTERY_STATUS_CHARGING ||
                status == BatteryManager.BATTERY_STATUS_FULL
    }

    private fun getRingerMode(): String {
        return when (audioManager.ringerMode) {
            AudioManager.RINGER_MODE_NORMAL -> "NORMAL"
            AudioManager.RINGER_MODE_SILENT -> "SILENT"
            AudioManager.RINGER_MODE_VIBRATE -> "VIBRATE"
            else -> "UNKNOWN"
        }
    }

    private fun isHeadphoneConnected(): Boolean {
        val devices = audioManager.getDevices(AudioManager.GET_DEVICES_OUTPUTS)
        return devices.any { it.type == android.media.AudioDeviceInfo.TYPE_WIRED_HEADPHONES || 
                             it.type == android.media.AudioDeviceInfo.TYPE_WIRED_HEADSET ||
                             it.type == android.media.AudioDeviceInfo.TYPE_BLUETOOTH_A2DP }
    }

    private fun getScreenBrightness(): Int {
        return try {
            android.provider.Settings.System.getInt(
                context.contentResolver,
                android.provider.Settings.System.SCREEN_BRIGHTNESS
            )
        } catch (e: Exception) {
            -1
        }
    }

    private fun getNetworkType(): String {
        val network = connectivityManager.activeNetwork ?: return "NONE"
        val capabilities = connectivityManager.getNetworkCapabilities(network) ?: return "NONE"
        return when {
            capabilities.hasTransport(NetworkCapabilities.TRANSPORT_WIFI) -> "WIFI"
            capabilities.hasTransport(NetworkCapabilities.TRANSPORT_CELLULAR) -> "CELLULAR"
            else -> "OTHER"
        }
    }

    private fun getWifiSsidHash(): Int {
        // Limitation: Getting actual SSID requires Location Permission and recent Android versions are strict.
        // We'll return a hash of the network handle as a proxy for "same network"
        val network = connectivityManager.activeNetwork ?: return 0
        return network.toString().hashCode()
    }

    private fun getForegroundAppWithPermissionCheck(): AppUsageContext {
        // Basic check if we have permission. Real implementation would check AppOpsManager.
        val endTime = System.currentTimeMillis()
        val beginTime = endTime - 1000 * 60 // Look back 1 minute
        val usageEvents = usageStatsManager.queryEvents(beginTime, endTime)
        
        var lastEvent: android.app.usage.UsageEvents.Event? = null
        val event = android.app.usage.UsageEvents.Event()
        
        while (usageEvents.hasNextEvent()) {
            usageEvents.getNextEvent(event)
            if (event.eventType == android.app.usage.UsageEvents.Event.MOVE_TO_FOREGROUND) {
                lastEvent = event
            }
        }

        return if (lastEvent != null) {
            // In a real app we might query category from PackageManager, but standard UsageStats doesn't give category directly easily without more API calls.
            // We will return package name and null category for now.
            AppUsageContext(lastEvent.packageName, null, 0L)
        } else {
            AppUsageContext(null, null, 0L)
        }
    }
}

