package ir.example.taghvimshamsi

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import androidx.glance.appwidget.GlanceAppWidgetManager
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class CalendarDateChangeReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        val pending = goAsync()
        CoroutineScope(Dispatchers.Main).launch {
            try {
                val manager = GlanceAppWidgetManager(context)
                manager.getGlanceIds(CalendarWidget::class.java).forEach { glanceId ->
                    CalendarWidget().update(context, glanceId)
                }
            } finally {
                pending.finish()
            }
        }
    }

    companion object {
        const val ACTION_WIDGET_TICK = "ir.example.taghvimshamsi.ACTION_WIDGET_TICK"
    }
}
