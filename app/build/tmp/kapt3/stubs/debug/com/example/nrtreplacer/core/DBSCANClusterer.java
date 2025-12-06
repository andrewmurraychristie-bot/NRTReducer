package com.example.nrtreplacer.core;

import com.example.nrtreplacer.data.EventLog;
import kotlin.math.*;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010#\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\u0018\u00002\u00020\u0001B#\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\nJ\u0018\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\rH\u0002J\u0018\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\rH\u0002JH\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\r2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\r0\n2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\r0\n2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\r0\u00182\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\r0\u001aH\u0002J$\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\r0\n2\u0006\u0010\u0014\u001a\u00020\r2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\r0\nH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001c"}, d2 = {"Lcom/example/nrtreplacer/core/DBSCANClusterer;", "", "epsilonMeters", "", "epsilonTimeSeconds", "", "minPoints", "", "(DJI)V", "cluster", "", "Lcom/example/nrtreplacer/core/Cluster;", "events", "Lcom/example/nrtreplacer/data/EventLog;", "distanceMeters", "p1", "p2", "distanceTimeSeconds", "expandCluster", "", "point", "neighbors", "allPoints", "visited", "", "clusterPoints", "", "getNeighbors", "app_debug"})
public final class DBSCANClusterer {
    private final double epsilonMeters = 0.0;
    private final long epsilonTimeSeconds = 0L;
    private final int minPoints = 0;
    
    public DBSCANClusterer(double epsilonMeters, long epsilonTimeSeconds, int minPoints) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.example.nrtreplacer.core.Cluster> cluster(@org.jetbrains.annotations.NotNull()
    java.util.List<com.example.nrtreplacer.data.EventLog> events) {
        return null;
    }
    
    private final void expandCluster(com.example.nrtreplacer.data.EventLog point, java.util.List<com.example.nrtreplacer.data.EventLog> neighbors, java.util.List<com.example.nrtreplacer.data.EventLog> allPoints, java.util.Set<com.example.nrtreplacer.data.EventLog> visited, java.util.List<com.example.nrtreplacer.data.EventLog> clusterPoints) {
    }
    
    private final java.util.List<com.example.nrtreplacer.data.EventLog> getNeighbors(com.example.nrtreplacer.data.EventLog point, java.util.List<com.example.nrtreplacer.data.EventLog> allPoints) {
        return null;
    }
    
    private final long distanceTimeSeconds(com.example.nrtreplacer.data.EventLog p1, com.example.nrtreplacer.data.EventLog p2) {
        return 0L;
    }
    
    private final double distanceMeters(com.example.nrtreplacer.data.EventLog p1, com.example.nrtreplacer.data.EventLog p2) {
        return 0.0;
    }
    
    public DBSCANClusterer() {
        super();
    }
}