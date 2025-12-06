package com.example.nrtreplacer.sensor;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b/\b\u0086\b\u0018\u00002\u00020\u0001B\u0091\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\f\u0012\u0006\u0010\u0010\u001a\u00020\f\u0012\u0006\u0010\u0011\u001a\u00020\n\u0012\u0006\u0010\u0012\u001a\u00020\u000e\u0012\u0006\u0010\u0013\u001a\u00020\n\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\n\u00a2\u0006\u0002\u0010\u0017J\u0010\u0010.\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010!J\t\u0010/\u001a\u00020\fH\u00c6\u0003J\t\u00100\u001a\u00020\fH\u00c6\u0003J\t\u00101\u001a\u00020\nH\u00c6\u0003J\t\u00102\u001a\u00020\u000eH\u00c6\u0003J\t\u00103\u001a\u00020\nH\u00c6\u0003J\t\u00104\u001a\u00020\u0015H\u00c6\u0003J\t\u00105\u001a\u00020\nH\u00c6\u0003J\u0010\u00106\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010!J\u0010\u00107\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010!J\u0010\u00108\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010!J\u0010\u00109\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010!J\u0010\u0010:\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010!J\t\u0010;\u001a\u00020\nH\u00c6\u0003J\t\u0010<\u001a\u00020\fH\u00c6\u0003J\t\u0010=\u001a\u00020\u000eH\u00c6\u0003J\u00ba\u0001\u0010>\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\f2\b\b\u0002\u0010\u0010\u001a\u00020\f2\b\b\u0002\u0010\u0011\u001a\u00020\n2\b\b\u0002\u0010\u0012\u001a\u00020\u000e2\b\b\u0002\u0010\u0013\u001a\u00020\n2\b\b\u0002\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\nH\u00c6\u0001\u00a2\u0006\u0002\u0010?J\u0013\u0010@\u001a\u00020\f2\b\u0010A\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010B\u001a\u00020\nH\u00d6\u0001J\t\u0010C\u001a\u00020\u000eH\u00d6\u0001R\u0011\u0010\u0014\u001a\u00020\u0015\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\t\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0011\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0011\u0010\u000b\u001a\u00020\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u0010\u001a\u00020\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001eR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\"\u001a\u0004\b \u0010!R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\"\u001a\u0004\b#\u0010!R\u0011\u0010\u000f\u001a\u00020\f\u00a2\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001eR\u0011\u0010\u0012\u001a\u00020\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\"\u001a\u0004\b\'\u0010!R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\"\u001a\u0004\b(\u0010!R\u0011\u0010\r\u001a\u00020\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b)\u0010&R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\"\u001a\u0004\b*\u0010!R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\"\u001a\u0004\b+\u0010!R\u0011\u0010\u0016\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001bR\u0011\u0010\u0013\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b-\u0010\u001b\u00a8\u0006D"}, d2 = {"Lcom/example/nrtreplacer/sensor/SensorSnapshot;", "", "lux", "", "pressure", "humidity", "temp", "pitch", "roll", "battery", "", "charging", "", "ringer", "", "music", "headphones", "brightness", "network", "wifiHash", "appData", "Lcom/example/nrtreplacer/sensor/AppUsageContext;", "totalStepsSinceBoot", "(Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;IZLjava/lang/String;ZZILjava/lang/String;ILcom/example/nrtreplacer/sensor/AppUsageContext;I)V", "getAppData", "()Lcom/example/nrtreplacer/sensor/AppUsageContext;", "getBattery", "()I", "getBrightness", "getCharging", "()Z", "getHeadphones", "getHumidity", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getLux", "getMusic", "getNetwork", "()Ljava/lang/String;", "getPitch", "getPressure", "getRinger", "getRoll", "getTemp", "getTotalStepsSinceBoot", "getWifiHash", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;IZLjava/lang/String;ZZILjava/lang/String;ILcom/example/nrtreplacer/sensor/AppUsageContext;I)Lcom/example/nrtreplacer/sensor/SensorSnapshot;", "equals", "other", "hashCode", "toString", "app_debug"})
public final class SensorSnapshot {
    @org.jetbrains.annotations.Nullable()
    private final java.lang.Float lux = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.Float pressure = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.Float humidity = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.Float temp = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.Float pitch = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.Float roll = null;
    private final int battery = 0;
    private final boolean charging = false;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String ringer = null;
    private final boolean music = false;
    private final boolean headphones = false;
    private final int brightness = 0;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String network = null;
    private final int wifiHash = 0;
    @org.jetbrains.annotations.NotNull()
    private final com.example.nrtreplacer.sensor.AppUsageContext appData = null;
    private final int totalStepsSinceBoot = 0;
    
    public SensorSnapshot(@org.jetbrains.annotations.Nullable()
    java.lang.Float lux, @org.jetbrains.annotations.Nullable()
    java.lang.Float pressure, @org.jetbrains.annotations.Nullable()
    java.lang.Float humidity, @org.jetbrains.annotations.Nullable()
    java.lang.Float temp, @org.jetbrains.annotations.Nullable()
    java.lang.Float pitch, @org.jetbrains.annotations.Nullable()
    java.lang.Float roll, int battery, boolean charging, @org.jetbrains.annotations.NotNull()
    java.lang.String ringer, boolean music, boolean headphones, int brightness, @org.jetbrains.annotations.NotNull()
    java.lang.String network, int wifiHash, @org.jetbrains.annotations.NotNull()
    com.example.nrtreplacer.sensor.AppUsageContext appData, int totalStepsSinceBoot) {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Float getLux() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Float getPressure() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Float getHumidity() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Float getTemp() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Float getPitch() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Float getRoll() {
        return null;
    }
    
    public final int getBattery() {
        return 0;
    }
    
    public final boolean getCharging() {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getRinger() {
        return null;
    }
    
    public final boolean getMusic() {
        return false;
    }
    
    public final boolean getHeadphones() {
        return false;
    }
    
    public final int getBrightness() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getNetwork() {
        return null;
    }
    
    public final int getWifiHash() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.example.nrtreplacer.sensor.AppUsageContext getAppData() {
        return null;
    }
    
    public final int getTotalStepsSinceBoot() {
        return 0;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Float component1() {
        return null;
    }
    
    public final boolean component10() {
        return false;
    }
    
    public final boolean component11() {
        return false;
    }
    
    public final int component12() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component13() {
        return null;
    }
    
    public final int component14() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.example.nrtreplacer.sensor.AppUsageContext component15() {
        return null;
    }
    
    public final int component16() {
        return 0;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Float component2() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Float component3() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Float component4() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Float component5() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Float component6() {
        return null;
    }
    
    public final int component7() {
        return 0;
    }
    
    public final boolean component8() {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component9() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.example.nrtreplacer.sensor.SensorSnapshot copy(@org.jetbrains.annotations.Nullable()
    java.lang.Float lux, @org.jetbrains.annotations.Nullable()
    java.lang.Float pressure, @org.jetbrains.annotations.Nullable()
    java.lang.Float humidity, @org.jetbrains.annotations.Nullable()
    java.lang.Float temp, @org.jetbrains.annotations.Nullable()
    java.lang.Float pitch, @org.jetbrains.annotations.Nullable()
    java.lang.Float roll, int battery, boolean charging, @org.jetbrains.annotations.NotNull()
    java.lang.String ringer, boolean music, boolean headphones, int brightness, @org.jetbrains.annotations.NotNull()
    java.lang.String network, int wifiHash, @org.jetbrains.annotations.NotNull()
    com.example.nrtreplacer.sensor.AppUsageContext appData, int totalStepsSinceBoot) {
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