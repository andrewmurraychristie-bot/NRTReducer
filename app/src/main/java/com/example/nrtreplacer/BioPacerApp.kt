package com.example.nrtreplacer

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class BioPacerApp : Application(), androidx.work.Configuration.Provider {
    @javax.inject.Inject
    lateinit var workerFactory: androidx.hilt.work.HiltWorkerFactory

    override val workManagerConfiguration: androidx.work.Configuration
        get() = androidx.work.Configuration.Builder()
            .setWorkerFactory(workerFactory)
            .build()

    override fun onCreate() {
        super.onCreate()
        android.util.Log.d("BioPacerDebug", "BioPacerApp.onCreate STARTED")
        println("BioPacerDebug: BioPacerApp.onCreate STARTED")
        scheduleClusterNaming()
    }

    private fun scheduleClusterNaming() {
        val workRequest = androidx.work.PeriodicWorkRequestBuilder<com.example.nrtreplacer.worker.ClusterNamingWorker>(
            15, java.util.concurrent.TimeUnit.MINUTES
        ).build()

        androidx.work.WorkManager.getInstance(this).enqueueUniquePeriodicWork(
            "ClusterNaming",
            androidx.work.ExistingPeriodicWorkPolicy.KEEP,
            workRequest
        )
    }
}

