package com.keepfound.app.ui.screens

import android.Manifest
import android.net.Uri
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.content.FileProvider
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.keepfound.app.ui.components.StandardButton
import com.keepfound.app.utils.AudioRecorder
import com.keepfound.app.viewmodel.KeepFoundViewModel
import kotlinx.coroutines.launch
import java.io.File
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddItemScreen(
    navController: NavController,
    viewModel: KeepFoundViewModel
) {
    val context = LocalContext.current
    var name by remember { mutableStateOf("") }
    var location by remember { mutableStateOf("") }
    var photoUri by remember { mutableStateOf<Uri?>(null) }
    var voiceNotePath by remember { mutableStateOf<String?>(null) }
    var isRecording by remember { mutableStateOf(false) }

    val recorder = remember { AudioRecorder(context) }
    val scope = rememberCoroutineScope()

    // Camera Logic
    var tempPhotoUri by remember { mutableStateOf<Uri?>(null) }
    
    fun createTempImageUri(): Uri {
        val timeStamp = SimpleDateFormat("yyyyMMdd_HHmmss", Locale.US).format(Date())
        val imageFileName = "JPEG_" + timeStamp + "_"
        val image = File.createTempFile(
            imageFileName, 
            ".jpg", 
            context.externalCacheDir
        )
        return FileProvider.getUriForFile(
            context,
            context.packageName + ".provider",
            image
        )
    }

    val cameraLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.TakePicture()
    ) { success ->
        if (success) {
            photoUri = tempPhotoUri
        }
    }

    val photoPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        if (isGranted) {
            tempPhotoUri = createTempImageUri()
            cameraLauncher.launch(tempPhotoUri!!)
        }
    }

    // Audio Logic
    val micPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        if (isGranted) {
            // Permission granted, user can tap record again
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .statusBarsPadding()
    ) {
        // Top Bar
        CenterAlignedTopAppBar(
            title = { Text("Add Item") },
            navigationIcon = {
                IconButton(onClick = { navController.popBackStack() }) {
                    Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                }
            }
        )

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Name Input
            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text("Item Name") },
                placeholder = { Text("e.g. Wallet, Keys") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            // Location Input
            OutlinedTextField(
                value = location,
                onValueChange = { location = it },
                label = { Text("Exact Location") },
                placeholder = { Text("e.g. Top drawer, Kitchen shelf") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            // Photo Section
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    if (photoUri != null) {
                        Box(contentAlignment = Alignment.TopEnd) {
                            AsyncImage(
                                model = photoUri,
                                contentDescription = "Captured Item",
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(200.dp)
                                    .clip(RoundedCornerShape(12.dp)),
                                contentScale = ContentScale.Crop
                            )
                            IconButton(
                                onClick = { photoUri = null },
                                modifier = Modifier
                                    .padding(8.dp)
                                    .background(MaterialTheme.colorScheme.surface, androidx.compose.foundation.shape.CircleShape)
                            ) {
                                Icon(Icons.Default.Delete, contentDescription = "Delete Photo")
                            }
                        }
                    } else {
                        Button(
                            onClick = { 
                                photoPermissionLauncher.launch(Manifest.permission.CAMERA)
                            },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("Take Photo")
                        }
                    }
                }
            }

            // Voice Note Section
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "Voice Note",
                        style = MaterialTheme.typography.titleSmall,
                        modifier = Modifier.align(Alignment.Start)
                    )
                    Text(
                        text = "Short audio describing the item or location",
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.align(Alignment.Start).padding(bottom = 8.dp)
                    )
                    
                    if (voiceNotePath != null) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("Voice note recorded")
                            IconButton(onClick = { voiceNotePath = null }) {
                                Icon(Icons.Default.Delete, contentDescription = "Delete Voice Note")
                            }
                        }
                    } else {
                        Button(
                            onClick = {
                                if (isRecording) {
                                    recorder.stop()
                                    isRecording = false
                                } else {
                                    micPermissionLauncher.launch(Manifest.permission.RECORD_AUDIO)
                                    val fileName = "voice_${System.currentTimeMillis()}.m4a"
                                    val file = File(context.filesDir, fileName)
                                    voiceNotePath = file.absolutePath
                                    recorder.start(file)
                                    isRecording = true
                                }
                            },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = if (isRecording) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.primary
                            ),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(if (isRecording) "Stop Recording" else "Start Recording")
                        }
                    }
                }
            }
        }

        // Save Button (Fixed at Bottom)
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shadowElevation = 8.dp
        ) {
            Box(Modifier.padding(16.dp)) {
                StandardButton(
                    text = "Save Item",
                    onClick = {
                        if (name.isBlank() || location.isBlank()) {
                            Toast.makeText(context, "Name and Location are required", Toast.LENGTH_SHORT).show()
                        } else {
                            viewModel.saveItem(name, location, photoUri?.toString(), voiceNotePath)
                            Toast.makeText(context, "Saved safely.", Toast.LENGTH_SHORT).show()
                            navController.popBackStack()
                        }
                    },
                    enabled = name.isNotBlank() && location.isNotBlank()
                )
            }
        }
    }
}
