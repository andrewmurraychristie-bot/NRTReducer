package com.example.nrtreplacer.ui.widget

import android.content.Context
import androidx.glance.GlanceId
import androidx.glance.action.ActionParameters
import androidx.glance.appwidget.action.ActionCallback
import com.example.nrtreplacer.data.AppDatabase
import com.example.nrtreplacer.data.EventLog
import com.example.nrtreplacer.data.EventType
import dagger.hilt.EntryPoint
import dagger.hilt.InstallIn
import dagger.hilt.android.EntryPointAccessors
import dagger.hilt.components.SingletonComponent
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class LogEventActionCallback : ActionCallback {

    @EntryPoint
    @InstallIn(SingletonComponent::class)
    interface LogEventEntryPoint {
        fun getDatabase(): AppDatabase
    }

    override suspend fun onAction(
        context: Context,
        glanceId: GlanceId,
        parameters: ActionParameters
    ) {
        val typeStr = parameters[ActionParameters.Key<String>("event_type")] ?: return
        
        val intent = android.content.Intent(context, com.example.nrtreplacer.service.PacerService::class.java).apply {
            action = com.example.nrtreplacer.service.PacerService.ACTION_LOG_EVENT
            putExtra(com.example.nrtreplacer.service.PacerService.EXTRA_EVENT_TYPE, typeStr)
        }
        
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
            context.startForegroundService(intent)
        } else {
            context.startService(intent)
        }
    }
}

