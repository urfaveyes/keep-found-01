package com.keepfound.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.keepfound.app.R
import com.keepfound.app.navigation.Screen
import com.keepfound.app.ui.components.KeepFoundCard
import com.keepfound.app.ui.components.KeepFoundTopBar
import com.keepfound.app.viewmodel.KeepFoundViewModel

@Composable
fun HomeScreen(
    navController: NavController,
    viewModel: KeepFoundViewModel
) {
    val recentItem by viewModel.recentItem.collectAsState()
    val allItems by viewModel.allItems.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .statusBarsPadding()
    ) {
        KeepFoundTopBar(title = stringResource(id = R.string.app_name))
        
        // Subtitle/Tagline below TopBar
        Text(
            text = stringResource(id = R.string.tagline),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(start = 16.dp, top = 8.dp, bottom = 16.dp)
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Memory Vault Card
            KeepFoundCard(
                onClick = { navController.navigate(Screen.Vault.route) },
                backgroundColor = Color(0xFF1A1F2C) // Dark custom color for vault
            ) {
                Text(
                    text = "MEMORY VAULT",
                    style = MaterialTheme.typography.labelSmall,
                    color = Color.White.copy(alpha = 0.7f)
                )
                Spacer(modifier = Modifier.height(8.dp))
                val count = allItems.size
                Text(
                    text = if (count == 0) "Your vault is empty" else "Items safely stored",
                    style = MaterialTheme.typography.headlineMedium,
                    color = Color.White
                )
                Spacer(modifier = Modifier.height(4.dp))
                val subtitle = when (count) {
                    0 -> "Add items to keep them safe"
                    1 -> "1 item safely remembered"
                    else -> "$count items safely remembered"
                }
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.White.copy(alpha = 0.7f)
                )
            }

            // Recent Item Section (Only if exists)
            recentItem?.let { item ->
                Text(
                    text = "Recently Added",
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.padding(top = 8.dp, bottom = 4.dp)
                )
                KeepFoundCard(
                    onClick = { navController.navigate(Screen.Detail.createRoute(item.id)) }
                ) {
                    Text(
                        text = item.name,
                        style = MaterialTheme.typography.titleLarge
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "in ${item.location}",
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }

            // Action Buttons Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Add Item Card
                Card(
                    onClick = { navController.navigate(Screen.AddItem.route) },
                    modifier = Modifier
                        .weight(1f)
                        .height(160.dp),
                    shape = androidx.compose.foundation.shape.RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primary)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(16.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Add,
                            contentDescription = null,
                            tint = Color.White.copy(alpha = 0.3f),
                            modifier = Modifier
                                .size(48.dp)
                                .align(Alignment.TopStart)
                        )
                        Column(modifier = Modifier.align(Alignment.BottomStart)) {
                            Text(
                                text = "Save an Item",
                                style = MaterialTheme.typography.titleMedium,
                                color = Color.White,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "Store location",
                                style = MaterialTheme.typography.bodySmall,
                                color = Color.White.copy(alpha = 0.8f)
                            )
                        }
                    }
                }

                // Search Item Card
                Card(
                    onClick = { navController.navigate(Screen.Search.route) },
                    modifier = Modifier
                        .weight(1f)
                        .height(160.dp),
                    shape = androidx.compose.foundation.shape.RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(16.dp)
                    ) {
                        // Gradient Icon Background
                        Box(
                            modifier = Modifier
                                .size(48.dp)
                                .background(
                                    brush = Brush.linearGradient(
                                        colors = listOf(Color(0xFF6200EA), Color(0xFFBB86FC))
                                    ),
                                    shape = androidx.compose.foundation.shape.CircleShape
                                )
                                .align(Alignment.TopStart),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Search,
                                contentDescription = null,
                                tint = Color.White
                            )
                        }

                        Column(modifier = Modifier.align(Alignment.BottomStart)) {
                            Text(
                                text = "Find an Item",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "Search by voice or text",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
        }
    }
}
