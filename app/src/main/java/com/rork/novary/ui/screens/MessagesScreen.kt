package com.rork.novary.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.rork.novary.data.model.Conversation
import com.rork.novary.data.model.Message
import com.rork.novary.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MessagesScreen(navController: NavController) {
    var selectedTab by remember { mutableStateOf(3) }

    val conversations = remember {
        listOf(
            Conversation(
                id = "1",
                participant1Id = "current",
                participant2Id = "2",
                lastMessage = Message(
                    id = "1",
                    conversationId = "1",
                    senderId = "2",
                    content = "Salut ! Tu as vu la nouvelle mission Flutter ?",
                    createdAt = "2026-05-22T10:30:00Z",
                    sender = com.rork.novary.data.model.User(
                        fullName = "Koffi Mensah"
                    )
                ),
                unreadCount = 2,
                updatedAt = "2026-05-22T10:30:00Z",
                otherParticipant = com.rork.novary.data.model.User(
                    fullName = "Koffi Mensah",
                    headline = "CEO @ Fintech Africa",
                    avatarUrl = null
                )
            ),
            Conversation(
                id = "2",
                participant1Id = "current",
                participant2Id = "3",
                lastMessage = Message(
                    id = "2",
                    conversationId = "2",
                    senderId = "3",
                    content = "Merci pour le feedback sur mon portfolio !",
                    createdAt = "2026-05-22T09:15:00Z",
                    sender = com.rork.novary.data.model.User(
                        fullName = "Aïcha Touré"
                    )
                ),
                unreadCount = 0,
                updatedAt = "2026-05-22T09:15:00Z",
                otherParticipant = com.rork.novary.data.model.User(
                    fullName = "Aïcha Touré",
                    headline = "Tech Lead @ Novary",
                    avatarUrl = null
                )
            ),
            Conversation(
                id = "3",
                participant1Id = "current",
                participant2Id = "4",
                lastMessage = Message(
                    id = "3",
                    conversationId = "3",
                    senderId = "current",
                    content = "Super projet ! On se call demain ?",
                    createdAt = "2026-05-21T18:30:00Z",
                    sender = com.rork.novary.data.model.User(
                        fullName = "Amara Diallo"
                    )
                ),
                unreadCount = 0,
                updatedAt = "2026-05-21T18:30:00Z",
                otherParticipant = com.rork.novary.data.model.User(
                    fullName = "Ibrahim Sissoko",
                    headline = "Fullstack Developer",
                    avatarUrl = null
                )
            ),
            Conversation(
                id = "4",
                participant1Id = "current",
                participant2Id = "5",
                lastMessage = Message(
                    id = "4",
                    conversationId = "4",
                    senderId = "5",
                    content = "Ta candidature pour le poste Backend a été retenue !",
                    createdAt = "2026-05-21T14:00:00Z",
                    sender = com.rork.novary.data.model.User(
                        fullName = "Fatou Ndiaye"
                    )
                ),
                unreadCount = 1,
                updatedAt = "2026-05-21T14:00:00Z",
                otherParticipant = com.rork.novary.data.model.User(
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
                title = { Text("Messages") },
                actions = {
                    IconButton(onClick = { navController.navigate("new_message") }) {
                        Icon(
                            imageVector = Icons.Default.Add,
                            contentDescription = "Nouveau message",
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
            verticalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            items(conversations) { conversation ->
                ConversationItem(
                    conversation = conversation,
                    onClick = {
                        navController.navigate("chat/${conversation.id}")
                    }
                )
            }
        }
    }
}

@Composable
private fun ConversationItem(conversation: Conversation, onClick: () -> Unit) {
    Surface(
        color = NovaryCard,
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Avatar
            Box(
                modifier = Modifier
                    .size(56.dp)
                    .clip(CircleShape)
                    .background(
                        if (conversation.otherParticipant?.id?.toIntOrNull()?.rem(2) == 0)
                            NovaryPrimary.copy(alpha = 0.2f)
                        else
                            NovaryAccent.copy(alpha = 0.2f)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = conversation.otherParticipant?.fullName?.take(2)?.uppercase() ?: "??",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = if (conversation.otherParticipant?.id?.toIntOrNull()?.rem(2) == 0)
                        NovaryPrimary else NovaryAccent
                )
            }

            // Content
            Column(modifier = Modifier.weight(1f)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = conversation.otherParticipant?.fullName ?: "Utilisateur",
                        style = MaterialTheme.typography.bodyLarge,
                        fontWeight = if (conversation.unreadCount > 0) FontWeight.SemiBold else FontWeight.Normal,
                        color = NovaryTextPrimary
                    )
                    Text(
                        text = formatTime(conversation.updatedAt),
                        style = MaterialTheme.typography.bodySmall,
                        color = NovaryTextMuted
                    )
                }

                Spacer(modifier = Modifier.height(2.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = conversation.lastMessage?.content ?: "",
                        style = MaterialTheme.typography.bodyMedium,
                        color = if (conversation.unreadCount > 0) NovaryTextSecondary else NovaryTextMuted,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f)
                    )

                    if (conversation.unreadCount > 0) {
                        Spacer(modifier = Modifier.width(8.dp))
                        Box(
                            modifier = Modifier
                                .size(20.dp)
                                .clip(CircleShape)
                                .background(NovaryPrimary),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "${conversation.unreadCount}",
                                color = Color.White,
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }

                Text(
                    text = conversation.otherParticipant?.headline ?: "",
                    style = MaterialTheme.typography.bodySmall,
                    color = NovaryTextMuted,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

private fun formatTime(timestamp: String): String {
    return "2h"
}
