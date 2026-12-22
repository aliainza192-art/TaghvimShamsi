package ir.example.taghvimshamsi

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.time.LocalDate

private val Vazirmatn = FontFamily(
    Font(R.font.vazirmatn_regular, FontWeight.Normal),
    Font(R.font.vazirmatn_bold, FontWeight.Bold)
)

private val Ink = Color(0xFF202638)
private val Accent = Color(0xFF3D806D)
private val Muted = Color(0xFF7D8796)
private val Page = Color(0xFFF5F7F6)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CompositionLocalProvider(
                LocalTextStyle provides LocalTextStyle.current.copy(
                    fontFamily = Vazirmatn
                )
            ) {
                CalendarScreen()
            }
        }
    }
}

@Composable
private fun CalendarScreen() {
    val today = remember { JalaliDate.fromGregorian(LocalDate.now()) }

    var year by remember { mutableIntStateOf(today.year) }
    var month by remember { mutableIntStateOf(today.month) }
    var selectedDay by remember { mutableIntStateOf(today.day) }

    MaterialTheme(
        colorScheme = lightColorScheme(
            primary = Accent,
            background = Page
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Page)
                .padding(horizontal = 20.dp, vertical = 18.dp),
            horizontalAlignment = Alignment.End
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(horizontalAlignment = Alignment.End) {
                    Text(
                        "تقویم شمسی",
                        fontSize = 25.sp,
                        fontWeight = FontWeight.Bold,
                        color = Ink
                    )
                    Text(
                        "امروز را زندگی کن",
                        fontSize = 13.sp,
                        color = Muted
                    )
                }

                Box(
                    modifier = Modifier
                        .size(46.dp)
                        .background(Accent, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Text("☼", color = Color.White, fontSize = 25.sp)
                }
            }

            Spacer(Modifier.height(22.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color.White
                ),
                elevation = CardDefaults.cardElevation(
                    defaultElevation = 2.dp
                )
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(18.dp),
                    horizontalAlignment = Alignment.End
                ) {
                    Text("تاریخ امروز", color = Muted, fontSize = 13.sp)

                    Spacer(Modifier.height(5.dp))

                    Text(
                        today.formatted(),
                        color = Ink,
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        "معادل میلادی: ${LocalDate.now().dayOfMonth.faDigits()} / " +
                            "${LocalDate.now().monthValue.faDigits()} / " +
                            "${LocalDate.now().year.faDigits()}",
                        color = Muted,
                        fontSize = 12.sp
                    )
                }
            }

            Spacer(Modifier.height(22.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        "‹",
                        fontSize = 30.sp,
                        color = Accent,
                        modifier = Modifier
                            .clickable {
                                if (month == 1) {
                                    month = 12
                                    year--
                                } else {
                                    month--
                                }
                                selectedDay = 1
                            }
                            .padding(horizontal = 8.dp)
                    )

                    Text(
                        "›",
                        fontSize = 30.sp,
                        color = Accent,
                        modifier = Modifier
                            .clickable {
                                if (month == 12) {
                                    month = 1
                                    year++
                                } else {
                                    month++
                                }
                                selectedDay = 1
                            }
                            .padding(horizontal = 8.dp)
                    )
                }

                Column(horizontalAlignment = Alignment.End) {
                    Text(
                        monthName(month),
                        fontSize = 21.sp,
                        fontWeight = FontWeight.Bold,
                        color = Ink
                    )
                    Text(
                        year.faDigits(),
                        fontSize = 13.sp,
                        color = Muted
                    )
                }
            }

            Spacer(Modifier.height(14.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                weekDays.forEach {
                    Text(
                        it,
                        modifier = Modifier.weight(1f),
                        textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                        color = Muted,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }

            Spacer(Modifier.height(8.dp))

            val firstGregorian = JalaliDate.toGregorian(year, month, 1)
            val offset = (firstGregorian.dayOfWeek.value + 1) % 7
            val count = JalaliDate.monthLength(year, month)
            val cells = List(offset) { 0 } + (1..count).toList()
            LazyVerticalGrid(
                columns = GridCells.Fixed(7),
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                userScrollEnabled = false
            ) {
                items(cells) { day ->
                    Box(
                        modifier = Modifier
                            .aspectRatio(1f)
                            .padding(3.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        if (day > 0) {
                            val isToday =
                                year == today.year &&
                                month == today.month &&
                                day == today.day

                            val isSelected = selectedDay == day

                            Box(
                                modifier = Modifier
                                    .size(39.dp)
                                    .background(
                                        when {
                                            isToday -> Accent
                                            isSelected -> Color(0xFFE4F0EC)
                                            else -> Color.Transparent
                                        },
                                        CircleShape
                                    )
                                    .clickable {
                                        selectedDay = day
                                    },
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    day.faDigits(),
                                    color = if (isToday) Color.White else Ink,
                                    fontWeight = if (isSelected || isToday)
                                        FontWeight.Bold
                                    else
                                        FontWeight.Normal,
                                    fontSize = 14.sp
                                )
                            }
                        }
                    }
                }
            }

            Spacer(Modifier.height(8.dp))

            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFFE8F1EE)
                ),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(15.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        "روز انتخاب‌شده",
                        color = Muted,
                        fontSize = 12.sp
                    )

                    Text(
                        "${selectedDay.faDigits()} ${monthName(month)}",
                        color = Accent,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Spacer(Modifier.height(10.dp))

            Text(
                "برای رفتن به امروز، روی تاریخ امروز در کارت بالا تمرکز کنید.",
                color = Muted,
                fontSize = 11.sp
            )
        }
    }
}
