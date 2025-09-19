package com.example.compose5

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Divider
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.datastore.preferences.preferencesDataStore
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.datastore.core.DataStore
import androidx.datastore.dataStore
import androidx.datastore.preferences.core.stringPreferencesKey
import com.example.compose5.ui.theme.Compose5Theme
import androidx.compose.runtime.collectAsState
import androidx.datastore.preferences.core.edit
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch

//val Context.dataStore by preferencesDataStore(name = "Info")

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            UserScreen()
        }
    }
}

//val NAME = stringPreferencesKey("name")
//val EMAIL = stringPreferencesKey("email")
//
//@OptIn(ExperimentalMaterial3Api::class)
//@Composable
//fun UsersScreen() {
//    val context = LocalContext.current
//    val scope = rememberCoroutineScope()
//    val nameFlow = context.dataStore.data.map { it[NAME] ?: "No Name" }
//    val emailFlow = context.dataStore.data.map { it[EMAIL] ?: "No Email" }
//
//    val name by nameFlow.collectAsState(initial = "Loading Name")
//    val email by emailFlow.collectAsState(initial = "Loading Email")
//
//    var nameInput by remember { mutableStateOf("") }
//    var emailInput by remember { mutableStateOf("") }
//
//    Scaffold(
//        topBar = { TopAppBar(title = {Text("DataStore Simple Demo")}) }
//    ) { padding ->
//        Column(
//            modifier = Modifier
//                .padding(padding),
//            verticalArrangement = Arrangement.spacedBy(12.dp)
//        ) {
//            OutlinedTextField(
//                value = nameInput,
//                onValueChange = { nameInput = it },
//                label = { Text("Enter Name") }
//            )
//            OutlinedTextField(
//                value = emailInput,
//                onValueChange = { emailInput = it },
//                label = { Text("Enter Email") }
//            )
//            Button(onClick = {
//                scope.launch {
//                    context.dataStore.edit { prefs ->
//                        prefs[NAME] = nameInput
//                        prefs[EMAIL] = emailInput
//                    }
//                }
//            }) {
//                Text("Save")
//            }
//
//            Text("Saved Name: $name")
//            Text("Saved Name: $email")
//        }
//    }
//}