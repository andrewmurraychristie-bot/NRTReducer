package com.example.nrtreplacer.data;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b`\b\u0087\b\u0018\u00002\u00020\u0001B\u00c9\u0002\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\u0006\u0010\u0015\u001a\u00020\u0006\u0012\u0006\u0010\u0016\u001a\u00020\u0006\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0013\u0012\u0006\u0010\u001d\u001a\u00020\u0006\u0012\u0006\u0010\u001e\u001a\u00020\u001f\u0012\u0006\u0010 \u001a\u00020\u0006\u0012\u0006\u0010!\u001a\u00020\"\u0012\u0006\u0010#\u001a\u00020\u001f\u0012\u0006\u0010$\u001a\u00020\u001f\u0012\u0006\u0010%\u001a\u00020\"\u0012\u0006\u0010&\u001a\u00020\u0006\u0012\b\u0010\'\u001a\u0004\u0018\u00010\"\u0012\b\u0010(\u001a\u0004\u0018\u00010\"\u0012\b\u0010)\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010*\u001a\u00020+\u0012\b\b\u0002\u0010,\u001a\u00020\f\u0012\b\b\u0002\u0010-\u001a\u00020\"\u00a2\u0006\u0002\u0010.J\t\u0010a\u001a\u00020\u0003H\u00c6\u0003J\u0010\u0010b\u001a\u0004\u0018\u00010\fH\u00c6\u0003\u00a2\u0006\u0002\u00102J\u0010\u0010c\u001a\u0004\u0018\u00010\fH\u00c6\u0003\u00a2\u0006\u0002\u00102J\u0010\u0010d\u001a\u0004\u0018\u00010\fH\u00c6\u0003\u00a2\u0006\u0002\u00102J\u0010\u0010e\u001a\u0004\u0018\u00010\u0013H\u00c6\u0003\u00a2\u0006\u0002\u00105J\u0010\u0010f\u001a\u0004\u0018\u00010\u0013H\u00c6\u0003\u00a2\u0006\u0002\u00105J\t\u0010g\u001a\u00020\u0006H\u00c6\u0003J\t\u0010h\u001a\u00020\u0006H\u00c6\u0003J\u0010\u0010i\u001a\u0004\u0018\u00010\u0013H\u00c6\u0003\u00a2\u0006\u0002\u00105J\u0010\u0010j\u001a\u0004\u0018\u00010\u0013H\u00c6\u0003\u00a2\u0006\u0002\u00105J\u0010\u0010k\u001a\u0004\u0018\u00010\u0013H\u00c6\u0003\u00a2\u0006\u0002\u00105J\t\u0010l\u001a\u00020\u0003H\u00c6\u0003J\u0010\u0010m\u001a\u0004\u0018\u00010\u0013H\u00c6\u0003\u00a2\u0006\u0002\u00105J\u0010\u0010n\u001a\u0004\u0018\u00010\u0013H\u00c6\u0003\u00a2\u0006\u0002\u00105J\u0010\u0010o\u001a\u0004\u0018\u00010\u0013H\u00c6\u0003\u00a2\u0006\u0002\u00105J\t\u0010p\u001a\u00020\u0006H\u00c6\u0003J\t\u0010q\u001a\u00020\u001fH\u00c6\u0003J\t\u0010r\u001a\u00020\u0006H\u00c6\u0003J\t\u0010s\u001a\u00020\"H\u00c6\u0003J\t\u0010t\u001a\u00020\u001fH\u00c6\u0003J\t\u0010u\u001a\u00020\u001fH\u00c6\u0003J\t\u0010v\u001a\u00020\"H\u00c6\u0003J\t\u0010w\u001a\u00020\u0006H\u00c6\u0003J\t\u0010x\u001a\u00020\u0006H\u00c6\u0003J\u000b\u0010y\u001a\u0004\u0018\u00010\"H\u00c6\u0003J\u000b\u0010z\u001a\u0004\u0018\u00010\"H\u00c6\u0003J\u0010\u0010{\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010AJ\t\u0010|\u001a\u00020+H\u00c6\u0003J\t\u0010}\u001a\u00020\fH\u00c6\u0003J\t\u0010~\u001a\u00020\"H\u00c6\u0003J\t\u0010\u007f\u001a\u00020\u0006H\u00c6\u0003J\n\u0010\u0080\u0001\u001a\u00020\u0006H\u00c6\u0003J\n\u0010\u0081\u0001\u001a\u00020\nH\u00c6\u0003J\n\u0010\u0082\u0001\u001a\u00020\fH\u00c6\u0003J\n\u0010\u0083\u0001\u001a\u00020\fH\u00c6\u0003J\n\u0010\u0084\u0001\u001a\u00020\u0003H\u00c6\u0003J\u0094\u0003\u0010\u0085\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u00062\b\b\u0002\u0010\u0016\u001a\u00020\u00062\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u001d\u001a\u00020\u00062\b\b\u0002\u0010\u001e\u001a\u00020\u001f2\b\b\u0002\u0010 \u001a\u00020\u00062\b\b\u0002\u0010!\u001a\u00020\"2\b\b\u0002\u0010#\u001a\u00020\u001f2\b\b\u0002\u0010$\u001a\u00020\u001f2\b\b\u0002\u0010%\u001a\u00020\"2\b\b\u0002\u0010&\u001a\u00020\u00062\n\b\u0002\u0010\'\u001a\u0004\u0018\u00010\"2\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\"2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010*\u001a\u00020+2\b\b\u0002\u0010,\u001a\u00020\f2\b\b\u0002\u0010-\u001a\u00020\"H\u00c6\u0001\u00a2\u0006\u0003\u0010\u0086\u0001J\u0015\u0010\u0087\u0001\u001a\u00020\u001f2\t\u0010\u0088\u0001\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\n\u0010\u0089\u0001\u001a\u00020\u0006H\u00d6\u0001J\n\u0010\u008a\u0001\u001a\u00020\"H\u00d6\u0001R\u0011\u0010\u0015\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0015\u0010\u0011\u001a\u0004\u0018\u00010\f\u00a2\u0006\n\n\u0002\u00103\u001a\u0004\b1\u00102R\u0015\u0010\u0019\u001a\u0004\u0018\u00010\u0013\u00a2\u0006\n\n\u0002\u00106\u001a\u0004\b4\u00105R\u0011\u0010\u001d\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b7\u00100R\u0011\u0010,\u001a\u00020\f\u00a2\u0006\b\n\u0000\u001a\u0004\b8\u00109R\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b:\u00100R\u0015\u0010\u0017\u001a\u0004\u0018\u00010\u0013\u00a2\u0006\n\n\u0002\u00106\u001a\u0004\b;\u00105R\u0015\u0010\u0018\u001a\u0004\u0018\u00010\u0013\u00a2\u0006\n\n\u0002\u00106\u001a\u0004\b<\u00105R\u0013\u0010\'\u001a\u0004\u0018\u00010\"\u00a2\u0006\b\n\u0000\u001a\u0004\b=\u0010>R\u0013\u0010(\u001a\u0004\u0018\u00010\"\u00a2\u0006\b\n\u0000\u001a\u0004\b?\u0010>R\u0015\u0010)\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010B\u001a\u0004\b@\u0010AR\u0015\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u00a2\u0006\n\n\u0002\u00106\u001a\u0004\bC\u00105R\u0011\u0010$\u001a\u00020\u001f\u00a2\u0006\b\n\u0000\u001a\u0004\bD\u0010ER\u0011\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\bF\u00100R\u0015\u0010\u001b\u001a\u0004\u0018\u00010\u0013\u00a2\u0006\n\n\u0002\u00106\u001a\u0004\bG\u00105R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bH\u0010IR\u0011\u0010\u001e\u001a\u00020\u001f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010ER\u0011\u0010\r\u001a\u00020\f\u00a2\u0006\b\n\u0000\u001a\u0004\bJ\u00109R\u0011\u0010-\u001a\u00020\"\u00a2\u0006\b\n\u0000\u001a\u0004\bK\u0010>R\u0015\u0010\u000f\u001a\u0004\u0018\u00010\f\u00a2\u0006\n\n\u0002\u00103\u001a\u0004\bL\u00102R\u0015\u0010\u0010\u001a\u0004\u0018\u00010\f\u00a2\u0006\n\n\u0002\u00103\u001a\u0004\bM\u00102R\u0011\u0010\b\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\bN\u00100R\u0011\u0010#\u001a\u00020\u001f\u00a2\u0006\b\n\u0000\u001a\u0004\bO\u0010ER\u0011\u0010%\u001a\u00020\"\u00a2\u0006\b\n\u0000\u001a\u0004\bP\u0010>R\u0011\u0010*\u001a\u00020+\u00a2\u0006\b\n\u0000\u001a\u0004\bQ\u0010RR\u0011\u0010\u000b\u001a\u00020\f\u00a2\u0006\b\n\u0000\u001a\u0004\bS\u00109R\u0015\u0010\u001a\u001a\u0004\u0018\u00010\u0013\u00a2\u0006\n\n\u0002\u00106\u001a\u0004\bT\u00105R\u0011\u0010!\u001a\u00020\"\u00a2\u0006\b\n\u0000\u001a\u0004\bU\u0010>R\u0011\u0010 \u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\bV\u00100R\u0011\u0010W\u001a\u00020\u00038F\u00a2\u0006\u0006\u001a\u0004\bX\u0010IR\u0015\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u00a2\u0006\n\n\u0002\u00106\u001a\u0004\bY\u00105R\u0011\u0010\u0016\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\bZ\u00100R\u0015\u0010\u001c\u001a\u0004\u0018\u00010\u0013\u00a2\u0006\n\n\u0002\u00106\u001a\u0004\b[\u00105R\u0011\u0010\u000e\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\\\u0010IR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b]\u0010IR\u0011\u0010\t\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b^\u0010_R\u0011\u0010&\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b`\u00100\u00a8\u0006\u008b\u0001"}, d2 = {"Lcom/example/nrtreplacer/data/EventLog;", "", "id", "", "timestamp", "dayOfWeek", "", "hourOfDay", "minutesFromWake", "type", "Lcom/example/nrtreplacer/data/EventType;", "predictedCp", "", "keSnapshot", "timeSinceLastDose", "latitude", "longitude", "altitude", "gpsAccuracy", "", "speed", "activityType", "stepCount", "devicePitch", "deviceRoll", "ambientLux", "pressureHpa", "humidityPct", "temperatureC", "batteryLevel", "isCharging", "", "screenBrightness", "ringerMode", "", "musicActive", "headphoneConnected", "networkType", "wifiSsidHash", "foregroundApp", "foregroundAppCategory", "foregroundAppUsageTime", "paradoxReason", "Lcom/example/nrtreplacer/data/ParadoxReason;", "bioavailabilityScalar", "label", "(JJIIILcom/example/nrtreplacer/data/EventType;DDJLjava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Float;Ljava/lang/Float;IILjava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;IZILjava/lang/String;ZZLjava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/Long;Lcom/example/nrtreplacer/data/ParadoxReason;DLjava/lang/String;)V", "getActivityType", "()I", "getAltitude", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getAmbientLux", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getBatteryLevel", "getBioavailabilityScalar", "()D", "getDayOfWeek", "getDevicePitch", "getDeviceRoll", "getForegroundApp", "()Ljava/lang/String;", "getForegroundAppCategory", "getForegroundAppUsageTime", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getGpsAccuracy", "getHeadphoneConnected", "()Z", "getHourOfDay", "getHumidityPct", "getId", "()J", "getKeSnapshot", "getLabel", "getLatitude", "getLongitude", "getMinutesFromWake", "getMusicActive", "getNetworkType", "getParadoxReason", "()Lcom/example/nrtreplacer/data/ParadoxReason;", "getPredictedCp", "getPressureHpa", "getRingerMode", "getScreenBrightness", "secondsFromWeekStart", "getSecondsFromWeekStart", "getSpeed", "getStepCount", "getTemperatureC", "getTimeSinceLastDose", "getTimestamp", "getType", "()Lcom/example/nrtreplacer/data/EventType;", "getWifiSsidHash", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component3", "component30", "component31", "component32", "component33", "component34", "component35", "component36", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(JJIIILcom/example/nrtreplacer/data/EventType;DDJLjava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Float;Ljava/lang/Float;IILjava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;IZILjava/lang/String;ZZLjava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/Long;Lcom/example/nrtreplacer/data/ParadoxReason;DLjava/lang/String;)Lcom/example/nrtreplacer/data/EventLog;", "equals", "other", "hashCode", "toString", "app_debug"})
@androidx.room.Entity(tableName = "event_log")
public final class EventLog {
    @androidx.room.PrimaryKey(autoGenerate = true)
    private final long id = 0L;
    private final long timestamp = 0L;
    private final int dayOfWeek = 0;
    private final int hourOfDay = 0;
    private final int minutesFromWake = 0;
    @org.jetbrains.annotations.NotNull()
    private final com.example.nrtreplacer.data.EventType type = null;
    private final double predictedCp = 0.0;
    private final double keSnapshot = 0.0;
    private final long timeSinceLastDose = 0L;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.Double latitude = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.Double longitude = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.Double altitude = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.Float gpsAccuracy = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.Float speed = null;
    private final int activityType = 0;
    private final int stepCount = 0;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.Float devicePitch = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.Float deviceRoll = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.Float ambientLux = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.Float pressureHpa = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.Float humidityPct = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.Float temperatureC = null;
    private final int batteryLevel = 0;
    private final boolean isCharging = false;
    private final int screenBrightness = 0;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String ringerMode = null;
    private final boolean musicActive = false;
    private final boolean headphoneConnected = false;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String networkType = null;
    private final int wifiSsidHash = 0;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String foregroundApp = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String foregroundAppCategory = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.Long foregroundAppUsageTime = null;
    @org.jetbrains.annotations.NotNull()
    private final com.example.nrtreplacer.data.ParadoxReason paradoxReason = null;
    private final double bioavailabilityScalar = 0.0;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String label = null;
    
