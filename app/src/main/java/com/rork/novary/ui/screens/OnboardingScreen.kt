package com.rork.novary.ui.screens

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.graphics.Color
import androidx.navigation.NavController
import com.rork.novary.ui.theme.NovaryAccent
import com.rork.novary.ui.theme.NovaryBlack
import com.rork.novary.ui.theme.NovaryCard
import com.rork.novary.ui.theme.NovaryGradientEnd
import com.rork.novary.ui.theme.NovaryGradientStart
import com.rork.novary.ui.theme.NovaryPrimary
import com.rork.novary.ui.theme.NovaryPrimaryLight
import com.rork.novary.ui.theme.NovarySuccess
import com.rork.novary.ui.theme.NovaryTextMuted
import com.rork.novary.ui.theme.NovaryTextPrimary
import com.rork.novary.ui.theme.NovaryTextSecondary
import kotlinx.coroutines.delay

private data class OnboardingPage(
    val icon: @Composable () -> Unit,
    val title: String,
    val description: String,
    val color: androidx.compose.ui.graphics.Color
)

@Composable
fun OnboardingScreen(navController: NavController) {
    var currentPage by remember { mutableIntStateOf(0) }
    var visible by remember { mutableStateOf(true) }

    val pages = listOf(
        OnboardingPage(
            icon = {
                Icon(
                    imageVector = Icons.Default.ConnectWithoutContact,
                    contentDescription = null,
                    modifier = Modifier.size(80.dp),
                    tint = NovaryPrimary
                )
            },
            title = "Connectez-vous",
            description = "Rejoignez la première communauté professionnelle africaine nouvelle génération. Partagez, apprenez, grandissez.",
            color = NovaryPrimary
        ),
        OnboardingPage(
            icon = {
                Icon(
                    imageVector = Icons.Default.Work,
                    contentDescription = null,
                    modifier = Modifier.size(80.dp),
                    tint = NovarySuccess
                )
            },
            title = "Opportunités Réelles",
            description = "Trouvez des missions freelance, des stages, et des opportunités uniques adaptées à votre profil et vos compétences.",
            color = NovarySuccess
        ),
        OnboardingPage(
            icon = {
                Icon(
                    imageVector = Icons.Default.Groups,
                    contentDescription = null,
                    modifier = Modifier.size(80.dp),
                    tint = NovaryAccent
                )
            },
            title = "Communauté Tech",
            description = "Partagez vos projets, recevez des feedbacks, participez à des challenges, et construisez votre portfolio.",
            color = NovaryAccent
        )
    )

    LaunchedEffect(Unit) {
        delay(100)
        visible = true
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(NovaryBlack)
    ) {
        // Background gradient orbs
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    brush = Brush.radialGradient(
                        colors = listOf(
                            NovaryPrimary.copy(alpha = 0.08f),
                            NovaryBlack
                        ),
                        center = androidx.compose.ui.geometry.Offset(
                            0.3f * 1000f,
                            0.2f * 2000f
                        )
                    )
                )
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(60.dp))

            // Logo
            Text(
                text = "NOVARY",
                style = MaterialTheme.typography.headlineLarge,
                fontWeight = FontWeight.ExtraBold,
                color = NovaryTextPrimary,
                letterSpacing = 4.sp
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Le réseau professionnel nouvelle génération",
                style = MaterialTheme.typography.bodyMedium,
                color = NovaryTextMuted,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(48.dp))

            // Animated page content
            AnimatedContent(
                targetState = currentPage,
                transitionSpec = {
                    (fadeIn(animationSpec = tween(500)) + slideInHorizontally { it / 2 })
                        .togetherWith(fadeOut(animationSpec = tween(300)) + slideOutHorizontally { -it / 2 })
                },
                label = "onboarding"
            ) { page ->
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    // Icon with glow
                    Box(
                        modifier = Modifier
                            .size(160.dp)
                            .clip(CircleShape)
                            .background(pages[page].color.copy(alpha = 0.1f)),
                        contentAlignment = Alignment.Center
                    ) {
                        pages[page].icon()
                    }

                    Spacer(modifier = Modifier.height(40.dp))

                    Text(
                        text = pages[page].title,
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold,
                        color = NovaryTextPrimary,
                        textAlign = TextAlign.Center
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                        text = pages[page].description,
                        style = MaterialTheme.typography.bodyLarge,
                        color = NovaryTextSecondary,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(horizontal = 16.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.weight(1f))

            // Page indicators
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.padding(bottom = 32.dp)
            ) {
                pages.indices.forEach { index ->
                    val isActive = index == currentPage
                    val width by animateDpAsState(
                        targetValue = if (isActive) 32.dp else 8.dp,
                        animationSpec = tween(300),
                        label = "indicator"
                    )
                    Box(
                        modifier = Modifier
                            .height(8.dp)
                            .width(width)
                            .clip(RoundedCornerShape(4.dp))
                            .background(
                                if (isActive) NovaryPrimary else NovaryTextMuted.copy(alpha = 0.3f)
                            )
                    )
                }
            }

            // Buttons
            if (currentPage < pages.size - 1) {
                Button(
                    onClick = { currentPage++ },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = NovaryPrimary
                    )
                ) {
                    Text(
                        text = "Continuer",
                        style = MaterialTheme.typography.titleMedium,
                        color = Color.White
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                        contentDescription = null,
                        tint = Color.White
                    )
                }
            } else {
                Button(
                    onClick = {
                        navController.navigate("login") {
                            popUpTo("onboarding") { inclusive = true }
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = NovaryPrimary
                    )
                ) {
                    Text(
                        text = "Commencer",
                        style = MaterialTheme.typography.titleMedium,
                        color = Color.White
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            TextButton(
                onClick = {
                    navController.navigate("login") {
                        popUpTo("onboarding") { inclusive = true }
                    }
                }
            ) {
                Text(
                    text = "Passer",
                    color = NovaryTextMuted,
                    style = MaterialTheme.typography.bodyMedium
                )
            }

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}
