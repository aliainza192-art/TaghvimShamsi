package ir.example.taghvimshamsi

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import androidx.compose.ui.graphics.Color as GlanceColor
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.glance.GlanceId
import androidx.glance.GlanceModifier
import androidx.glance.action.clickable
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.GlanceAppWidgetReceiver
import androidx.glance.appwidget.action.actionStartActivity
import androidx.glance.appwidget.provideContent
import androidx.glance.background
import androidx.glance.ImageProvider
import androidx.glance.layout.Alignment
import androidx.glance.layout.Column
import androidx.glance.layout.Row
import androidx.glance.layout.Spacer
import androidx.glance.layout.defaultWeight
import androidx.glance.layout.fillMaxSize
import androidx.glance.layout.fillMaxWidth
import androidx.glance.layout.height
import androidx.glance.layout.padding
import androidx.glance.text.FontWeight
import androidx.glance.text.Text
import androidx.glance.text.TextStyle
import androidx.glance.unit.ColorProvider
import java.time.LocalDate
import java.time.LocalTime
import java.time.format.DateTimeFormatter
import java.time.format.TextStyle as JavaTextStyle
import java.util.Locale

class CalendarWidget : GlanceAppWidget() {
    override suspend fun provideGlance(context: Context, id: GlanceId) {
        scheduleMinuteRefresh(context)
        val gregorian = LocalDate.now()
        val today = JalaliDate.fromGregorian(gregorian)
        val time = LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm", Locale.US)).faDigits()
        val weekday = gregorian.dayOfWeek.getDisplayName(JavaTextStyle.FULL, Locale("fa"))
        val gregorianDate = "${gregorian.dayOfMonth.faDigits()} ${gregorian.month.getDisplayName(JavaTextStyle.SHORT, Locale("en"))} ${gregorian.year.faDigits()}"
        val event = nationalEvents["${today.month}-${today.day}"]
        provideContent {
            Row(
                modifier = GlanceModifier.fillMaxSize()
                    .background(ImageProvider(R.drawable.widget_background))
                    .clickable(actionStartActivity(Intent(context, MainActivity::class.java)))
                    .padding(horizontal = 16.dp, vertical = 13.dp),
                verticalAlignment = Alignment.Vertical.CenterVertically
            ) {
                Column(
                    modifier = GlanceModifier.defaultWeight(),
                    verticalAlignment = Alignment.Vertical.CenterVertically,
                    horizontalAlignment = Alignment.Horizontal.Start
                ) {
                    Text(
                        today.day.faDigits(),
                        style = TextStyle(
                            color = ColorProvider(GlanceColor.White),
                            fontSize = 48.sp,
                            fontWeight = FontWeight.Bold
                        )
                    )
                    Text(
                        "${monthName(today.month)} ${today.year.faDigits()}",
                        style = TextStyle(
                            color = ColorProvider(GlanceColor(0xFFE7FFF7)),
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold
                        )
                    )
                    Spacer(GlanceModifier.height(5.dp))
                    Text(
                        weekday,
                        style = TextStyle(
                            color = ColorProvider(GlanceColor(0xFFC5E9DF)),
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Medium
                        )
                    )
                    Text(
                        gregorianDate,
                        style = TextStyle(
                            color = ColorProvider(GlanceColor(0xFFB7D8CF)),
                            fontSize = 10.sp
                        )
                    )
                    if (event != null) {
                        Spacer(GlanceModifier.height(5.dp))
                        Text(
                            "• $event",
                            style = TextStyle(
                                color = ColorProvider(GlanceColor(0xFFFFD98A)),
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold
                            )
                        )
                    }
                }
                Column(
                    modifier = GlanceModifier.defaultWeight()
                        .background(GlanceColor(0x443FFFFFFF))
                        .padding(vertical = 14.dp, horizontal = 8.dp),
                    verticalAlignment = Alignment.Vertical.CenterVertically,
                    horizontalAlignment = Alignment.Horizontal.CenterHorizontally
                ) {
                    Text(
                        "ساعت",
                        style = TextStyle(
                            color = ColorProvider(GlanceColor(0xFFD4F5EA)),
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Medium
                        )
                    )
                    Spacer(GlanceModifier.height(5.dp))
                    Text(
                        time,
                        style = TextStyle(
                            color = ColorProvider(GlanceColor(0xFFFFE6A6)),
                            fontSize = 25.sp,
                            fontWeight = FontWeight.Bold
                        )
                    )
                    Spacer(GlanceModifier.height(5.dp))
                    Text(
                        "امروز",
                        style = TextStyle(
                            color = ColorProvider(GlanceColor(0xFFC5E9DF)),
                            fontSize = 11.sp
                        )
                    )
                }
            }
        }
    }

    private fun scheduleMinuteRefresh(context: Context) {
        val intent = Intent(context, CalendarDateChangeReceiver::class.java)
            .setAction(CalendarDateChangeReceiver.ACTION_WIDGET_TICK)
        val existing = PendingIntent.getBroadcast(
            context, 731, intent,
            PendingIntent.FLAG_NO_CREATE or PendingIntent.FLAG_IMMUTABLE
        )
        if (existing == null) {
            val pending = PendingIntent.getBroadcast(
                context, 731, intent,
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            )
            val manager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager
            val firstMinute = ((System.currentTimeMillis() / 60_000L) + 1L) * 60_000L
            manager.setInexactRepeating(
                AlarmManager.RTC,
                firstMinute,
                60_000L,
                pending
            )
        }
    }
}

class CalendarWidgetReceiver : GlanceAppWidgetReceiver() {
    override val glanceAppWidget: GlanceAppWidget = CalendarWidget()
}
