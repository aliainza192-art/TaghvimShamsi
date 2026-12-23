package ir.example.taghvimshamsi

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.ui.graphics.Brush
import kotlinx.coroutines.delay
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.res.stringResource
import java.time.LocalDate

private val Vazirmatn = FontFamily(
    Font(R.font.vazirmatn_regular, FontWeight.Normal),
    Font(R.font.vazirmatn_bold, FontWeight.Bold)
)

private val Ink = Color(0xFF202638)
private val Accent = Color(0xFF3D806D)
private val Muted = Color(0xFF7D8796)
private val Page = Color(0xFF082F2B)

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
    var now by remember { mutableStateOf(LocalDateTime.now()) }
    LaunchedEffect(Unit) { while (true) { delay(1_000); now = LocalDateTime.now() } }
    val today = JalaliDate.fromGregorian(now.toLocalDate())
    val clockText = now.format(DateTimeFormatter.ofPattern("HH:mm")).faDigits()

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
                .background(Brush.linearGradient(listOf(Color(0xFF073B35), Color(0xFF126B5D), Color(0xFF092C36))))
                .padding(horizontal = 20.dp, vertical = 18.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.End
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(horizontalAlignment = Alignment.End) {
                    Text(
                        stringResource(R.string.app_name),
                        fontSize = 25.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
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
                    containerColor = Color(0x553FFFFFFF)
                ),
                elevation = CardDefaults.cardElevation(
                    defaultElevation = 0.dp
                )
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(18.dp),
                    horizontalAlignment = Alignment.End
                ) {
                    Text("تاریخ امروز", color = Color(0xFFD1EEE5), fontSize = 14.sp, fontWeight = FontWeight.Bold)

                    Spacer(Modifier.height(5.dp))

                    Text(
                        today.formatted(),
                        color = Color.White,
                        fontSize = 25.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        "معادل میلادی: ${now.dayOfMonth.faDigits()} / ${now.monthValue.faDigits()} / ${now.year.faDigits()}     ساعت $clockText",
                        color = Color(0xFFD1EEE5),
                        fontSize = 14.sp,
                        fontWeight = FontWeight.SemiBold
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
                        fontSize = 23.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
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
                        color = Color(0xFFD1EEE5),
                        fontSize = 14.sp,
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
                    .height(230.dp),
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
                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    Text(
                                        day.faDigits(),
                                        color = when { officialHolidays.contains("$month-$day") -> Color(0xFFFF7777); isSelected && !isToday -> Accent; else -> Color.White },
                                        fontWeight = if (isSelected || isToday || nationalEvents.containsKey("$month-$day"))
                                            FontWeight.Bold
                                        else
                                            FontWeight.Normal,
                                        fontSize = 16.sp
                                    )
                                    if (nationalEvents.containsKey("$month-$day")) {
                                        Box(
                                            Modifier.padding(top = 1.dp).size(4.dp)
                                                .background(if (officialHolidays.contains("$month-$day")) Color(0xFFFF7777) else Color(0xFFFFD166), CircleShape)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            Spacer(Modifier.height(8.dp))

            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0x553FFFFFFF)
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
                        color = Color(0xFFB8F5DF),
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Spacer(Modifier.height(10.dp))

            val event = nationalEvents["$month-$selectedDay"]?.joinToString(" • ")
            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0x553FFFFFFF)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    Modifier.fillMaxWidth().border(1.dp, Color(0x668EDED0), RoundedCornerShape(18.dp)).padding(14.dp),
                    horizontalAlignment = Alignment.End
                ) {
                    Text("مناسبت این روز", color = Color(0xFFD1EEE5), fontSize = 13.sp, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(4.dp))
                    Text(event ?: "برای این روز مناسبت ملی ثبت نشده است", color = Color.White, fontSize = 15.sp, fontWeight = FontWeight.Bold)
                }
            }

            val monthEvents = nationalEvents.entries
                .filter { it.key.substringBefore("-").toIntOrNull() == month }
                .sortedBy { it.key.substringAfter("-").toIntOrNull() ?: 0 }

            Spacer(Modifier.height(12.dp))
            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0x553FFFFFFF)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    Modifier.fillMaxWidth().padding(14.dp),
                    horizontalAlignment = Alignment.End
                ) {
                    Text("مناسبت‌های این ماه", color = Color.White, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(8.dp))
                    monthEvents.forEach { (dateKey, titles) ->
                        val eventDay = dateKey.substringAfter("-").toIntOrNull() ?: 0
                        Row(
                            Modifier.fillMaxWidth().padding(vertical = 5.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.Top
                        ) {
                            Text(
                                if (officialHolidays.contains(dateKey)) "تعطیل رسمی" else "",
                                color = Color(0xFFFF9999),
                                fontSize = 11.sp
                            )
                            Column(horizontalAlignment = Alignment.End, modifier = Modifier.weight(1f)) {
                                Text("${eventDay.faDigits()} ${monthName(month)}", color = Color(0xFFB8F5DF), fontWeight = FontWeight.Bold)
                                titles.forEach { title ->
                                    Text("• $title", color = Color.White, fontSize = 13.sp)
                                }
                            }
                        }
                        HorizontalDivider(color = Color(0x338EDED0))
                    }
                    if (monthEvents.isEmpty()) {
                        Text("برای این ماه مناسبتی ثبت نشده است", color = Color(0xFFD1EEE5), fontSize = 13.sp)
                    }
                }
            }

            Spacer(Modifier.height(12.dp))
            PersonalEventsSection(year = year, month = month, day = selectedDay)
        }
    }
}

