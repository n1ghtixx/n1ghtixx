package com.n1ghtixx.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.time.LocalTime
import java.time.format.DateTimeFormatter

private data class Lesson(val start: String, val end: String, val subject: String)

private val initialLessons = listOf(
    Lesson("08:30", "09:15", "Разговоры о важном"),
    Lesson("09:25", "10:10", "История"),
    Lesson("10:20", "11:05", "Алгебра"),
    Lesson("11:15", "12:00", "Русский язык"),
    Lesson("12:20", "13:05", "Биология"),
    Lesson("13:15", "14:00", "Естественно-научная грамотность")
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { N1ghtixxApp() }
    }
}

@Composable
fun N1ghtixxApp() {
    var selected by remember { mutableStateOf("Расписание") }
    var lessons by remember { mutableStateOf(initialLessons) }
    var note by remember { mutableStateOf("") }
    val bg = Color(0xFF090711)
    val panel = Color(0xFF171226)
    val purple = Color(0xFFB58CFF)

    MaterialTheme(colorScheme = darkColorScheme(
        background = bg, surface = panel, primary = purple,
        onBackground = Color.White, onSurface = Color.White
    )) {
        Scaffold(containerColor = bg, bottomBar = {
            NavigationBar(containerColor = panel) {
                listOf("Расписание", "Заметки", "n1ghtixx AI").forEach {
                    NavigationBarItem(
                        selected = selected == it,
                        onClick = { selected = it },
                        icon = { Text(if (it == "Расписание") "▦" else if (it == "Заметки") "✎" else "✦") },
                        label = { Text(it) }
                    )
                }
            }
        }) { padding ->
            Column(Modifier.fillMaxSize().padding(padding).padding(18.dp)) {
                Text("n1ghtixx", color = purple, fontSize = 30.sp, fontWeight = FontWeight.Black)
                Text("ТВОЙ ДЕНЬ ПОД КОНТРОЛЕМ", color = Color.LightGray, fontSize = 10.sp)
                Spacer(Modifier.height(20.dp))
                when (selected) {
                    "Расписание" -> {
                        val now = LocalTime.now()
                        val current = lessons.firstOrNull {
                            val s = LocalTime.parse(it.start)
                            val e = LocalTime.parse(it.end)
                            !now.isBefore(s) && now.isBefore(e)
                        }
                        Card(colors = CardDefaults.cardColors(containerColor = panel), shape = RoundedCornerShape(20.dp)) {
                            Column(Modifier.padding(16.dp)) {
                                Text("СЕЙЧАС", color = purple, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                                Text(current?.subject ?: "Сейчас нет урока", fontSize = 21.sp, fontWeight = FontWeight.Bold)
                                Text(current?.let { "${it.start} — ${it.end}" } ?: "Посмотри расписание ниже", color = Color.LightGray)
                            }
                        }
                        Spacer(Modifier.height(16.dp))
                        Text("ПОНЕДЕЛЬНИК", color = purple, fontWeight = FontWeight.Bold)
                        Spacer(Modifier.height(8.dp))
                        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            items(lessons) { lesson ->
                                Card(colors = CardDefaults.cardColors(containerColor = panel), shape = RoundedCornerShape(14.dp)) {
                                    Row(Modifier.fillMaxWidth().padding(13.dp), verticalAlignment = Alignment.CenterVertically) {
                                        Text("${lesson.start}\n${lesson.end}", color = purple, fontSize = 13.sp)
                                        Spacer(Modifier.width(16.dp))
                                        Text(lesson.subject, fontWeight = FontWeight.SemiBold)
                                    }
                                }
                            }
                        }
                    }
                    "Заметки" -> {
                        Text("МОИ ЗАМЕТКИ", color = purple, fontWeight = FontWeight.Bold)
                        OutlinedTextField(value = note, onValueChange = { note = it }, label = { Text("Новая заметка") }, modifier = Modifier.fillMaxWidth())
                        Text("Пока заметка хранится до закрытия приложения.", color = Color.LightGray, fontSize = 12.sp)
                    }
                    else -> {
                        Text("n1ghtixx AI", color = purple, fontSize = 22.sp, fontWeight = FontWeight.Bold)
                        Text("Привет! Я локальный помощник-заготовка. Пока умею показывать разделы приложения. Подключение полноценной офлайн-модели будет отдельным этапом.", color = Color.White)
                    }
                }
            }
        }
    }
}
