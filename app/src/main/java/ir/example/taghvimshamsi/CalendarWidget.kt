package ir.example.taghvimshamsi

import android.app.PendingIntent
import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.widget.RemoteViews
import java.time.LocalDate
import java.time.LocalTime
import java.time.format.DateTimeFormatter
import java.util.Locale

class CalendarWidgetReceiver : AppWidgetProvider() {
    override fun onUpdate(
        context: Context,
        appWidgetManager: AppWidgetManager,
        appWidgetIds: IntArray
    ) {
        CalendarWidgetRenderer.update(context, appWidgetIds)
        CalendarDateChangeReceiver.scheduleNextMinute(context)
    }

    override fun onEnabled(context: Context) {
        super.onEnabled(context)
        CalendarDateChangeReceiver.scheduleNextMinute(context)
    }
}

object CalendarWidgetRenderer {
    fun updateAll(context: Context) {
        val manager = AppWidgetManager.getInstance(context)
        val component = ComponentName(context, CalendarWidgetReceiver::class.java)
        update(context, manager.getAppWidgetIds(component))
    }

    fun update(context: Context, appWidgetIds: IntArray) {
        if (appWidgetIds.isEmpty()) return

        val now = LocalDate.now()
        val today = JalaliDate.fromGregorian(now)
        val time = LocalTime.now()
            .format(DateTimeFormatter.ofPattern("HH:mm", Locale.US))
            .faDigits()
        val weekday = when (now.dayOfWeek) {
            java.time.DayOfWeek.SATURDAY -> "شنبه"
            java.time.DayOfWeek.SUNDAY -> "یکشنبه"
            java.time.DayOfWeek.MONDAY -> "دوشنبه"
            java.time.DayOfWeek.TUESDAY -> "سه‌شنبه"
            java.time.DayOfWeek.WEDNESDAY -> "چهارشنبه"
            java.time.DayOfWeek.THURSDAY -> "پنجشنبه"
            java.time.DayOfWeek.FRIDAY -> "جمعه"
        }
        val gregorianDate = "${now.dayOfMonth.faDigits()} ${now.format(DateTimeFormatter.ofPattern("MMM", Locale.ENGLISH))} ${now.year.faDigits()}"
        val nationalEvent = nationalEvents["${today.month}-${today.day}"].orEmpty().joinToString(" • ")
        val personalEvent = EventStorage.load(context).firstOrNull {
            it.year == today.year && it.month == today.month && it.day == today.day
        }?.title.orEmpty()
        val event = listOf(nationalEvent, personalEvent).filter { it.isNotBlank() }.distinct().joinToString(" • ")

        val views = RemoteViews(context.packageName, R.layout.widget_calendar).apply {
            setTextViewText(R.id.widget_day, today.day.faDigits())
            setTextViewText(R.id.widget_jalali_date, "${monthName(today.month)} ${today.year.faDigits()}")
            setTextViewText(R.id.widget_weekday, weekday)
            setTextViewText(R.id.widget_gregorian_date, gregorianDate)
            setTextViewText(R.id.widget_event, if (event.isNotEmpty()) "• $event" else "")
            setTextViewText(R.id.widget_time, time)

            val openApp = PendingIntent.getActivity(
                context,
                732,
                Intent(context, MainActivity::class.java),
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            )
            setOnClickPendingIntent(R.id.widget_root, openApp)
        }

        AppWidgetManager.getInstance(context).updateAppWidget(appWidgetIds, views)
    }
}
