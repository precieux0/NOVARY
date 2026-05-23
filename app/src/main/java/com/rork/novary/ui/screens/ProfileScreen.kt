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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.rork.novary.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(
    navController: NavController,
    userId: String? = null
) {
    var selectedTab by remember { mutableStateOf(4) }
    var isEditing by remember { mutableStateOf(false) }

    // Demo user data
    val user = remember {
        com.rork.novary.data.model.User(
            id = userId ?: "current",
            fullName = "Amara Diallo",
            headline = "Développeur Flutter Senior | Mobile Architect",
            bio = "Passionné par le développement mobile et l'innovation tech en Afrique. 5 ans d'expérience. Créateur de solutions qui impactent.",
            location = "Abidjan, Côte d'Ivoire",
            isFreelance = true,
            isAvailable = true,
            skills = listOf("Flutter", "Kotlin", "Swift", "Supabase", "UI/UX", "Firebase"),
            level = 5,
            badges = listOf("Top Freelance", "Expert Flutter", "Mentor"),
            socialLinks = com.rork.novary.data.model.SocialLinks(
                github = "github.com/amara",
                linkedin = "linkedin.com/in/amara",
                twitter = "twitter.com/amara",
                portfolio = "amara.dev"
            )
        )
    }

    val experiences = listOf(
        Triple("Développeur Flutter Senior", "TechCorp Africa", "2022 - Présent"),
        Triple("Mobile Developer", "StartupXYZ", "2020 - 2022"),
        Triple("Stage Développement", "Agence Web", "2019 - 2020")
    )

    val projects = listOf(
        Pair("E-Commerce App", "Application e-commerce complète avec Flutter + Supabase"),
        Pair("Health Tracker", "App de suivi de santé avec 10K+ téléchargements"),
        Pair("Fintech Dashboard", "Dashboard analytics pour une fintech ivoirienne")
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Profil") },
                navigationIcon = {
                    if (userId != null) {
                        IconButton(onClick = { navController.popBackStack() }) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = "Retour",
                                tint = NovaryTextPrimary
                            )
                        }
                    }
                },
                actions = {
                    if (userId == null) {
                        IconButton(onClick = { isEditing = !isEditing }) {
                            Icon(
                                imageVector = if (isEditing) Icons.Default.Close else Icons.Default.Edit,
                                contentDescription = "Éditer",
                                tint = NovaryTextPrimary
                            )
                        }
                        IconButton(onClick = { navController.navigate("settings") }) {
                            Icon(
                                imageVector = Icons.Default.Settings,
                                contentDescription = "Paramètres",
                                tint = NovaryTextPrimary
                            )
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = NovaryBlack,
                    titleContentColor = NovaryTextPrimary
                )
            )
        },
        bottomBar = {
            if (userId == null) {
                NovaryBottomBar(
                    selectedTab = selectedTab,
                    onTabSelected = { selectedTab = it },
                    navController = navController
                )
            }
        },
        containerColor = NovaryBlack
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(NovaryBlack),
            contentPadding = PaddingValues(bottom = 24.dp)
        ) {
            // Header with banner
            item {
                ProfileHeader(user = user)
            }

            // Stats
            item {
                ProfileStats()
            }

            // Skills
            item {
                SkillsSection(skills = user.skills)
            }

            // Badges
            item {
                BadgesSection(badges = user.badges)
            }

            // Bio
            item {
                BioSection(bio = user.bio)
            }

            // Social Links
            item {
                SocialLinksSection(socialLinks = user.socialLinks)
            }

            // Availability
            item {
                AvailabilityCard(isAvailable = user.isAvailable, isFreelance = user.isFreelance)
            }

            // Experience
            item {
                SectionHeader(title = "Expériences")
            }
            items(experiences) { (title, company, period) ->
                ExperienceCard(title = title, company = company, period = period)
            }

            // Projects
            item {
                SectionHeader(title = "Projets")
            }
            items(projects) { (title, description) ->
                ProjectCard(title = title, description = description)
            }

            // Level progress
            item {
                LevelSection(level = user.level)
            }
        }
    }
}

@Composable
private fun ProfileHeader(user: com.rork.novary.data.model.User) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(200.dp)
    ) {
        // Banner
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(140.dp)
                .background(
                    brush = Brush.horizontalGradient(
                        colors = listOf(NovaryPrimary, NovaryAccent)
                    )
                )
        )

        // Avatar
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(80.dp))

            Box(
                modifier = Modifier
                    .size(120.dp)
                    .clip(CircleShape)
                    .background(NovaryCard)
                    .padding(4.dp),
                contentAlignment = Alignment.Center
            ) {
                Box(
                    modifier = Modifier
                        .size(112.dp)
                        .clip(CircleShape)
                        .background(
                            Brush.radialGradient(
                                colors = listOf(NovaryPrimary.copy(alpha = 0.3f), NovaryAccent.copy(alpha = 0.1f))
                            )
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = user.fullName.take(2).uppercase(),
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold,
                        color = NovaryPrimaryLight
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = user.fullName,
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                color = NovaryTextPrimary
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = user.headline,
                style = MaterialTheme.typography.bodyMedium,
                color = NovaryTextSecondary,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.LocationOn,
                    contentDescription = null,
                    tint = NovaryTextMuted,
                    modifier = Modifier.size(16.dp)
                )
                Text(
                    text = user.location,
                    style = MaterialTheme.typography.bodySmall,
                    color = NovaryTextMuted
                )
            }
        }
    }
}

@Composable
private fun ProfileStats() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 16.dp),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        StatItem(value = "1,234", label = "Followers")
        StatItem(value = "567", label = "Following")
        StatItem(value = "89", label = "Projets")
        StatItem(value = "156", label = "Posts")
    }
}

