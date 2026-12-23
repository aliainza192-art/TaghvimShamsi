package ir.example.taghvimshamsi

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject
import java.util.UUID

data class PersonalEvent(
    val id: String,
    val year: Int,
    val month: Int,
    val day: Int,
    val title: String,
    val description: String = ""
)

object EventStorage {
    private const val PREFS = "personal_calendar_events"
    private const val KEY_EVENTS = "events"

    fun load(context: Context): List<PersonalEvent> {
        val raw = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .getString(KEY_EVENTS, "[]") ?: "[]"
        return runCatching {
            val array = JSONArray(raw)
            (0 until array.length()).map { index ->
                val item = array.getJSONObject(index)
                PersonalEvent(
                    id = item.getString("id"),
                    year = item.getInt("year"),
                    month = item.getInt("month"),
                    day = item.getInt("day"),
                    title = item.getString("title"),
                    description = item.optString("description", "")
                )
            }
        }.getOrDefault(emptyList())
    }

    fun save(context: Context, events: List<PersonalEvent>) {
        val array = JSONArray()
        events.forEach { event ->
            array.put(JSONObject().apply {
                put("id", event.id)
                put("year", event.year)
                put("month", event.month)
                put("day", event.day)
                put("title", event.title)
                put("description", event.description)
            })
        }
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .edit().putString(KEY_EVENTS, array.toString()).apply()
        CalendarWidgetRenderer.updateAll(context)
    }

    fun create(
        year: Int, month: Int, day: Int, title: String, description: String
    ) = PersonalEvent(
        id = UUID.randomUUID().toString(),
        year = year, month = month, day = day,
        title = title.trim(), description = description.trim()
    )
}