@Composable
private fun PersonalEventsSection(year: Int, month: Int, day: Int) {
    val context = androidx.compose.ui.platform.LocalContext.current
    var events by remember { mutableStateOf(EventStorage.load(context)) }
    var showDialog by remember { mutableStateOf(false) }
    var editing by remember { mutableStateOf<PersonalEvent?>(null) }
    var title by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var eventYear by remember { mutableStateOf(year.toString()) }
    var eventMonth by remember { mutableStateOf(month.toString()) }
    var eventDay by remember { mutableStateOf(day.toString()) }
    var error by remember { mutableStateOf("") }

    val dayEvents = events.filter {
        it.year == year && it.month == month && it.day == day
    }

    fun openEditor(event: PersonalEvent?) {
        editing = event
        title = event?.title.orEmpty()
        description = event?.description.orEmpty()
        eventYear = (event?.year ?: year).toString()
        eventMonth = (event?.month ?: month).toString()
        eventDay = (event?.day ?: day).toString()
        error = ""
        showDialog = true
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0x553FFFFFFF))
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(14.dp),
            horizontalAlignment = Alignment.End
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                TextButton(onClick = { openEditor(null) }) {
                    Text("＋ افزودن رویداد", color = Color(0xFFB8F5DF))
                }
                Text("رویدادهای شخصی", color = Color.White, fontWeight = FontWeight.Bold)
            }
            if (dayEvents.isEmpty()) {
                Text(
                    "برای این روز رویداد شخصی ثبت نشده",
                    color = Color(0xFFD1EEE5),
                    fontSize = 13.sp
                )
            } else {
                dayEvents.forEach { event ->
                    HorizontalDivider(color = Color(0x558EDED0))
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(vertical = 7.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row {
                            TextButton(onClick = {
                                events = events.filterNot { it.id == event.id }
                                EventStorage.save(context, events)
                            }) { Text("حذف", color = Color(0xFFFFB4AB)) }
                            TextButton(onClick = { openEditor(event) }) {
                                Text("ویرایش", color = Color(0xFFB8F5DF))
                            }
                        }
                        Column(horizontalAlignment = Alignment.End) {
                            Text(event.title, color = Color.White, fontWeight = FontWeight.Bold)
                            if (event.description.isNotBlank()) {
                                Text(event.description, color = Color(0xFFD1EEE5), fontSize = 12.sp)
                            }
                        }
                    }
                }
            }
        }
    }

    if (showDialog) {
        AlertDialog(
            onDismissRequest = { showDialog = false },
            title = {
                Text(
                    if (editing == null) "ثبت رویداد جدید" else "ویرایش رویداد",
                    fontFamily = Vazirmatn
                )
            },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(
                        value = title,
                        onValueChange = { title = it },
                        label = { Text("عنوان رویداد") },
                        singleLine = true
                    )
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        OutlinedTextField(
                            value = eventDay,
                            onValueChange = { eventDay = it.filter(Char::isDigit).take(2) },
                            label = { Text("روز") },
                            modifier = Modifier.weight(1f),
                            singleLine = true
                        )
                        OutlinedTextField(
                            value = eventMonth,
                            onValueChange = { eventMonth = it.filter(Char::isDigit).take(2) },
                            label = { Text("ماه") },
                            modifier = Modifier.weight(1f),
                            singleLine = true
                        )
                        OutlinedTextField(
                            value = eventYear,
                            onValueChange = { eventYear = it.filter(Char::isDigit).take(4) },
                            label = { Text("سال") },
                            modifier = Modifier.weight(1.4f),
                            singleLine = true
                        )
                    }
                    OutlinedTextField(
                        value = description,
                        onValueChange = { description = it },
                        label = { Text("توضیحات (اختیاری)") },
                        minLines = 2
                    )
                    if (error.isNotBlank()) {
                        Text(error, color = MaterialTheme.colorScheme.error, fontSize = 12.sp)
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = {
                    val y = eventYear.toIntOrNull()
                    val m = eventMonth.toIntOrNull()
                    val d = eventDay.toIntOrNull()
                    if (title.isBlank()) {
                        error = "عنوان رویداد را وارد کن"
                    } else if (y == null || m == null || d == null ||
                        m !in 1..12 || d < 1 ||
                        runCatching { d > JalaliDate.monthLength(y, m) }.getOrDefault(true)
                    ) {
                        error = "تاریخ شمسی معتبر وارد کن"
                    } else {
                        val saved = EventStorage.create(y, m, d, title, description)
                        events = if (editing == null) {
                            events + saved
                        } else {
                            events.map { if (it.id == editing!!.id) saved.copy(id = editing!!.id) else it }
                        }
                        EventStorage.save(context, events)
                        showDialog = false
                    }
                }) { Text("ذخیره") }
            },
            dismissButton = {
                TextButton(onClick = { showDialog = false }) { Text("انصراف") }
            }
        )
    }
}