@Composable
private fun StatItem(value: String, label: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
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

@Composable
private fun SkillsSection(skills: List<String>) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
    ) {
        SectionHeader(title = "Compétences")

        SkillsFlowRow(
            modifier = Modifier.fillMaxWidth()
        ) {
            skills.forEach { skill ->
                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = NovaryPrimary.copy(alpha = 0.15f)
                ) {
                    Text(
                        text = skill,
                        style = MaterialTheme.typography.bodySmall,
                        color = NovaryPrimary,
                        fontWeight = FontWeight.Medium,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun BadgesSection(badges: List<String>) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
    ) {
        SectionHeader(title = "Badges")

        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            badges.forEach { badge ->
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = NovaryWarning.copy(alpha = 0.15f),
                    modifier = Modifier.padding(vertical = 4.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Star,
                            contentDescription = null,
                            tint = NovaryWarning,
                            modifier = Modifier.size(16.dp)
                        )
                        Text(
                            text = badge,
                            style = MaterialTheme.typography.bodySmall,
                            color = NovaryWarning,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun BioSection(bio: String) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
    ) {
        SectionHeader(title = "À propos")

        Text(
            text = bio,
            style = MaterialTheme.typography.bodyMedium,
            color = NovaryTextSecondary,
            lineHeight = 22.sp
        )
    }
}

@Composable
private fun SocialLinksSection(socialLinks: com.rork.novary.data.model.SocialLinks) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
    ) {
        SectionHeader(title = "Liens")

        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            if (socialLinks.github.isNotEmpty()) {
                SocialLinkIcon(icon = Icons.Default.Code, label = "GitHub")
            }
            if (socialLinks.linkedin.isNotEmpty()) {
                SocialLinkIcon(icon = Icons.Default.Business, label = "LinkedIn")
            }
            if (socialLinks.twitter.isNotEmpty()) {
                SocialLinkIcon(icon = Icons.Default.Chat, label = "Twitter")
            }
            if (socialLinks.portfolio.isNotEmpty()) {
                SocialLinkIcon(icon = Icons.Default.Web, label = "Portfolio")
            }
        }
    }
}

@Composable
private fun SocialLinkIcon(icon: androidx.compose.ui.graphics.vector.ImageVector, label: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            modifier = Modifier
                .size(44.dp)
                .clip(CircleShape)
                .background(NovaryElevated),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = label,
                tint = NovaryPrimary,
                modifier = Modifier.size(20.dp)
            )
        }
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = NovaryTextMuted
        )
    }
}

@Composable
private fun AvailabilityCard(isAvailable: Boolean, isFreelance: Boolean) {
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = if (isAvailable) NovarySuccess.copy(alpha = 0.1f) else NovaryError.copy(alpha = 0.1f),
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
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
                    .size(12.dp)
                    .clip(CircleShape)
                    .background(if (isAvailable) NovarySuccess else NovaryError)
            )

            Column {
                Text(
                    text = if (isAvailable) "Disponible pour missions" else "Indisponible",
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.SemiBold,
                    color = if (isAvailable) NovarySuccess else NovaryError
                )
                if (isFreelance) {
                    Text(
                        text = "Freelance actif",
                        style = MaterialTheme.typography.bodySmall,
                        color = NovaryTextMuted
                    )
                }
            }
        }
    }
}

@Composable
private fun ExperienceCard(title: String, company: String, period: String) {
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = NovaryCard,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 4.dp)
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
                    .clip(RoundedCornerShape(12.dp))
                    .background(NovaryPrimary.copy(alpha = 0.15f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Work,
                    contentDescription = null,
                    tint = NovaryPrimary,
                    modifier = Modifier.size(24.dp)
                )
            }

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.SemiBold,
                    color = NovaryTextPrimary
                )
                Text(
                    text = company,
                    style = MaterialTheme.typography.bodyMedium,
                    color = NovaryTextSecondary
                )
                Text(
                    text = period,
                    style = MaterialTheme.typography.bodySmall,
                    color = NovaryTextMuted
                )
            }
        }
    }
}

@Composable
private fun ProjectCard(title: String, description: String) {
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = NovaryCard,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 4.dp)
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
                    .clip(RoundedCornerShape(12.dp))
                    .background(NovaryAccent.copy(alpha = 0.15f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Code,
                    contentDescription = null,
                    tint = NovaryAccent,
                    modifier = Modifier.size(24.dp)
                )
            }

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.SemiBold,
                    color = NovaryTextPrimary
                )
                Text(
                    text = description,
                    style = MaterialTheme.typography.bodyMedium,
                    color = NovaryTextSecondary
                )
            }

            Icon(
                imageVector = Icons.Default.ChevronRight,
                contentDescription = null,
                tint = NovaryTextMuted
            )
        }
    }
}

@Composable
private fun LevelSection(level: Int) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
    ) {
        SectionHeader(title = "Niveau $level")

        LinearProgressIndicator(
            progress = { 0.7f },
            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp)
                .clip(RoundedCornerShape(4.dp)),
            color = NovaryPrimary,
            trackColor = NovaryElevated
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "70% vers le niveau ${level + 1}",
            style = MaterialTheme.typography.bodySmall,
            color = NovaryTextMuted,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Composable
private fun SectionHeader(title: String) {
    Text(
        text = title,
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.SemiBold,
        color = NovaryTextPrimary,
        modifier = Modifier.padding(horizontal = 16.dp, vertical = 16.dp)
    )
}

@Composable
private fun SkillsFlowRow(
    modifier: Modifier = Modifier,
    content: @Composable androidx.compose.foundation.layout.FlowRowScope.() -> Unit
) {
    androidx.compose.foundation.layout.FlowRow(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
        content = content
    )
}
