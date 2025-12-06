package com.example.nrtreplacer.service;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import com.example.nrtreplacer.core.PharmacokineticEngine;
import com.example.nrtreplacer.data.AppDatabase;
import com.example.nrtreplacer.data.EventLog;
import com.example.nrtreplacer.data.EventType;
import com.example.nrtreplacer.data.LocationRepository;
import com.example.nrtreplacer.domain.BayesianRiskEngine;
import com.example.nrtreplacer.domain.ProtocolEnforcer;
import com.example.nrtreplacer.sensor.ContextSniffer;
import com.example.nrtreplacer.ui.widget.BioPacerWidget;
import dagger.hilt.android.AndroidEntryPoint;
import kotlinx.coroutines.*;
import java.util.Calendar;
import javax.inject.Inject;
import androidx.glance.appwidget.GlanceAppWidgetManager;
import androidx.glance.state.PreferencesGlanceStateDefinition;

@dagger.hilt.android.AndroidEntryPoint()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0007\u0018\u0000 B2\u00020\u0001:\u0001BB\u0005\u00a2\u0006\u0002\u0010\u0002J\u0016\u00101\u001a\u0002022\u0006\u00103\u001a\u000204H\u0082@\u00a2\u0006\u0002\u00105J\u0014\u00106\u001a\u0004\u0018\u0001072\b\u00108\u001a\u0004\u0018\u000109H\u0016J\b\u0010:\u001a\u000202H\u0016J\"\u0010;\u001a\u00020<2\b\u00108\u001a\u0004\u0018\u0001092\u0006\u0010=\u001a\u00020<2\u0006\u0010>\u001a\u00020<H\u0016J\b\u0010?\u001a\u000202H\u0002J\u000e\u0010@\u001a\u000202H\u0082@\u00a2\u0006\u0002\u0010AR\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001e\u0010\t\u001a\u00020\n8\u0006@\u0006X\u0087.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001e\u0010\u000f\u001a\u00020\u00108\u0006@\u0006X\u0087.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001e\u0010\u0015\u001a\u00020\u00168\u0006@\u0006X\u0087.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001e\u0010\u001b\u001a\u00020\u001c8\u0006@\u0006X\u0087.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001e\u0010!\u001a\u00020\"8\u0006@\u0006X\u0087.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u000e\u0010\'\u001a\u00020(X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001e\u0010)\u001a\u00020*8\u0006@\u0006X\u0087.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u0010\u0010/\u001a\u0004\u0018\u000100X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006C"}, d2 = {"Lcom/example/nrtreplacer/service/PacerService;", "Landroid/app/Service;", "()V", "appDatabase", "Lcom/example/nrtreplacer/data/AppDatabase;", "getAppDatabase", "()Lcom/example/nrtreplacer/data/AppDatabase;", "setAppDatabase", "(Lcom/example/nrtreplacer/data/AppDatabase;)V", "locationRepository", "Lcom/example/nrtreplacer/data/LocationRepository;", "getLocationRepository", "()Lcom/example/nrtreplacer/data/LocationRepository;", "setLocationRepository", "(Lcom/example/nrtreplacer/data/LocationRepository;)V", "notificationDispatcher", "Lcom/example/nrtreplacer/service/NotificationDispatcher;", "getNotificationDispatcher", "()Lcom/example/nrtreplacer/service/NotificationDispatcher;", "setNotificationDispatcher", "(Lcom/example/nrtreplacer/service/NotificationDispatcher;)V", "pharmaEngine", "Lcom/example/nrtreplacer/core/PharmacokineticEngine;", "getPharmaEngine", "()Lcom/example/nrtreplacer/core/PharmacokineticEngine;", "setPharmaEngine", "(Lcom/example/nrtreplacer/core/PharmacokineticEngine;)V", "protocolEnforcer", "Lcom/example/nrtreplacer/domain/ProtocolEnforcer;", "getProtocolEnforcer", "()Lcom/example/nrtreplacer/domain/ProtocolEnforcer;", "setProtocolEnforcer", "(Lcom/example/nrtreplacer/domain/ProtocolEnforcer;)V", "riskEngine", "Lcom/example/nrtreplacer/domain/BayesianRiskEngine;", "getRiskEngine", "()Lcom/example/nrtreplacer/domain/BayesianRiskEngine;", "setRiskEngine", "(Lcom/example/nrtreplacer/domain/BayesianRiskEngine;)V", "serviceScope", "Lkotlinx/coroutines/CoroutineScope;", "sniffer", "Lcom/example/nrtreplacer/sensor/ContextSniffer;", "getSniffer", "()Lcom/example/nrtreplacer/sensor/ContextSniffer;", "setSniffer", "(Lcom/example/nrtreplacer/sensor/ContextSniffer;)V", "updateJob", "Lkotlinx/coroutines/Job;", "logEvent", "", "type", "Lcom/example/nrtreplacer/data/EventType;", "(Lcom/example/nrtreplacer/data/EventType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onBind", "Landroid/os/IBinder;", "intent", "Landroid/content/Intent;", "onDestroy", "onStartCommand", "", "flags", "startId", "startUpdateLoop", "updateState", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "app_debug"})
public final class PacerService extends android.app.Service {
    @javax.inject.Inject()
    public com.example.nrtreplacer.sensor.ContextSniffer sniffer;
    @javax.inject.Inject()
    public com.example.nrtreplacer.core.PharmacokineticEngine pharmaEngine;
    @javax.inject.Inject()
    public com.example.nrtreplacer.domain.BayesianRiskEngine riskEngine;
    @javax.inject.Inject()
    public com.example.nrtreplacer.domain.ProtocolEnforcer protocolEnforcer;
    @javax.inject.Inject()
    public com.example.nrtreplacer.data.AppDatabase appDatabase;
    @javax.inject.Inject()
    public com.example.nrtreplacer.service.NotificationDispatcher notificationDispatcher;
    @javax.inject.Inject()
    public com.example.nrtreplacer.data.LocationRepository locationRepository;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.CoroutineScope serviceScope = null;
    @org.jetbrains.annotations.Nullable()
    private kotlinx.coroutines.Job updateJob;
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String ACTION_LOG_EVENT = "com.example.nrtreplacer.ACTION_LOG_EVENT";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String EXTRA_EVENT_TYPE = "EXTRA_EVENT_TYPE";
    @org.jetbrains.annotations.NotNull()
    public static final com.example.nrtreplacer.service.PacerService.Companion Companion = null;
    
