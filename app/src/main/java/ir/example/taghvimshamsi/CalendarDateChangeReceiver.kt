package ir.example.taghvimshamsi

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import androidx.glance.appwidget.GlanceAppWidgetManager
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class CalendarDateChangeReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action == ACTION_WIDGET_TICK ||
            intent.action == Intent.ACTION_BOOT_COMPLETED ||
            intent.action == Intent.ACTION_DATE_CHANGED ||
            intent.action == Intent.ACTION_TIME_CHANGED ||
            intent.action == Intent.ACTION_TIMEZONE_CHANGED
        ) {
            scheduleNextMinute(context)
        }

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

        fun scheduleNextMinute(context: Context) {
            val intent = Intent(context, CalendarDateChangeReceiver::class.java)
                .setAction(ACTION_WIDGET_TICK)
            val pending = PendingIntent.getBroadcast(
                context, 731, intent,
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            )
            val manager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager
            val nextMinute = ((System.currentTimeMillis() / 60_000L) + 1L) * 60_000L
            manager.setAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, nextMinute, pending)
        }
    }
}