    public EventLog(long id, long timestamp, int dayOfWeek, int hourOfDay, int minutesFromWake, @org.jetbrains.annotations.NotNull()
    com.example.nrtreplacer.data.EventType type, double predictedCp, double keSnapshot, long timeSinceLastDose, @org.jetbrains.annotations.Nullable()
    java.lang.Double latitude, @org.jetbrains.annotations.Nullable()
    java.lang.Double longitude, @org.jetbrains.annotations.Nullable()
    java.lang.Double altitude, @org.jetbrains.annotations.Nullable()
    java.lang.Float gpsAccuracy, @org.jetbrains.annotations.Nullable()
    java.lang.Float speed, int activityType, int stepCount, @org.jetbrains.annotations.Nullable()
    java.lang.Float devicePitch, @org.jetbrains.annotations.Nullable()
    java.lang.Float deviceRoll, @org.jetbrains.annotations.Nullable()
    java.lang.Float ambientLux, @org.jetbrains.annotations.Nullable()
    java.lang.Float pressureHpa, @org.jetbrains.annotations.Nullable()
    java.lang.Float humidityPct, @org.jetbrains.annotations.Nullable()
    java.lang.Float temperatureC, int batteryLevel, boolean isCharging, int screenBrightness, @org.jetbrains.annotations.NotNull()
    java.lang.String ringerMode, boolean musicActive, boolean headphoneConnected, @org.jetbrains.annotations.NotNull()
    java.lang.String networkType, int wifiSsidHash, @org.jetbrains.annotations.Nullable()
    java.lang.String foregroundApp, @org.jetbrains.annotations.Nullable()
    java.lang.String foregroundAppCategory, @org.jetbrains.annotations.Nullable()
    java.lang.Long foregroundAppUsageTime, @org.jetbrains.annotations.NotNull()
    com.example.nrtreplacer.data.ParadoxReason paradoxReason, double bioavailabilityScalar, @org.jetbrains.annotations.NotNull()
    java.lang.String label) {
        super();
    }
    