    public PacerService() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.example.nrtreplacer.sensor.ContextSniffer getSniffer() {
        return null;
    }
    
    public final void setSniffer(@org.jetbrains.annotations.NotNull()
    com.example.nrtreplacer.sensor.ContextSniffer p0) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.example.nrtreplacer.core.PharmacokineticEngine getPharmaEngine() {
        return null;
    }
    
    public final void setPharmaEngine(@org.jetbrains.annotations.NotNull()
    com.example.nrtreplacer.core.PharmacokineticEngine p0) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.example.nrtreplacer.domain.BayesianRiskEngine getRiskEngine() {
        return null;
    }
    
    public final void setRiskEngine(@org.jetbrains.annotations.NotNull()
    com.example.nrtreplacer.domain.BayesianRiskEngine p0) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.example.nrtreplacer.domain.ProtocolEnforcer getProtocolEnforcer() {
        return null;
    }
    
    public final void setProtocolEnforcer(@org.jetbrains.annotations.NotNull()
    com.example.nrtreplacer.domain.ProtocolEnforcer p0) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.example.nrtreplacer.data.AppDatabase getAppDatabase() {
        return null;
    }
    
    public final void setAppDatabase(@org.jetbrains.annotations.NotNull()
    com.example.nrtreplacer.data.AppDatabase p0) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.example.nrtreplacer.service.NotificationDispatcher getNotificationDispatcher() {
        return null;
    }
    
    public final void setNotificationDispatcher(@org.jetbrains.annotations.NotNull()
    com.example.nrtreplacer.service.NotificationDispatcher p0) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.example.nrtreplacer.data.LocationRepository getLocationRepository() {
        return null;
    }
    
    public final void setLocationRepository(@org.jetbrains.annotations.NotNull()
    com.example.nrtreplacer.data.LocationRepository p0) {
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public android.os.IBinder onBind(@org.jetbrains.annotations.Nullable()
    android.content.Intent intent) {
        return null;
    }
    
    @java.lang.Override()
    public int onStartCommand(@org.jetbrains.annotations.Nullable()
    android.content.Intent intent, int flags, int startId) {
        return 0;
    }
    
    private final void startUpdateLoop() {
    }
    
    private final java.lang.Object logEvent(com.example.nrtreplacer.data.EventType type, kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    private final java.lang.Object updateState(kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @java.lang.Override()
    public void onDestroy() {
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006"}, d2 = {"Lcom/example/nrtreplacer/service/PacerService$Companion;", "", "()V", "ACTION_LOG_EVENT", "", "EXTRA_EVENT_TYPE", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
    }
}