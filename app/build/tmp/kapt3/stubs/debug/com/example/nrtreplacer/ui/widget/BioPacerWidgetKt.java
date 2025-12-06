package com.example.nrtreplacer.ui.widget;

import android.content.Context;
import android.content.Intent;
import androidx.compose.runtime.Composable;
import androidx.glance.GlanceId;
import androidx.glance.action.ActionParameters;
import androidx.glance.appwidget.GlanceAppWidget;
import androidx.glance.appwidget.GlanceAppWidgetReceiver;
import androidx.glance.layout.*;
import androidx.glance.text.TextStyle;
import com.example.nrtreplacer.data.EventType;
import com.example.nrtreplacer.service.PacerService;
import androidx.glance.GlanceModifier;
import androidx.datastore.preferences.core.Preferences;
import androidx.glance.state.GlanceStateDefinition;
import androidx.glance.state.PreferencesGlanceStateDefinition;

@kotlin.Metadata(mv = {1, 9, 0}, k = 2, xi = 48, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\"\u0017\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"ActionKeyEventType", "Landroidx/glance/action/ActionParameters$Key;", "", "getActionKeyEventType", "()Landroidx/glance/action/ActionParameters$Key;", "app_debug"})
public final class BioPacerWidgetKt {
    @org.jetbrains.annotations.NotNull()
    private static final androidx.glance.action.ActionParameters.Key<java.lang.String> ActionKeyEventType = null;
    
    @org.jetbrains.annotations.NotNull()
    public static final androidx.glance.action.ActionParameters.Key<java.lang.String> getActionKeyEventType() {
        return null;
    }
}