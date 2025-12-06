package com.example.nrtreplacer.ui.widget

import android.content.Context
import android.content.Intent
import androidx.compose.runtime.Composable
import androidx.glance.GlanceId
import androidx.glance.GlanceTheme
import androidx.glance.action.ActionParameters
import androidx.glance.action.actionParametersOf
import androidx.glance.action.clickable
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.GlanceAppWidgetReceiver
import androidx.glance.appwidget.action.actionRunCallback
import androidx.glance.appwidget.provideContent
import androidx.glance.background
import androidx.glance.layout.*
import androidx.glance.text.Text
import androidx.glance.text.TextStyle
import androidx.glance.unit.ColorProvider
import androidx.glance.color.ColorProvider
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.nrtreplacer.data.EventType
import com.example.nrtreplacer.service.PacerService
import androidx.glance.GlanceModifier

import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.doublePreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.glance.currentState
import androidx.glance.state.GlanceStateDefinition
import androidx.glance.state.PreferencesGlanceStateDefinition

class BioPacerWidget : GlanceAppWidget() {

    override val stateDefinition: GlanceStateDefinition<*> = PreferencesGlanceStateDefinition

    override suspend fun provideGlance(context: Context, id: GlanceId) {
        provideContent {
            val prefs = currentState<Preferences>()
            val cp = prefs[CP_LEVEL] ?: 0.0
            val risk = prefs[RISK_LEVEL] ?: "LOW"

            GlanceTheme {
                WidgetContent(cp, risk)
            }
        }
    }

    @Composable
    private fun WidgetContent(cp: Double, risk: String) {
        Column(
            modifier = GlanceModifier
                .fillMaxSize()
                .background(Color.White)
                .padding(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalAlignment = Alignment.CenterVertically
        ) {
            val cpText = "%.1f ng/mL".format(cp)
            Text(text = cpText, style = TextStyle(fontSize = 24.sp))
            
            // Risk Indicator
            val riskColor = when(risk) {
                "HIGH" -> Color.Red
                "MEDIUM" -> Color.Yellow
                else -> Color.Green
            }
            
            Box(
                modifier = GlanceModifier
                    .size(20.dp)
                    .background(riskColor)
                    .padding(bottom = 8.dp)
            ) {}
            
            Spacer(modifier = GlanceModifier.height(8.dp))

            Row {
                // Button(text = "SMOKE", type = EventType.SMOKE)
                // Spacer(modifier = GlanceModifier.width(8.dp))
                // Button(text = "NRT", type = EventType.NRT)
            }
        }
    }

    companion object {
        val CP_LEVEL = doublePreferencesKey("cp_level")
        val RISK_LEVEL = stringPreferencesKey("risk_level")
    }
}

val ActionKeyEventType = ActionParameters.Key<String>("event_type")
