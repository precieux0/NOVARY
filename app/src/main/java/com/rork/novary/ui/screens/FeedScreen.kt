package com.rork.novary.ui.screens

import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Comment
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import coil3.compose.AsyncImage
import com.rork.novary.data.model.Post
import com.rork.novary.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FeedScreen(navController: NavController) {
    var selectedTab by remember { mutableStateOf(1) }
    var showCreatePost by remember { mutableStateOf(false) }

    val posts = remember {
        listOf(
            Post(
                id = "1",
                userId = "1",
                content = "Je viens de terminer mon projet Flutter pour une startup ivoirienne ! L'application est maintenant disponible sur le Play Store. Merci à la communauté NOVARY pour le support.",
                hashtags = listOf("#Flutter", "#Startup", "#CotedIvoire"),
                likesCount = 234,
                commentsCount = 45,
                repostsCount = 12,
                createdAt = "2026-05-22T10:30:00Z",
                author = com.rork.novary.data.model.User(
                    id = "1",
                    fullName = "Amara Diallo",
                    headline = "Développeur Flutter Senior",
                    avatarUrl = null
                )
            ),
            Post(
                id = "2",
                userId = "2",
                content = "Recherche un UX/UI designer pour un projet fintech basé à Abidjan. Budget : $3,000. Durée : 2 mois. Contactez-moi si intéressé !",
                hashtags = listOf("#Hiring", "#UXUI", "#Fintech", "#Abidjan"),
                likesCount = 89,
                commentsCount = 23,
                repostsCount = 34,
                createdAt = "2026-05-22T08:15:00Z",
                author = com.rork.novary.data.model.User(
                    id = "2",
                    fullName = "Koffi Mensah",
                    headline = "CEO @ Fintech Africa",
                    avatarUrl = null
                )
            ),
            Post(
                id = "3",
                userId = "3",
                content = "Conseil pour les étudiants en informatique : commencez à contribuer à des projets open source dès votre 2ème année. C'est le meilleur portfolio que vous puissiez avoir.",
                hashtags = listOf("#Conseil", "#OpenSource", "#Etudiants", "#Dev"),
                likesCount = 567,
                commentsCount = 78,
                repostsCount = 156,
                createdAt = "2026-05-21T18:45:00Z",
                author = com.rork.novary.data.model.User(
                    id = "3",
                    fullName = "Aïcha Touré",
                    headline = "Tech Lead @ Novary",
                    avatarUrl = null
                )
            ),
            Post(
                id = "4",
                userId = "4",
                content = "J'ai créé un tutoriel complet sur Supabase + Flutter. N'hésitez pas à consulter mon portfolio pour y accéder. Questions bienvenues !",
                hashtags = listOf("#Supabase", "#Flutter", "#Tutoriel"),
                likesCount = 312,
                commentsCount = 56,
                repostsCount = 89,
                createdAt = "2026-05-21T14:20:00Z",
                author = com.rork.novary.data.model.User(
                    id = "4",
                    fullName = "Ibrahim Sissoko",
                    headline = "Fullstack Developer",
                    avatarUrl = null
                )
            ),
            Post(
                id = "5",
                userId = "5",
                content = "Annonce : NOVARY recrute ! Nous cherchons un développeur backend Go avec expérience en microservices. Remote friendly. DM ouvert.",
                hashtags = listOf("#Recrutement", "#Go", "#Backend", "#Remote"),
                likesCount = 178,
                commentsCount = 34,
                repostsCount = 67,
                createdAt = "2026-05-21T09:00:00Z",
                author = com.rork.novary.data.model.User(
                    id = "5",
                    fullName = "Fatou Ndiaye",
                    headline = "CTO @ Novary",
                    avatarUrl = null
                )
            )
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Feed",
                        fontWeight = FontWeight.SemiBold
                    )
                },
                actions = {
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
                    titleContentColor = NovaryTextPrimary
                )
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { showCreatePost = true },
                containerColor = NovaryPrimary,
                shape = CircleShape
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Nouveau post",
                    tint = Color.White
                )
            }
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
            contentPadding = PaddingValues(vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            // Create post hint
            item {
                CreatePostHint(navController)
            }

            // Filter chips
            item {
                FilterChipsRow()
            }

            // Posts
            items(posts) { post ->
                PostCard(post = post, navController = navController)
            }
        }
    }
}

@Composable
private fun CreatePostHint(navController: NavController) {
    Surface(
        color = NovaryCard,
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
            .clickable { navController.navigate("create_post") }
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
                    .background(NovaryPrimary.copy(alpha = 0.15f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Person,
                    contentDescription = null,
                    tint = NovaryPrimary,
                    modifier = Modifier.size(20.dp)
                )
            }

            Text(
                text = "Quoi de neuf ? Partagez une idée, un projet...",
                style = MaterialTheme.typography.bodyMedium,
                color = NovaryTextMuted,
                modifier = Modifier.weight(1f)
            )

            Icon(
                imageVector = Icons.Default.Image,
                contentDescription = null,
                tint = NovaryTextMuted,
                modifier = Modifier.size(24.dp)
            )
        }
    }
}

