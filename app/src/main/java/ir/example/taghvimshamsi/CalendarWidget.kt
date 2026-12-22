package ir.example.taghvimshamsi

import android.content.Context
import androidx.glance.GlanceId
import androidx.glance.GlanceModifier
import androidx.glance.appwidget.action.actionStartActivity
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.GlanceAppWidgetReceiver
import androidx.glance.appwidget.provideContent
import androidx.glance.background
import androidx.glance.clickable
import androidx.glance.layout.Alignment
import androidx.glance.layout.Column
import androidx.glance.layout.Row
import androidx.glance.layout.Spacer
import androidx.glance.layout.fillMaxSize
import androidx.glance.layout.fillMaxWidth
import androidx.glance.layout.height
import androidx.glance.layout.padding
import androidx.glance.layout.width
import androidx.glance.text.Text
import androidx.glance.text.TextStyle
import androidx.glance.unit.ColorProvider
import androidx.glance.unit.dp
import androidx.glance.unit.sp
import androidx.compose.ui.graphics.Color as GlanceColor
import java.time.LocalDate

class CalendarWidget : GlanceAppWidget() {
    override suspend fun provideGlance(context: Context, id: GlanceId) {
        val today = JalaliDate.fromGregorian(LocalDate.now())
        provideContent {
            Column(
                modifier = GlanceModifier.fillMaxSize()
                    .background(GlanceColor(0xFF244D43))
                    .clickable(actionStartActivity<MainActivity>())
                    .padding(16.dp),
                verticalAlignment = Alignment.Vertical.CenterVertically,
                horizontalAlignment = Alignment.Horizontal.End
            ) {
                Text("تقویم شمسی", style = TextStyle(color = ColorProvider(GlanceColor.White), fontSize = 12.sp))
                Spacer(GlanceModifier.height(7.dp))
                Text(today.day.faDigits(), style = TextStyle(color = ColorProvider(GlanceColor.White), fontSize = 34.sp))
                Text("${monthName(today.month)} ${today.year.faDigits()}",
                    style = TextStyle(color = ColorProvider(GlanceColor(0xFFD8E9E2)), fontSize = 14.sp))
                Spacer(GlanceModifier.height(6.dp))
                Text("برای باز کردن تقویم لمس کنید",
                    style = TextStyle(color = ColorProvider(GlanceColor(0xFFB8D2C8)), fontSize = 10.sp))
            }
        }
    }
}

class CalendarWidgetReceiver : GlanceAppWidgetReceiver() {
    override val glanceAppWidget: GlanceAppWidget = CalendarWidget()
}
