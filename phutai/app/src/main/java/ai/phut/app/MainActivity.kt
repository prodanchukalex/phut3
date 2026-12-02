package ai.phut.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FitnessCenter
import androidx.compose.material.icons.filled.Forum
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.MonitorHeart
import androidx.compose.material.icons.filled.Send
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.StarBorder
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Black = Color(0xFF0D0D0F)
private val Charcoal = Color(0xFF1C1C21)
private val CardColor = Color(0xFF26262C)
private val Orange = Color(0xFFFF6A13)
private val Muted = Color(0xFF9A9AA6)

private val PhutColors = darkColorScheme(
    primary = Orange,
    onPrimary = Color.White,
    background = Black,
    onBackground = Color.White,
    surface = Charcoal,
    onSurface = Color.White,
    surfaceVariant = CardColor,
    onSurfaceVariant = Muted,
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialTheme(colorScheme = PhutColors) {
                PhutApp()
            }
        }
    }
}

private data class Tab(val label: String, val icon: ImageVector)

private val tabs = listOf(
    Tab("Today", Icons.Filled.Home),
    Tab("Coach", Icons.Filled.Forum),
    Tab("Train", Icons.Filled.FitnessCenter),
    Tab("Discipline", Icons.Filled.Shield),
    Tab("Health", Icons.Filled.MonitorHeart),
)

@Composable
private fun PhutApp() {
    var selected by remember { mutableIntStateOf(0) }
    Scaffold(
        containerColor = Black,
        bottomBar = {
            NavigationBar(containerColor = Charcoal) {
                tabs.forEachIndexed { index, tab ->
                    NavigationBarItem(
                        selected = selected == index,
                        onClick = { selected = index },
                        icon = { Icon(tab.icon, contentDescription = tab.label) },
                        label = { Text(tab.label, fontSize = 11.sp) },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = Color.White,
                            selectedTextColor = Orange,
                            indicatorColor = Orange,
                            unselectedIconColor = Muted,
                            unselectedTextColor = Muted,
                        ),
                    )
                }
            }
        },
    ) { padding ->
        Box(Modifier.fillMaxSize().padding(padding)) {
            when (selected) {
                0 -> TodayScreen()
                1 -> CoachScreen()
                2 -> TrainScreen()
                3 -> DisciplineScreen()
                else -> HealthScreen()
            }
        }
    }
}

@Composable
private fun ScreenTitle(title: String, subtitle: String? = null) {
    Column(Modifier.padding(top = 24.dp, bottom = 8.dp)) {
        Text(title, fontSize = 32.sp, fontWeight = FontWeight.Black)
        if (subtitle != null) Text(subtitle, color = Muted, fontSize = 14.sp)
    }
}

@Composable
private fun PhutCard(modifier: Modifier = Modifier, content: @Composable () -> Unit) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = CardColor),
    ) {
        Column(Modifier.padding(16.dp)) { content() }
    }
}

@Composable
private fun SampleNote() {
    Text(
        "Sample data. Real tracking is not connected yet.",
        color = Muted,
        fontSize = 12.sp,
        modifier = Modifier.padding(vertical = 4.dp),
    )
}

@Composable
private fun StarRow(filled: Int) {
    Row {
        repeat(5) { i ->
            Icon(
                imageVector = if (i < filled) Icons.Filled.Star else Icons.Outlined.StarBorder,
                contentDescription = null,
                tint = if (i < filled) Orange else Muted,
            )
        }
    }
}

