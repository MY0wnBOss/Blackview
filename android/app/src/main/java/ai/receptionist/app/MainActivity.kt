package ai.receptionist.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                var enabled by remember { mutableStateOf(false) }
                var mode by remember { mutableStateOf("Personal + Business") }
                Surface(Modifier.fillMaxSize()) {
                    Column(Modifier.padding(24.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
                        Text("Receptionist Ai", style = MaterialTheme.typography.headlineMedium)
                        Text("Your local-first AI call assistant")
                        Card {
                            Column(Modifier.padding(16.dp)) {
                                Text("Receptionist status")
                                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                                    Switch(checked = enabled, onCheckedChange = { enabled = it })
                                    Text(if (enabled) "Enabled" else "Paused")
                                }
                            }
                        }
                        Text("Mode")
                        listOf("Personal", "Business", "Personal + Business").forEach {
                            Row {
                                RadioButton(selected = mode == it, onClick = { mode = it })
                                Text(it, modifier = Modifier.padding(top = 12.dp))
                            }
                        }
                        Text("Phone screening requires you to enable Receptionist Ai in Android call-screening settings. Screening does not automatically answer cellular calls.")
                        Button(onClick = { /* Add RoleManager ROLE_CALL_SCREENING onboarding */ }) {
                            Text("Set up call screening")
                        }
                        OutlinedButton(onClick = { /* Navigate to appointments */ }) { Text("Appointments") }
                        OutlinedButton(onClick = { /* Navigate to call history */ }) { Text("Call history") }
                    }
                }
            }
        }
    }
}
