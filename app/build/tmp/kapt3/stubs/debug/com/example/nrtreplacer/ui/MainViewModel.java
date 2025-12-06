package com.example.nrtreplacer.ui;

import android.content.Context;
import android.widget.Toast;
import androidx.lifecycle.ViewModel;
import com.example.nrtreplacer.core.DataSeeder;
import com.example.nrtreplacer.core.PharmacokineticEngine;
import com.example.nrtreplacer.core.SpatioTemporalManager;
import com.example.nrtreplacer.data.AppDatabase;
import com.example.nrtreplacer.data.EventLog;
import com.example.nrtreplacer.data.EventType;
import com.example.nrtreplacer.data.LocationRepository;
import com.example.nrtreplacer.data.UserBioProfile;
import com.example.nrtreplacer.domain.NightlyAnalyst;
import com.example.nrtreplacer.service.PacerService;
import dagger.hilt.android.lifecycle.HiltViewModel;
import dagger.hilt.android.qualifiers.ApplicationContext;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import javax.inject.Inject;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0001\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\u000e\u00105\u001a\u000206H\u0082@\u00a2\u0006\u0002\u00107J\u0006\u00108\u001a\u000206J\u0006\u00109\u001a\u000206J\u0006\u0010:\u001a\u000206J\u0006\u0010;\u001a\u000206J\u0006\u0010<\u001a\u000206J\u000e\u0010=\u001a\u0002062\u0006\u0010>\u001a\u00020?J\b\u0010@\u001a\u000206H\u0002J\u0010\u0010A\u001a\u0002062\u0006\u0010B\u001a\u00020CH\u0002R\u001a\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\u0014\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00100\u0014\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001e\u0010\u0019\u001a\u00020\u001a8\u0006@\u0006X\u0087.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001d\u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\r0\u0014\u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0016R)\u0010\"\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u00100#0\r0\f\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001e\u0010\'\u001a\u00020(8\u0006@\u0006X\u0087.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u001e\u0010-\u001a\u00020.8\u0006@\u0006X\u0087.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u0019\u00103\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0014\u00a2\u0006\b\n\u0000\u001a\u0004\b4\u0010\u0016\u00a8\u0006D"}, d2 = {"Lcom/example/nrtreplacer/ui/MainViewModel;", "Landroidx/lifecycle/ViewModel;", "database", "Lcom/example/nrtreplacer/data/AppDatabase;", "locationRepository", "Lcom/example/nrtreplacer/data/LocationRepository;", "dataSeeder", "Lcom/example/nrtreplacer/core/DataSeeder;", "context", "Landroid/content/Context;", "(Lcom/example/nrtreplacer/data/AppDatabase;Lcom/example/nrtreplacer/data/LocationRepository;Lcom/example/nrtreplacer/core/DataSeeder;Landroid/content/Context;)V", "_clusters", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "Lcom/example/nrtreplacer/data/SpatioTemporalCluster;", "_currentCp", "", "_userProfile", "Lcom/example/nrtreplacer/data/UserBioProfile;", "clusters", "Lkotlinx/coroutines/flow/StateFlow;", "getClusters", "()Lkotlinx/coroutines/flow/StateFlow;", "currentCp", "getCurrentCp", "engine", "Lcom/example/nrtreplacer/core/PharmacokineticEngine;", "getEngine", "()Lcom/example/nrtreplacer/core/PharmacokineticEngine;", "setEngine", "(Lcom/example/nrtreplacer/core/PharmacokineticEngine;)V", "events", "Lcom/example/nrtreplacer/data/EventLog;", "getEvents", "graphPoints", "Lkotlin/Pair;", "", "getGraphPoints", "()Lkotlinx/coroutines/flow/MutableStateFlow;", "nightlyAnalyst", "Lcom/example/nrtreplacer/domain/NightlyAnalyst;", "getNightlyAnalyst", "()Lcom/example/nrtreplacer/domain/NightlyAnalyst;", "setNightlyAnalyst", "(Lcom/example/nrtreplacer/domain/NightlyAnalyst;)V", "spatioTemporalManager", "Lcom/example/nrtreplacer/core/SpatioTemporalManager;", "getSpatioTemporalManager", "()Lcom/example/nrtreplacer/core/SpatioTemporalManager;", "setSpatioTemporalManager", "(Lcom/example/nrtreplacer/core/SpatioTemporalManager;)V", "userProfile", "getUserProfile", "calculateCurrentCp", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearData", "logNrt", "logSmoke", "refreshClusters", "runNightlyAnalysis", "seedData", "months", "", "startCpTicker", "triggerServiceAction", "type", "Lcom/example/nrtreplacer/data/EventType;", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class MainViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.example.nrtreplacer.data.AppDatabase database = null;
    @org.jetbrains.annotations.NotNull()
    private final com.example.nrtreplacer.data.LocationRepository locationRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.example.nrtreplacer.core.DataSeeder dataSeeder = null;
    @org.jetbrains.annotations.NotNull()
    private final android.content.Context context = null;
    @javax.inject.Inject()
    public com.example.nrtreplacer.core.PharmacokineticEngine engine;
    @javax.inject.Inject()
    public com.example.nrtreplacer.core.SpatioTemporalManager spatioTemporalManager;
    @javax.inject.Inject()
    public com.example.nrtreplacer.domain.NightlyAnalyst nightlyAnalyst;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.util.List<com.example.nrtreplacer.data.EventLog>> events = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.lang.Double> _currentCp = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.lang.Double> currentCp = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.example.nrtreplacer.data.UserBioProfile> _userProfile = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.example.nrtreplacer.data.UserBioProfile> userProfile = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.util.List<kotlin.Pair<java.lang.Long, java.lang.Double>>> graphPoints = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.util.List<com.example.nrtreplacer.data.SpatioTemporalCluster>> _clusters = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.util.List<com.example.nrtreplacer.data.SpatioTemporalCluster>> clusters = null;
    
    @javax.inject.Inject()
    public MainViewModel(@org.jetbrains.annotations.NotNull()
    com.example.nrtreplacer.data.AppDatabase database, @org.jetbrains.annotations.NotNull()
    com.example.nrtreplacer.data.LocationRepository locationRepository, @org.jetbrains.annotations.NotNull()
    com.example.nrtreplacer.core.DataSeeder dataSeeder, @dagger.hilt.android.qualifiers.ApplicationContext()
    @org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.example.nrtreplacer.core.PharmacokineticEngine getEngine() {
        return null;
    }
    
    public final void setEngine(@org.jetbrains.annotations.NotNull()
    com.example.nrtreplacer.core.PharmacokineticEngine p0) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.example.nrtreplacer.core.SpatioTemporalManager getSpatioTemporalManager() {
        return null;
    }
    
    public final void setSpatioTemporalManager(@org.jetbrains.annotations.NotNull()
    com.example.nrtreplacer.core.SpatioTemporalManager p0) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.example.nrtreplacer.domain.NightlyAnalyst getNightlyAnalyst() {
        return null;
    }
    
    public final void setNightlyAnalyst(@org.jetbrains.annotations.NotNull()
    com.example.nrtreplacer.domain.NightlyAnalyst p0) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.util.List<com.example.nrtreplacer.data.EventLog>> getEvents() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.lang.Double> getCurrentCp() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.example.nrtreplacer.data.UserBioProfile> getUserProfile() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.MutableStateFlow<java.util.List<kotlin.Pair<java.lang.Long, java.lang.Double>>> getGraphPoints() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.util.List<com.example.nrtreplacer.data.SpatioTemporalCluster>> getClusters() {
        return null;
    }
    
    public final void refreshClusters() {
    }
    
    private final void startCpTicker() {
    }
    
    private final java.lang.Object calculateCurrentCp(kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    public final void logSmoke() {
    }
    
    public final void logNrt() {
    }
    
    private final void triggerServiceAction(com.example.nrtreplacer.data.EventType type) {
    }
    
    public final void seedData(int months) {
    }
    
    public final void runNightlyAnalysis() {
    }
    
    public final void clearData() {
    }
}