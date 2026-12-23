package ir.example.taghvimshamsi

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
import androidx.glance.layout.Alignment
import androidx.glance.layout.Column
import androidx.glance.layout.Spacer
import androidx.glance.layout.fillMaxSize
import androidx.glance.layout.height
import androidx.glance.layout.padding
import androidx.glance.text.FontWeight
import androidx.glance.text.Text
import androidx.glance.text.TextStyle
import androidx.glance.unit.ColorProvider
import java.time.LocalDate
import java.time.LocalTime
import java.time.format.DateTimeFormatter
import java.util.Locale

class CalendarWidget : GlanceAppWidget() {
    override suspend fun provideGlance(context: Context, id: GlanceId) {
        val today = JalaliDate.fromGregorian(LocalDate.now())
        val time = LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm", Locale.US)).faDigits()
        val event = nationalEvents["${today.month}-${today.day}"]
        provideContent {
            Column(
                modifier = GlanceModifier.fillMaxSize()
                    .background(GlanceColor(0x663B806D))
                    .clickable(actionStartActivity(Intent(context, MainActivity::class.java)))
                    .padding(15.dp),
                verticalAlignment = Alignment.Vertical.CenterVertically,
                horizontalAlignment = Alignment.Horizontal.End
            ) {
                Text(context.getString(R.string.app_name), style = TextStyle(
                    color = ColorProvider(GlanceColor(0xFFD8FFF4)),
                    fontSize = 13.sp, fontWeight = FontWeight.Bold
                ))
                Spacer(GlanceModifier.height(3.dp))
                Text(today.day.faDigits(), style = TextStyle(
                    color = ColorProvider(GlanceColor.White),
                    fontSize = 38.sp, fontWeight = FontWeight.Bold
                ))
                Text("${monthName(today.month)} ${today.year.faDigits()}", style = TextStyle(
                    color = ColorProvider(GlanceColor.White),
                    fontSize = 16.sp, fontWeight = FontWeight.Bold
                ))
                Spacer(GlanceModifier.height(5.dp))
                Text("◷  $time", style = TextStyle(
                    color = ColorProvider(GlanceColor(0xFFFFE6A6)),
                    fontSize = 18.sp, fontWeight = FontWeight.Bold
                ))
                if (event != null) {
                    Spacer(GlanceModifier.height(3.dp))
                    Text(event, style = TextStyle(
                        color = ColorProvider(GlanceColor(0xFFE1FFF4)),
                        fontSize = 11.sp, fontWeight = FontWeight.Bold
                    ))
                }
            }
        }
    }
}

class CalendarWidgetReceiver : GlanceAppWidgetReceiver() {
    override val glanceAppWidget: GlanceAppWidget = CalendarWidget()
}
