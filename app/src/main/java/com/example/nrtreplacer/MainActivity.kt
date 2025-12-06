package com.example.nrtreplacer

import android.app.AppOpsManager
import android.content.Context
import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.provider.Settings
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.preference.PreferenceManager
import com.example.nrtreplacer.ui.HomeScreen
import com.example.nrtreplacer.ui.theme.AshKickerTheme
import dagger.hilt.android.AndroidEntryPoint
import org.osmdroid.config.Configuration
import org.osmdroid.tileprovider.tilesource.TileSourceFactory
import org.osmdroid.views.MapView

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    private lateinit var map: MapView
    private var isCheckingPermissions = false

    // The Hardline List
    private val requiredPermissions = mutableListOf(
        android.Manifest.permission.ACCESS_FINE_LOCATION,
        android.Manifest.permission.ACCESS_COARSE_LOCATION,
        android.Manifest.permission.ACCESS_WIFI_STATE,
        android.Manifest.permission.ACTIVITY_RECOGNITION
    ).apply {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            add(android.Manifest.permission.POST_NOTIFICATIONS)
        }
    }.toTypedArray()

    private val permissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) { result ->
        if (result.containsValue(false)) {
            // Hardline: Close if denied
            Toast.makeText(this, "AshKicker requires full sensor access.", Toast.LENGTH_LONG).show()
            finish()
        } else {
            checkSpecialPermissions()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        Configuration.getInstance().load(applicationContext, PreferenceManager.getDefaultSharedPreferences(applicationContext))
        
        map = MapView(this)
        map.setTileSource(TileSourceFactory.MAPNIK)
        map.setMultiTouchControls(true)
        
        setContent {
            AshKickerTheme {
                HomeScreen(mapView = map)
            }
        }
        
        // Initial Check
        checkSensorsAndPermissions()
    }

    override fun onResume() {
        super.onResume()
        map.onResume()
        if (!isCheckingPermissions) {
            checkSensorsAndPermissions()
        }
    }

    override fun onPause() {
        super.onPause()
        map.onPause()
    }

    private fun checkSensorsAndPermissions() {
        isCheckingPermissions = true
        permissionLauncher.launch(requiredPermissions)
    }

    private fun checkSpecialPermissions() {
        if (!hasUsageStatsPermission()) {
            showUsageAccessDialog()
        } else {
            isCheckingPermissions = false
            // Start Service ONLY after full compliance
            startPacerService()
        }
    }

    private fun showUsageAccessDialog() {
        android.app.AlertDialog.Builder(this)
            .setTitle("Usage Access Required")
            .setMessage("NRTReplacer needs to see which apps you are using to identify triggers (e.g. Doomscrolling).\n\n1. Tap 'Open Settings'\n2. Find 'NRTReplacer'\n3. Toggle ON")
            .setCancelable(false)
            .setPositiveButton("Open Settings") { _, _ ->
                try {
                    startActivity(Intent(Settings.ACTION_USAGE_ACCESS_SETTINGS))
                } catch (e: Exception) {
                    Toast.makeText(this, "Error opening settings", Toast.LENGTH_LONG).show()
                }
            }
            .setNegativeButton("Exit") { _, _ -> finish() }
            .show()
    }

    private fun hasUsageStatsPermission(): Boolean {
        val appOps = getSystemService(Context.APP_OPS_SERVICE) as AppOpsManager
        val mode = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            appOps.unsafeCheckOpNoThrow(
                AppOpsManager.OPSTR_GET_USAGE_STATS,
                android.os.Process.myUid(),
                packageName
            )
        } else {
            appOps.checkOpNoThrow(
                AppOpsManager.OPSTR_GET_USAGE_STATS,
                android.os.Process.myUid(),
                packageName
            )
        }
        return mode == AppOpsManager.MODE_ALLOWED
    }

    private fun startPacerService() {
        val intent = Intent(this, com.example.nrtreplacer.service.PacerService::class.java)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            startForegroundService(intent)
        } else {
            startService(intent)
        }
    }
}