@Composable
private fun FilterChipsRow() {
    val filters = listOf("Tout", "Freelance", "Étudiants", "Tech", "Design", "Offres")
    var selectedFilter by remember { mutableStateOf(0) }

    Row(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
    ) {
        filters.forEachIndexed { index, filter ->
            val isSelected = selectedFilter == index
            FilterChip(
                selected = isSelected,
                onClick = { selectedFilter = index },
                label = {
                    Text(
                        text = filter,
                        style = MaterialTheme.typography.bodySmall,
                        fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Normal
                    )
                },
                colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = NovaryPrimary,
                    selectedLabelColor = Color.White,
                    containerColor = NovaryElevated,
                    labelColor = NovaryTextSecondary
                ),
                shape = RoundedCornerShape(20.dp)
            )
        }
    }
}

@Composable
private fun PostCard(post: Post, navController: NavController) {
    var liked by remember { mutableStateOf(false) }
    var saved by remember { mutableStateOf(false) }
    var likesCount by remember { mutableIntStateOf(post.likesCount) }

    Surface(
        color = NovaryCard,
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            // Author header
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier.clickable {
                        navController.navigate("profile/${post.author?.id}")
                    }
                ) {
                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .clip(CircleShape)
                            .background(
                                if (post.author?.id?.toIntOrNull()?.rem(2) == 0) NovaryPrimary.copy(alpha = 0.2f)
                                else NovaryAccent.copy(alpha = 0.2f)
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = post.author?.fullName?.take(1) ?: "?",
                            color = if (post.author?.id?.toIntOrNull()?.rem(2) == 0) NovaryPrimary else NovaryAccent,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Column {
                        Text(
                            text = post.author?.fullName ?: "Utilisateur",
                            style = MaterialTheme.typography.bodyLarge,
                            fontWeight = FontWeight.SemiBold,
                            color = NovaryTextPrimary
                        )
                        Text(
                            text = post.author?.headline ?: "",
                            style = MaterialTheme.typography.bodySmall,
                            color = NovaryTextMuted,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }

                IconButton(onClick = { /* more options */ }) {
                    Icon(
                        imageVector = Icons.Default.MoreVert,
                        contentDescription = "Plus",
                        tint = NovaryTextMuted
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Content
            Text(
                text = post.content,
                style = MaterialTheme.typography.bodyMedium,
                color = NovaryTextPrimary,
                lineHeight = 22.sp
            )

            // Hashtags
            if (post.hashtags.isNotEmpty()) {
                Spacer(modifier = Modifier.height(8.dp))
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    post.hashtags.forEach { hashtag ->
                        Text(
                            text = hashtag,
                            style = MaterialTheme.typography.bodySmall,
                            color = NovaryPrimary,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Timestamp
            Text(
                text = formatTimestamp(post.createdAt),
                style = MaterialTheme.typography.bodySmall,
                color = NovaryTextMuted
            )

            Spacer(modifier = Modifier.height(12.dp))

            HorizontalDivider(color = NovaryBorder.copy(alpha = 0.5f))

            Spacer(modifier = Modifier.height(8.dp))

            // Actions
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                PostAction(
                    icon = if (liked) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                    label = "$likesCount",
                    tint = if (liked) NovaryError else NovaryTextMuted,
                    onClick = {
                        liked = !liked
                        likesCount += if (liked) 1 else -1
                    }
                )
                PostAction(
                    icon = Icons.AutoMirrored.Filled.Comment,
                    label = "${post.commentsCount}",
                    tint = NovaryTextMuted,
                    onClick = { navController.navigate("post_comments/${post.id}") }
                )
                PostAction(
                    icon = Icons.Default.Repeat,
                    label = "${post.repostsCount}",
                    tint = NovaryTextMuted,
                    onClick = { }
                )
                PostAction(
                    icon = if (saved) Icons.Default.Bookmark else Icons.Default.BookmarkBorder,
                    label = "",
                    tint = if (saved) NovaryPrimary else NovaryTextMuted,
                    onClick = { saved = !saved }
                )
                PostAction(
                    icon = Icons.AutoMirrored.Filled.Send,
                    label = "",
                    tint = NovaryTextMuted,
                    onClick = { }
                )
            }
        }
    }
}

@Composable
private fun PostAction(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    tint: Color,
    onClick: () -> Unit
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(4.dp),
        modifier = Modifier.clickable(onClick = onClick)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = tint,
            modifier = Modifier.size(20.dp)
        )
        if (label.isNotEmpty()) {
            Text(
                text = label,
                style = MaterialTheme.typography.bodySmall,
                color = tint
            )
        }
    }
}

private fun formatTimestamp(timestamp: String): String {
    return "Il y a 2h" // Simplified for demo
}