    public final long getId() {
        return 0L;
    }
    
    public final long getTimestamp() {
        return 0L;
    }
    
    public final int getDayOfWeek() {
        return 0;
    }
    
    public final int getHourOfDay() {
        return 0;
    }
    
    public final int getMinutesFromWake() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.example.nrtreplacer.data.EventType getType() {
        return null;
    }
    
    public final double getPredictedCp() {
        return 0.0;
    }
    
    public final double getKeSnapshot() {
        return 0.0;
    }
    
    public final long getTimeSinceLastDose() {
        return 0L;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Double getLatitude() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Double getLongitude() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Double getAltitude() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Float getGpsAccuracy() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Float getSpeed() {
        return null;
    }
    
    public final int getActivityType() {
        return 0;
    }
    
    public final int getStepCount() {
        return 0;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Float getDevicePitch() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Float getDeviceRoll() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Float getAmbientLux() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Float getPressureHpa() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Float getHumidityPct() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Float getTemperatureC() {
        return null;
    }
    
    public final int getBatteryLevel() {
        return 0;
    }
    
    public final boolean isCharging() {
        return false;
    }
    
    public final int getScreenBrightness() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getRingerMode() {
        return null;
    }
    
    public final boolean getMusicActive() {
        return false;
    }
    
    public final boolean getHeadphoneConnected() {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getNetworkType() {
        return null;
    }
    
    public final int getWifiSsidHash() {
        return 0;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getForegroundApp() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getForegroundAppCategory() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Long getForegroundAppUsageTime() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.example.nrtreplacer.data.ParadoxReason getParadoxReason() {
        return null;
    }
    
    public final double getBioavailabilityScalar() {
        return 0.0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getLabel() {
        return null;
    }
    
    public final long getSecondsFromWeekStart() {
        return 0L;
    }
    
    public final long component1() {
        return 0L;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Double component10() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Double component11() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Double component12() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Float component13() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Float component14() {
        return null;
    }
    
    public final int component15() {
        return 0;
    }
    
    public final int component16() {
        return 0;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Float component17() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Float component18() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Float component19() {
        return null;
    }
    
    public final long component2() {
        return 0L;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Float component20() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Float component21() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Float component22() {
        return null;
    }
    
    public final int component23() {
        return 0;
    }
    
    public final boolean component24() {
        return false;
    }
    
    public final int component25() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component26() {
        return null;
    }
    
    public final boolean component27() {
        return false;
    }
    
    public final boolean component28() {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component29() {
        return null;
    }
    
    public final int component3() {
        return 0;
    }
    
    public final int component30() {
        return 0;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component31() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component32() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Long component33() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.example.nrtreplacer.data.ParadoxReason component34() {
        return null;
    }
    
    public final double component35() {
        return 0.0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component36() {
        return null;
    }
    
    public final int component4() {
        return 0;
    }
    
    public final int component5() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.example.nrtreplacer.data.EventType component6() {
        return null;
    }
    
    public final double component7() {
        return 0.0;
    }
    
    public final double component8() {
        return 0.0;
    }
    
    public final long component9() {
        return 0L;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.example.nrtreplacer.data.EventLog copy(long id, long timestamp, int dayOfWeek, int hourOfDay, int minutesFromWake, @org.jetbrains.annotations.NotNull()
    com.example.nrtreplacer.data.EventType type, double predictedCp, double keSnapshot, long timeSinceLastDose, @org.jetbrains.annotations.Nullable()
    java.lang.Double latitude, @org.jetbrains.annotations.Nullable()
    java.lang.Double longitude, @org.jetbrains.annotations.Nullable()
    java.lang.Double altitude, @org.jetbrains.annotations.Nullable()
    java.lang.Float gpsAccuracy, @org.jetbrains.annotations.Nullable()
    java.lang.Float speed, int activityType, int stepCount, @org.jetbrains.annotations.Nullable()
    java.lang.Float devicePitch, @org.jetbrains.annotations.Nullable()
    java.lang.Float deviceRoll, @org.jetbrains.annotations.Nullable()
    java.lang.Float ambientLux, @org.jetbrains.annotations.Nullable()
    java.lang.Float pressureHpa, @org.jetbrains.annotations.Nullable()
    java.lang.Float humidityPct, @org.jetbrains.annotations.Nullable()
    java.lang.Float temperatureC, int batteryLevel, boolean isCharging, int screenBrightness, @org.jetbrains.annotations.NotNull()
    java.lang.String ringerMode, boolean musicActive, boolean headphoneConnected, @org.jetbrains.annotations.NotNull()
    java.lang.String networkType, int wifiSsidHash, @org.jetbrains.annotations.Nullable()
    java.lang.String foregroundApp, @org.jetbrains.annotations.Nullable()
    java.lang.String foregroundAppCategory, @org.jetbrains.annotations.Nullable()
    java.lang.Long foregroundAppUsageTime, @org.jetbrains.annotations.NotNull()
    com.example.nrtreplacer.data.ParadoxReason paradoxReason, double bioavailabilityScalar, @org.jetbrains.annotations.NotNull()
    java.lang.String label) {
        return null;
    }
    
    @java.lang.Override()
    public boolean equals(@org.jetbrains.annotations.Nullable()
    java.lang.Object other) {
        return false;
    }
    
    @java.lang.Override()
    public int hashCode() {
        return 0;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public java.lang.String toString() {
        return null;
    }
}