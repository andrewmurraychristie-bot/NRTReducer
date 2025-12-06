package com.example.nrtreplacer.di;

import com.example.nrtreplacer.core.PharmacokineticEngine;
import com.example.nrtreplacer.core.SpatioTemporalManager;
import com.example.nrtreplacer.domain.BayesianRiskEngine;
import com.example.nrtreplacer.domain.ProtocolEnforcer;
import com.example.nrtreplacer.sensor.ContextSniffer;
import dagger.Module;
import dagger.Provides;
import dagger.hilt.InstallIn;
import dagger.hilt.components.SingletonComponent;
import javax.inject.Singleton;

@dagger.Module()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/example/nrtreplacer/di/SensorModule;", "", "()V", "app_debug"})
@dagger.hilt.InstallIn(value = {dagger.hilt.components.SingletonComponent.class})
public final class SensorModule {
    @org.jetbrains.annotations.NotNull()
    public static final com.example.nrtreplacer.di.SensorModule INSTANCE = null;
    
    private SensorModule() {
        super();
    }
}