@Composable
private fun TodayScreen() {
    LazyColumn(
        Modifier.fillMaxSize().padding(horizontal = 20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        item { ScreenTitle("PHUT.AI", "One coach for football, school and discipline") }
        item {
            PhutCard {
                Text("Yesterday's score", color = Muted, fontSize = 13.sp)
                Spacer(Modifier.height(6.dp))
                StarRow(filled = 4)
                Spacer(Modifier.height(8.dp))
                Text("Discipline and football were strong. Academics need attention.")
            }
        }
        item {
            PhutCard {
                Text("Football touches", color = Muted, fontSize = 13.sp)
                Text("6,400 / 10,000", fontSize = 28.sp, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(8.dp))
                LinearProgressIndicator(
                    progress = { 0.64f },
                    modifier = Modifier.fillMaxWidth(),
                    color = Orange,
                    trackColor = Charcoal,
                )
            }
        }
        item {
            PhutCard {
                Text("Readiness", color = Muted, fontSize = 13.sp)
                Text("Good to train", fontSize = 22.sp, fontWeight = FontWeight.Bold)
                Text("Moderate fatigue. Keep tomorrow's session technical.", color = Muted)
            }
        }
        item {
            PhutCard {
                Text("Tomorrow's priorities", color = Muted, fontSize = 13.sp)
                Spacer(Modifier.height(4.dp))
                Text("1. Morning prayer before scrolling")
                Text("2. Scanning drills before football")
                Text("3. One focused revision block")
            }
        }
        item { SampleNote() }
    }
}

private data class ChatMessage(val fromUser: Boolean, val text: String)

private fun prototypeReply(input: String): String {
    val t = input.lowercase()
    val body = when {
        "tiktok" in t || "snap" in t || "phone" in t ->
            "Open the Discipline tab and check today's limits. If you have been on your phone for an hour, put it down and do ten minutes of ball mastery."
        "midfield" in t || "scan" in t || "position" in t ->
            "Scan before the ball arrives, not after. Check both shoulders twice, then decide your first touch before you receive it."
        "study" in t || "exam" in t || "revision" in t ->
            "Start with your weakest subject. Do 25 minutes of active recall, then a 5 minute break."
        "tired" in t || "sleep" in t || "recover" in t ->
            "If you are tired, train lighter. Foam roll, stretch, and protect tonight's sleep."
        else ->
            "Tell me what you want to improve today: football, school, fitness or discipline."
    }
    return "$body\n\n(Prototype reply. A real AI backend is not connected yet.)"
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun CoachScreen() {
    val messages = remember {
        mutableStateListOf(
            ChatMessage(false, "I'm your coach. Ask me about football, school, fitness or discipline.")
        )
    }
    var input by remember { mutableStateOf("") }
    val listState = rememberLazyListState()

    LaunchedEffect(messages.size) {
        listState.animateScrollToItem(messages.lastIndex)
    }

    Column(Modifier.fillMaxSize().padding(horizontal = 20.dp)) {
        ScreenTitle("Coach")
        LazyColumn(
            Modifier.weight(1f),
            state = listState,
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            items(messages) { m ->
                Box(
                    Modifier.fillMaxWidth(),
                    contentAlignment = if (m.fromUser) Alignment.CenterEnd else Alignment.CenterStart,
                ) {
                    Box(
                        Modifier
                            .widthIn(max = 300.dp)
                            .background(
                                if (m.fromUser) Orange else CardColor,
                                RoundedCornerShape(16.dp),
                            )
                            .padding(12.dp)
                    ) { Text(m.text) }
                }
            }
        }
        Row(
            Modifier.fillMaxWidth().padding(vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            OutlinedTextField(
                value = input,
                onValueChange = { input = it },
                modifier = Modifier.weight(1f),
                placeholder = { Text("Ask your coach", color = Muted) },
                shape = RoundedCornerShape(24.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Orange,
                    unfocusedBorderColor = CardColor,
                    cursorColor = Orange,
                ),
            )
            IconButton(onClick = {
                val text = input.trim()
                if (text.isNotEmpty()) {
                    messages.add(ChatMessage(true, text))
                    messages.add(ChatMessage(false, prototypeReply(text)))
                    input = ""
                }
            }) {
                Icon(Icons.Filled.Send, contentDescription = "Send", tint = Orange)
            }
        }
    }
}

@Composable
private fun TrainScreen() {
    LazyColumn(
        Modifier.fillMaxSize().padding(horizontal = 20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        item { ScreenTitle("Train", "Sessions that fit your week") }
        item {
            PhutCard {
                Text("Next: Wednesday football, 7 PM", fontWeight = FontWeight.Bold)
                Text("Pre-session: 10 minutes of scanning and passing drills.", color = Muted)
            }
        }
        item {
            PhutCard {
                Text("Home workout", fontWeight = FontWeight.Bold)
                Text("Pull-ups, bag work, band activation, foam rolling.", color = Muted)
            }
        }
        item {
            PhutCard {
                Text("Football development", fontWeight = FontWeight.Bold)
                Text("Central midfield, defensive midfield, left-back, centre-back.", color = Muted)
            }
        }
        item { SampleNote() }
    }
}

@Composable
private fun LimitCard(name: String, usedMin: Int, limitMin: Int, note: String) {
    PhutCard {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text(name, fontWeight = FontWeight.Bold)
            Text("$usedMin / $limitMin min", color = Muted)
        }
        Spacer(Modifier.height(8.dp))
        LinearProgressIndicator(
            progress = { (usedMin.toFloat() / limitMin).coerceIn(0f, 1f) },
            modifier = Modifier.fillMaxWidth(),
            color = Orange,
            trackColor = Charcoal,
        )
        Spacer(Modifier.height(8.dp))
        Text(note, color = Muted, fontSize = 13.sp)
    }
}

@Composable
private fun DisciplineScreen() {
    LazyColumn(
        Modifier.fillMaxSize().padding(horizontal = 20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        item { ScreenTitle("Discipline", "Your limits for today") }
        item { LimitCard("TikTok", 55, 120, "Target 90 min. Reminder at 60, warning at 105, limit at 120.") }
        item { LimitCard("Snapchat", 6, 10, "Android cannot tell messaging from Spotlight, so this limits the whole app.") }
        item {
            PhutCard {
                Text("Huawei Browser", fontWeight = FontWeight.Bold)
                Text("Blocking is planned. It will block the app itself and never read browsing history.", color = Muted, fontSize = 13.sp)
            }
        }
        item {
            PhutCard {
                Text("Break mode", fontWeight = FontWeight.Bold)
                Text("Planned: pause scoring and reminders for a week, two weeks or a custom range.", color = Muted, fontSize = 13.sp)
            }
        }
        item { SampleNote() }
    }
}

@Composable
private fun HealthScreen() {
    LazyColumn(
        Modifier.fillMaxSize().padding(horizontal = 20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        item { ScreenTitle("Health", "From your Huawei Watch Fit 3") }
        item { PhutCard { Text("Steps", color = Muted, fontSize = 13.sp); Text("8,420", fontSize = 26.sp, fontWeight = FontWeight.Bold) } }
        item { PhutCard { Text("Resting heart rate", color = Muted, fontSize = 13.sp); Text("62 bpm", fontSize = 26.sp, fontWeight = FontWeight.Bold) } }
        item { PhutCard { Text("Sleep", color = Muted, fontSize = 13.sp); Text("7 h 40 min", fontSize = 26.sp, fontWeight = FontWeight.Bold) } }
        item {
            PhutCard {
                Text("Huawei Health link", fontWeight = FontWeight.Bold)
                Text("Not connected. Huawei Health does not share data with other apps automatically, so this needs a data export or Huawei's Health Kit.", color = Muted, fontSize = 13.sp)
            }
        }
        item { SampleNote() }
    }
}
