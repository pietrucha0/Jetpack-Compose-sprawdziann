package com.example.jetpack_compose_sprawdzian

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.jetpack_compose_sprawdzian.ui.theme.JetpackComposesprawdzianTheme

// --- KOLORY ZGODNE Z PROJEKTEM ---
val DarkBg = Color(0xFF12140E)
val CardBg = Color(0xFF21211A) // To jest to "oliwkowe/ciemne" tło kart
val AccentGreen = Color(0xFFB4C97E)
val SecondaryText = Color(0xFF919283)

data class Task(
    val id: Int,
    val title: String,
    val description: String,
    val isDone: Boolean = false
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            JetpackComposesprawdzianTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = DarkBg
                ) {
                    TaskManagerScreen()
                }
            }
        }
    }
}

@Composable
fun TaskManagerScreen() {
    val context = LocalContext.current

    var taskTitle by remember { mutableStateOf("") }
    var taskDescription by remember { mutableStateOf("") }
    val tasks = remember { mutableStateListOf<Task>() }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .statusBarsPadding()
    ) {
        // --- NAGŁÓWEK ---
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.CheckCircle, contentDescription = null, tint = AccentGreen)
            Spacer(Modifier.width(8.dp))
            Text(
                "Task Manager",
                color = AccentGreen,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(Modifier.height(24.dp))

        // --- FORMULARZ DODAWANIA ---
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(CardBg, RoundedCornerShape(16.dp)) // Zaokrąglone tło formularza
                .padding(16.dp)
        ) {
            OutlinedTextField(
                value = taskTitle,
                onValueChange = { taskTitle = it },
                label = { Text("Task Title") },
                leadingIcon = { Icon(Icons.Default.Edit, contentDescription = null) },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    unfocusedTextColor = Color.White,
                    focusedTextColor = Color.White,
                    unfocusedBorderColor = SecondaryText,
                    focusedBorderColor = AccentGreen,
                    unfocusedLabelColor = SecondaryText,
                    focusedLabelColor = AccentGreen,
                    unfocusedLeadingIconColor = SecondaryText,
                    focusedLeadingIconColor = AccentGreen
                )
            )
            Spacer(Modifier.height(12.dp))
            OutlinedTextField(
                value = taskDescription,
                onValueChange = { taskDescription = it },
                label = { Text("Description") },
                leadingIcon = { Icon(Icons.Default.Info, contentDescription = null) },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    unfocusedTextColor = Color.White,
                    focusedTextColor = Color.White,
                    unfocusedBorderColor = SecondaryText,
                    focusedBorderColor = AccentGreen,
                    unfocusedLabelColor = SecondaryText,
                    focusedLabelColor = AccentGreen,
                    unfocusedLeadingIconColor = SecondaryText,
                    focusedLeadingIconColor = AccentGreen
                )
            )

            Row(
                Modifier.fillMaxWidth().padding(top = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Button(
                    modifier = Modifier.weight(1f),
                    onClick = {
                        if (taskTitle.isNotBlank()) {
                            tasks.add(Task(tasks.size, taskTitle, taskDescription))
                            taskTitle = ""
                            taskDescription = ""
                            Toast.makeText(context, "Task added successfully!", Toast.LENGTH_SHORT).show()
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = AccentGreen),
                    shape = RoundedCornerShape(50.dp)
                ) {
                    Icon(Icons.Default.Add, contentDescription = null, tint = Color.Black)
                    Spacer(Modifier.width(4.dp))
                    Text("Add Task", color = Color.Black)
                }

                OutlinedButton(
                    modifier = Modifier.weight(1f),
                    onClick = {
                        taskTitle = ""
                        taskDescription = ""
                    },
                    shape = RoundedCornerShape(50.dp),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = AccentGreen),
                    border = androidx.compose.foundation.BorderStroke(1.dp, AccentGreen)
                ) {
                    Icon(Icons.Default.Close, contentDescription = null)
                    Spacer(Modifier.width(4.dp))
                    Text("Clear")
                }
            }
        }

        Spacer(Modifier.height(32.dp))

        // --- NAGŁÓWEK LISTY ---
        Row(
            Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                "Tasks (${tasks.size})",
                color = Color.White,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )

            if (tasks.isNotEmpty()) {
                IconButton(onClick = { tasks.clear() }) {
                    Icon(Icons.Default.Delete, contentDescription = "Clear all", tint = Color(0xFFE57373))
                }
            }
        }

        Spacer(Modifier.height(12.dp))

        // --- LISTA LUB PUSTY EKRAN ---
        if (tasks.isEmpty()) {
            // TUTAJ POPRAWKA: Dodajemy Column z tłem CardBg dla obrazka
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(CardBg, RoundedCornerShape(16.dp)) // Oliwkowe tło kontenera obrazka
                    .padding(vertical = 40.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Image(
                    painter = painterResource(id = R.drawable.img_empty_tasks),
                    contentDescription = null,
                    modifier = Modifier.size(160.dp)
                )
                Spacer(Modifier.height(16.dp))
                Text("No tasks yet", color = SecondaryText, fontSize = 16.sp)
                Text("Add your first task above!", color = SecondaryText, fontSize = 14.sp)
            }
        } else {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                items(tasks) { task ->
                    TaskItem(task, onToggle = {
                        val index = tasks.indexOf(task)
                        tasks[index] = task.copy(isDone = !task.isDone)
                    })
                }
            }
        }
    }
}

@Composable
fun TaskItem(task: Task, onToggle: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = CardBg),
        shape = RoundedCornerShape(16.dp)
    ) {
        Row(
            Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(Modifier.weight(1f)) {
                Text(
                    task.title,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    fontSize = 16.sp
                )
                Text(
                    task.description,
                    color = SecondaryText,
                    fontSize = 14.sp
                )
            }

            IconButton(onClick = onToggle) {
                Icon(
                    imageVector = if (task.isDone) Icons.Default.CheckCircle else Icons.Default.Check,
                    contentDescription = null,
                    tint = if (task.isDone) Color.Green else SecondaryText,
                    modifier = Modifier.size(28.dp)
                )
            }
        }
    }
}