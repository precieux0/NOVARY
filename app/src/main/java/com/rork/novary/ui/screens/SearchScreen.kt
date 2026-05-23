package com.rork.novary.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.rork.novary.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchScreen(navController: NavController) {
    var searchQuery by remember { mutableStateOf("") }
    var activeTab by remember { mutableStateOf(0) }
    val tabs = listOf("Tout", "Personnes", "Missions", "Posts")

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    OutlinedTextField(
                        value = searchQuery,
                        onValueChange = { searchQuery = it },
                        placeholder = { Text("Rechercher...") },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.Search,
                                contentDescription = null,
                                tint = NovaryTextMuted
                            )
                        },
                        singleLine = true,
                        shape = RoundedCornerShape(16.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = NovaryPrimary,
                            unfocusedBorderColor = NovaryBorder,
                            focusedContainerColor = NovaryCard,
                            unfocusedContainerColor = NovaryCard,
                            focusedTextColor = NovaryTextPrimary,
                            unfocusedTextColor = NovaryTextPrimary
                        ),
                        modifier = Modifier.fillMaxWidth()
                    )
                },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Retour",
                            tint = NovaryTextPrimary
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = NovaryBlack,
                    titleContentColor = NovaryTextPrimary
                )
            )
        },
        containerColor = NovaryBlack
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(NovaryBlack)
        ) {
            // Tabs
            ScrollableTabRow(
                selectedTabIndex = activeTab,
                containerColor = NovaryBlack,
                contentColor = NovaryPrimary,
                edgePadding = 16.dp
            ) {
                tabs.forEachIndexed { index, title ->
                    Tab(
                        selected = activeTab == index,
                        onClick = { activeTab = index },
                        text = {
                            Text(
                                text = title,
                                color = if (activeTab == index) NovaryPrimary else NovaryTextMuted,
                                fontWeight = if (activeTab == index) FontWeight.SemiBold else FontWeight.Normal
                            )
                        }
                    )
                }
            }

            if (searchQuery.isEmpty()) {
                // Recent searches
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    item {
                        Text(
                            text = "Recherches récentes",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.SemiBold,
                            color = NovaryTextPrimary,
                            modifier = Modifier.padding(bottom = 8.dp)
                        )
                    }

                    val recentSearches = listOf(
                        "Développeur Flutter",
                        "Designer UX/UI",
                        "Remote Africa",
                        "Stage développement",
                        "Fintech"
                    )

                    items(recentSearches) { search ->
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = NovaryCard,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.History,
                                    contentDescription = null,
                                    tint = NovaryTextMuted,
                                    modifier = Modifier.size(20.dp)
                                )
                                Text(
                                    text = search,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = NovaryTextSecondary,
                                    modifier = Modifier.weight(1f)
                                )
                                Icon(
                                    imageVector = Icons.Default.NorthWest,
                                    contentDescription = null,
                                    tint = NovaryTextMuted,
                                    modifier = Modifier.size(16.dp)
                                )
                            }
                        }
                    }

                    item {
                        Spacer(modifier = Modifier.height(16.dp))
                        Text(
                            text = "Suggestions",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.SemiBold,
                            color = NovaryTextPrimary,
                            modifier = Modifier.padding(bottom = 8.dp)
                        )
                    }

                    val suggestions = listOf(
                        Pair("#FlutterDev", "234 posts"),
                        Pair("#Freelance", "189 posts"),
                        Pair("#TechAfrique", "156 posts")
                    )

                    items(suggestions) { (tag, count) ->
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = NovaryCard,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Tag,
                                    contentDescription = null,
                                    tint = NovaryPrimary,
                                    modifier = Modifier.size(20.dp)
                                )
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = tag,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = NovaryTextPrimary,
                                        fontWeight = FontWeight.Medium
                                    )
                                    Text(
                                        text = count,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = NovaryTextMuted
                                    )
                                }
                            }
                        }
                    }
                }
            } else {
                // Search results
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    item {
                        Text(
                            text = "Résultats pour \"$searchQuery\"",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.SemiBold,
                            color = NovaryTextPrimary,
                            modifier = Modifier.padding(bottom = 8.dp)
                        )
                    }

                    // Demo results
                    val results = listOf(
                        Triple("Amara Diallo", "Développeur Flutter Senior", "Abidjan"),
                        Triple("Koffi Mensah", "CEO @ Fintech Africa", "Lagos"),
                        Triple("Aïcha Touré", "Tech Lead @ Novary", "Dakar")
                    )

                    items(results) { (name, headline, location) ->
                        Surface(
                            shape = RoundedCornerShape(16.dp),
                            color = NovaryCard,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(48.dp)
                                        .clip(CircleShape)
                                        .background(NovaryPrimary.copy(alpha = 0.15f)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = name.take(1),
                                        color = NovaryPrimary,
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.Bold
                                    )
                                }

                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = name,
                                        style = MaterialTheme.typography.bodyLarge,
                                        fontWeight = FontWeight.SemiBold,
                                        color = NovaryTextPrimary
                                    )
                                    Text(
                                        text = headline,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = NovaryTextSecondary
                                    )
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.LocationOn,
                                            contentDescription = null,
                                            tint = NovaryTextMuted,
                                            modifier = Modifier.size(14.dp)
                                        )
                                        Text(
                                            text = location,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = NovaryTextMuted
                                        )
                                    }
                                }

                                Icon(
                                    imageVector = Icons.Default.PersonAdd,
                                    contentDescription = null,
                                    tint = NovaryPrimary,
                                    modifier = Modifier.size(24.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
