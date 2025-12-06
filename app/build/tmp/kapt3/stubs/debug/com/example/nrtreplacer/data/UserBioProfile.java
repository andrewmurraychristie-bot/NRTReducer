package com.example.nrtreplacer.data;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b#\b\u0087\b\u0018\u00002\u00020\u0001Bu\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010\u00a2\u0006\u0002\u0010\u0011J\t\u0010\"\u001a\u00020\u0003H\u00c6\u0003J\t\u0010#\u001a\u00020\u0005H\u00c6\u0003J\t\u0010$\u001a\u00020\u0010H\u00c6\u0003J\t\u0010%\u001a\u00020\u0005H\u00c6\u0003J\t\u0010&\u001a\u00020\u0005H\u00c6\u0003J\u0010\u0010\'\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0015J\t\u0010(\u001a\u00020\u0003H\u00c6\u0003J\t\u0010)\u001a\u00020\u0005H\u00c6\u0003J\t\u0010*\u001a\u00020\u0005H\u00c6\u0003J\t\u0010+\u001a\u00020\u0005H\u00c6\u0003J\t\u0010,\u001a\u00020\rH\u00c6\u0003J~\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u0010H\u00c6\u0001\u00a2\u0006\u0002\u0010.J\u0013\u0010/\u001a\u00020\r2\b\u00100\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u00101\u001a\u00020\u0003H\u00d6\u0001J\t\u00102\u001a\u00020\u0010H\u00d6\u0001R\u0011\u0010\b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u000e\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\t\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0011\u0010\u000b\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0018R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0013R\u0011\u0010\f\u001a\u00020\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u001dR\u0011\u0010\n\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0018R\u0011\u0010\u000f\u001a\u00020\u0010\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0018\u00a8\u00063"}, d2 = {"Lcom/example/nrtreplacer/data/UserBioProfile;", "", "id", "", "weightKg", "", "currentKe", "avgWakeTimeMinutes", "avgMorningDuration", "cToxCeiling", "mecFloor", "confidenceScore", "isCalibrationMode", "", "baselineDailyCapMg", "wakeTime", "", "(IDDLjava/lang/Integer;IDDDZDLjava/lang/String;)V", "getAvgMorningDuration", "()I", "getAvgWakeTimeMinutes", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getBaselineDailyCapMg", "()D", "getCToxCeiling", "getConfidenceScore", "getCurrentKe", "getId", "()Z", "getMecFloor", "getWakeTime", "()Ljava/lang/String;", "getWeightKg", "component1", "component10", "component11", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(IDDLjava/lang/Integer;IDDDZDLjava/lang/String;)Lcom/example/nrtreplacer/data/UserBioProfile;", "equals", "other", "hashCode", "toString", "app_debug"})
@androidx.room.Entity(tableName = "user_bio_profile")
public final class UserBioProfile {
    @androidx.room.PrimaryKey()
    private final int id = 0;
    private final double weightKg = 0.0;
    private final double currentKe = 0.0;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.Integer avgWakeTimeMinutes = null;
    private final int avgMorningDuration = 0;
    private final double cToxCeiling = 0.0;
    private final double mecFloor = 0.0;
    private final double confidenceScore = 0.0;
    private final boolean isCalibrationMode = false;
    private final double baselineDailyCapMg = 0.0;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String wakeTime = null;
    
    public UserBioProfile(int id, double weightKg, double currentKe, @org.jetbrains.annotations.Nullable()
    java.lang.Integer avgWakeTimeMinutes, int avgMorningDuration, double cToxCeiling, double mecFloor, double confidenceScore, boolean isCalibrationMode, double baselineDailyCapMg, @org.jetbrains.annotations.NotNull()
    java.lang.String wakeTime) {
        super();
    }
    
    public final int getId() {
        return 0;
    }
    
    public final double getWeightKg() {
        return 0.0;
    }
    
    public final double getCurrentKe() {
        return 0.0;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Integer getAvgWakeTimeMinutes() {
        return null;
    }
    
    public final int getAvgMorningDuration() {
        return 0;
    }
    
    public final double getCToxCeiling() {
        return 0.0;
    }
    
    public final double getMecFloor() {
        return 0.0;
    }
    
    public final double getConfidenceScore() {
        return 0.0;
    }
    
    public final boolean isCalibrationMode() {
        return false;
    }
    
    public final double getBaselineDailyCapMg() {
        return 0.0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getWakeTime() {
        return null;
    }
    
    public UserBioProfile() {
        super();
    }
    
    public final int component1() {
        return 0;
    }
    
    public final double component10() {
        return 0.0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component11() {
        return null;
    }
    
    public final double component2() {
        return 0.0;
    }
    
    public final double component3() {
        return 0.0;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Integer component4() {
        return null;
    }
    
    public final int component5() {
        return 0;
    }
    
    public final double component6() {
        return 0.0;
    }
    
    public final double component7() {
        return 0.0;
    }
    
    public final double component8() {
        return 0.0;
    }
    
    public final boolean component9() {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.example.nrtreplacer.data.UserBioProfile copy(int id, double weightKg, double currentKe, @org.jetbrains.annotations.Nullable()
    java.lang.Integer avgWakeTimeMinutes, int avgMorningDuration, double cToxCeiling, double mecFloor, double confidenceScore, boolean isCalibrationMode, double baselineDailyCapMg, @org.jetbrains.annotations.NotNull()
    java.lang.String wakeTime) {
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