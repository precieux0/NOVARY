package com.rork.novary.ui.screens

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.TrendingUp
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.rork.novary.ui.theme.*
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(navController: NavController) {
    var selectedTab by remember { mutableStateOf(0) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "NOVARY",
                        fontWeight = FontWeight.ExtraBold,
                        letterSpacing = 3.sp,
                        fontSize = 20.sp
                    )
                },
                actions = {
                    IconButton(onClick = { navController.navigate("notifications") }) {
                        BadgedBox(
                            badge = {
                                Badge(
                                    containerColor = NovaryError,
                                    contentColor = Color.White
                                ) {
                                    Text("3", fontSize = 10.sp)
                                }
                            }
                        ) {
                            Icon(
                                imageVector = Icons.Default.Notifications,
                                contentDescription = "Notifications",
                                tint = NovaryTextPrimary
                            )
                        }
                    }
                    IconButton(onClick = { navController.navigate("search") }) {
                        Icon(
                            imageVector = Icons.Default.Search,
                            contentDescription = "Recherche",
                            tint = NovaryTextPrimary
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = NovaryBlack,
                    titleContentColor = NovaryTextPrimary,
                    actionIconContentColor = NovaryTextPrimary
                )
            )
        },
        bottomBar = {
            NovaryBottomBar(
                selectedTab = selectedTab,
                onTabSelected = { selectedTab = it },
                navController = navController
            )
        },
        containerColor = NovaryBlack
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(NovaryBlack),
            contentPadding = PaddingValues(vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Welcome Section
            item {
                WelcomeSection(navController)
            }

            // Quick Stats
            item {
                QuickStatsRow()
            }

            // Trending Topics
            item {
                TrendingTopicsSection()
            }

            // Featured Opportunities
            item {
                FeaturedOpportunitiesSection(navController)
            }

            // Recent Activity
            item {
                RecentActivitySection()
            }

            // Community Highlights
            item {
                CommunityHighlightsSection()
            }
        }
    }
}

@Composable
private fun WelcomeSection(navController: NavController) {
    val infiniteTransition = rememberInfiniteTransition(label = "pulse")
    val scale by infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue = 1.02f,
        animationSpec = infiniteRepeatable(
            animation = tween(2000, easing = EaseInOutSine),
            repeatMode = RepeatMode.Reverse
        ),
        label = "scale"
    )

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
    ) {
        Text(
            text = "Bonjour !",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            color = NovaryTextPrimary
        )

        Spacer(modifier = Modifier.height(4.dp))

        Text(
            text = "Prêt à découvrir de nouvelles opportunités ?",
            style = MaterialTheme.typography.bodyMedium,
            color = NovaryTextSecondary
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Quick action cards
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            QuickActionCard(
                icon = Icons.Default.PostAdd,
                title = "Poster",
                subtitle = "Partager",
                color = NovaryPrimary,
                modifier = Modifier.weight(1f),
                onClick = { navController.navigate("create_post") }
            )
            QuickActionCard(
                icon = Icons.Default.Work,
                title = "Missions",
                subtitle = "Freelance",
                color = NovarySuccess,
                modifier = Modifier.weight(1f),
                onClick = { navController.navigate("jobs") }
            )
            QuickActionCard(
                icon = Icons.Default.Chat,
                title = "Messages",
                subtitle = "2 nouveaux",
                color = NovaryAccent,
                modifier = Modifier.weight(1f),
                onClick = { navController.navigate("messages") }
            )
        }
    }
}

@Composable
private fun QuickActionCard(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    subtitle: String,
    color: Color,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Surface(
        onClick = onClick,
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        color = NovaryCard
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape)
                    .background(color.copy(alpha = 0.15f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = color,
                    modifier = Modifier.size(24.dp)
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = title,
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.SemiBold,
                color = NovaryTextPrimary,
                textAlign = TextAlign.Center
            )

            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = NovaryTextMuted,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
private fun QuickStatsRow() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        StatCard(
            value = "2.4K",
            label = "Membres",
            icon = Icons.Default.Groups,
            modifier = Modifier.weight(1f)
        )
        StatCard(
            value = "156",
            label = "Missions",
            icon = Icons.Default.WorkOutline,
            modifier = Modifier.weight(1f)
        )
        StatCard(
            value = "89",
            label = "Projets",
            icon = Icons.Default.Code,
            modifier = Modifier.weight(1f)
        )
    }
}

@Composable
private fun StatCard(
    value: String,
    label: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        color = NovaryCard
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
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(NovaryPrimary.copy(alpha = 0.1f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = NovaryPrimary,
                    modifier = Modifier.size(20.dp)
                )
            }

            Column {
                Text(
                    text = value,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = NovaryTextPrimary
                )
                Text(
                    text = label,
                    style = MaterialTheme.typography.bodySmall,
                    color = NovaryTextMuted
                )
            }
        }
    }
}

