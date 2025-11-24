package uz.mobilex.qiliq

// composeApp/src/commonMain/kotlin/MainScreen.kt

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun MainScreen() {
    val sheetController = rememberNativeSheetController()

    Scaffold { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                "iOS Native Sheet Test",
                style = MaterialTheme.typography.headlineMedium
            )

            Text(
                "Bu iOS native UISheetPresentationController ishlatadi",
                style = MaterialTheme.typography.bodyMedium,
                color = Color.Gray
            )

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = {
                    sheetController.show {
                        SimpleSheetContent(onClose = { sheetController.dismiss() })
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Open Simple Sheet")
            }

            Button(
                onClick = {
                    sheetController.show {
                        ComplexSheetContent(onClose = { sheetController.dismiss() })
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Open Complex Sheet")
            }

            Button(
                onClick = {
                    sheetController.show {
                        FormSheetContent(onClose = { sheetController.dismiss() })
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Open Form Sheet")
            }
        }
    }
}

@Composable
fun SimpleSheetContent(onClose: () -> Unit) {
    val sheetController = rememberNativeSheetController()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.surface)
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Simple Sheet", style = MaterialTheme.typography.titleLarge)
            TextButton(onClick = onClose) {
                Text("Done")
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text("Bu iOS native sheet!", style = MaterialTheme.typography.bodyLarge)
        Text("Lekin content Compose'da yozilgan", color = Color.Gray)

        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = {
                sheetController.show {
                    ComplexSheetContent(onClose = { sheetController.dismiss() })
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Open Complex Sheet")
        }
        ActionButton("Copy", "📋")
        ActionButton("Share", "↗️")
        ActionButton("Delete", "🗑️")
    }
}

@Composable
fun ComplexSheetContent(onClose: () -> Unit) {
    var selectedTab by remember { mutableStateOf(0) }
    val sheetController = rememberNativeSheetController()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.surface)
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Actions", style = MaterialTheme.typography.titleLarge)
            TextButton(onClick = onClose) {
                Text("Done")
            }
        }

        TabRow(selectedTabIndex = selectedTab) {
            Tab(
                selected = selectedTab == 0,
                onClick = { selectedTab = 0 },
                text = { Text("Favourites") }
            )
            Tab(
                selected = selectedTab == 1,
                onClick = { selectedTab = 1 },
                text = { Text("Safari") }
            )
            Tab(
                selected = selectedTab == 2,
                onClick = { selectedTab = 2 },
                text = { Text("Other") }
            )
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            when (selectedTab) {
                0 -> {
                    Button(
                        onClick = {
                            sheetController.show {
                                ComplexSheetContent(onClose = { sheetController.dismiss() })
                            }
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Open Complex Sheet")
                    }
                    ActionButton("Copy", "📋")
                    ActionButton("1Password", "🔑")
                    ActionButton("Paste", "📄")
                }
                1 -> {
                    ActionButton("Add to Reading List", "📖")
                    ActionButton("Add Bookmark", "🔖")
                    ActionButton("Add to Favourites", "⭐")
                    ActionButton("Find on Page", "🔍")
                }
                2 -> {
                    ActionButton("Print", "🖨️")
                    ActionButton("Markup", "✏️")
                    ActionButton("Save to Files", "📁")
                }
            }
        }
    }
}

@Composable
fun FormSheetContent(onClose: () -> Unit) {
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.surface)
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Contact Form", style = MaterialTheme.typography.titleLarge)
            TextButton(onClick = onClose) {
                Text("Cancel")
            }
        }

        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Name") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Email") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = message,
            onValueChange = { message = it },
            label = { Text("Message") },
            modifier = Modifier
                .fillMaxWidth()
                .height(150.dp),
            maxLines = 5
        )

        Button(
            onClick = {
                onClose()
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Submit")
        }
    }
}

@Composable
fun ActionButton(title: String, icon: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(icon, style = MaterialTheme.typography.titleLarge)
        Spacer(modifier = Modifier.width(12.dp))
        Text(title, style = MaterialTheme.typography.bodyLarge)
    }
}