@Composable
private fun TrendingTopicsSection() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Tendances",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                color = NovaryTextPrimary
            )
            TextButton(onClick = { }) {
                Text(
                    text = "Voir tout",
                    color = NovaryPrimary,
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        val topics = listOf(
            "#FlutterDev" to 234,
            "#Freelance" to 189,
            "#TechAfrique" to 156,
            "#Startup" to 142,
            "#Design" to 98
        )

        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            topics.forEach { (topic, count) ->
                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = NovaryElevated,
                    onClick = { }
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.TrendingUp,
                            contentDescription = null,
                            tint = NovaryPrimary,
                            modifier = Modifier.size(14.dp)
                        )
                        Text(
                            text = topic,
                            style = MaterialTheme.typography.bodySmall,
                            color = NovaryTextPrimary,
                            fontWeight = FontWeight.Medium
                        )
                        Text(
                            text = "$count",
                            style = MaterialTheme.typography.bodySmall,
                            color = NovaryTextMuted
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun FeaturedOpportunitiesSection(navController: NavController) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Opportunités en vedette",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                color = NovaryTextPrimary
            )
            TextButton(onClick = { navController.navigate("jobs") }) {
                Text(
                    text = "Voir tout",
                    color = NovaryPrimary,
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Featured job cards
        val jobs = listOf(
            Triple("Développeur Flutter Senior", "Remote · Freelance", "$2,500 - $4,000/mois"),
            Triple("UX/UI Designer", "Abidjan · CDI", "$1,500 - $2,500/mois"),
            Triple("Backend Engineer (Go)", "Remote · Freelance", "$3,000 - $5,000/mois")
        )

        jobs.forEach { (title, location, salary) ->
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = NovaryCard,
                onClick = { navController.navigate("job_detail/1") },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = title,
                            style = MaterialTheme.typography.bodyLarge,
                            fontWeight = FontWeight.SemiBold,
                            color = NovaryTextPrimary
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = location,
                            style = MaterialTheme.typography.bodySmall,
                            color = NovaryTextSecondary
                        )
                    }
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = NovarySuccess.copy(alpha = 0.15f)
                    ) {
                        Text(
                            text = salary,
                            style = MaterialTheme.typography.labelMedium,
                            color = NovarySuccess,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun RecentActivitySection() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
    ) {
        Text(
            text = "Activité récente",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.SemiBold,
            color = NovaryTextPrimary
        )

        Spacer(modifier = Modifier.height(8.dp))

        val activities = listOf(
            Pair("Marie K. a publié un nouveau projet", "Il y a 2 min"),
            Pair("John D. a commenté votre post", "Il y a 15 min"),
            Pair("Nouvelle mission disponible : DevOps", "Il y a 1h")
        )

        activities.forEach { (text, time) ->
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = NovaryCard,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(40.dp)
                                .clip(CircleShape)
                                .background(NovaryPrimary.copy(alpha = 0.1f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Notifications,
                                contentDescription = null,
                                tint = NovaryPrimary,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                        Text(
                            text = text,
                            style = MaterialTheme.typography.bodyMedium,
                            color = NovaryTextPrimary,
                            modifier = Modifier.weight(1f)
                        )
                    }
                    Text(
                        text = time,
                        style = MaterialTheme.typography.bodySmall,
                        color = NovaryTextMuted
                    )
                }
            }
        }
    }
}

@Composable
private fun CommunityHighlightsSection() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
    ) {
        Text(
            text = "Communauté",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.SemiBold,
            color = NovaryTextPrimary
        )

        Spacer(modifier = Modifier.height(8.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            CommunityCard(
                title = "Étudiants",
                count = "450",
                icon = Icons.Default.School,
                color = NovaryWarning,
                modifier = Modifier.weight(1f)
            )
            CommunityCard(
                title = "Freelances",
                count = "320",
                icon = Icons.Default.Laptop,
                color = NovaryPrimary,
                modifier = Modifier.weight(1f)
            )
            CommunityCard(
                title = "Créateurs",
                count = "180",
                icon = Icons.Default.Code,
                color = NovaryAccent,
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
private fun CommunityCard(
    title: String,
    count: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    color: Color,
    modifier: Modifier = Modifier
) {
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = NovaryCard,
        modifier = modifier
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape)
                    .background(color.copy(alpha = 0.15f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = color,
                    modifier = Modifier.size(24.dp)
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = count,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = NovaryTextPrimary
            )

            Text(
                text = title,
                style = MaterialTheme.typography.bodySmall,
                color = NovaryTextMuted
            )
        }
    }
}

@Composable
fun NovaryBottomBar(
    selectedTab: Int,
    onTabSelected: (Int) -> Unit,
    navController: NavController
) {
    val items = listOf(
        Triple("Accueil", Icons.Default.Home, "home"),
        Triple("Feed", Icons.Default.DynamicFeed, "feed"),
        Triple("Missions", Icons.Default.Work, "jobs"),
        Triple("Messages", Icons.Default.Chat, "messages"),
        Triple("Profil", Icons.Default.Person, "profile")
    )

    Surface(
        color = NovarySurface,
        tonalElevation = 0.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            items.forEachIndexed { index, (label, icon, route) ->
                val isSelected = selectedTab == index
                val color = if (isSelected) NovaryPrimary else NovaryTextMuted

                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier
                        .clickable {
                            onTabSelected(index)
                            navController.navigate(route) {
                                popUpTo("home") { saveState = true }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = label,
                        tint = color,
                        modifier = Modifier.size(24.dp)
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = label,
                        style = MaterialTheme.typography.labelSmall,
                        color = color
                    )
                }
            }
        }
    }
}
