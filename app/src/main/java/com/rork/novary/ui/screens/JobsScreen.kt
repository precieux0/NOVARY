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
import androidx.navigation.NavController
import com.rork.novary.data.model.Job
import com.rork.novary.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun JobsScreen(navController: NavController) {
    var selectedTab by remember { mutableStateOf(2) }
    var searchQuery by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf("Tout") }

    val categories = listOf("Tout", "Dev", "Design", "Marketing", "Data", "Product")

    val jobs = remember {
        listOf(
            Job(
                id = "1",
                title = "Développeur Flutter Senior",
                description = "Nous recherchons un développeur Flutter expérimenté pour rejoindre notre équipe produit. Vous serez responsable du développement de nouvelles fonctionnalités et de l'amélioration continue de notre application mobile.",
                requirements = listOf("3+ ans Flutter", "State management", "CI/CD", "Testing"),
                skills = listOf("Flutter", "Dart", "Firebase", "Git"),
                jobType = "freelance",
                category = "Dev",
                location = "Remote",
                isRemote = true,
                budget = "$2,500 - $4,000",
                currency = "USD",
                status = "open",
                applicationsCount = 12,
                employer = com.rork.novary.data.model.User(
                    fullName = "TechCorp Africa",
                    headline = "Startup Fintech"
                )
            ),
            Job(
                id = "2",
                title = "UX/UI Designer",
                description = "Création d'interfaces utilisateur modernes et accessibles pour une application mobile fintech. Design system et prototypes Figma requis.",
                requirements = listOf("Portfolio", "Figma", "Design system", "User research"),
                skills = listOf("Figma", "UI Design", "Prototyping", "User Research"),
                jobType = "cdi",
                category = "Design",
                location = "Abidjan",
                isRemote = false,
                budget = "$1,500 - $2,500",
                currency = "USD",
                status = "open",
                applicationsCount = 8,
                employer = com.rork.novary.data.model.User(
                    fullName = "Fintech Africa",
                    headline = "Fintech"
                )
            ),
            Job(
                id = "3",
                title = "Backend Engineer (Go)",
                description = "Développement de microservices en Go pour notre plateforme de paiement. Expérience avec PostgreSQL, Redis, et Docker requise.",
                requirements = listOf("Go", "PostgreSQL", "Docker", "Microservices"),
                skills = listOf("Go", "PostgreSQL", "Redis", "Docker", "Kubernetes"),
                jobType = "freelance",
                category = "Dev",
                location = "Remote",
                isRemote = true,
                budget = "$3,000 - $5,000",
                currency = "USD",
                status = "open",
                applicationsCount = 5,
                employer = com.rork.novary.data.model.User(
                    fullName = "PayAfrica",
                    headline = "Fintech"
                )
            ),
            Job(
                id = "4",
                title = "Data Analyst",
                description = "Analyse de données utilisateurs et création de dashboards pour l'équipe produit. SQL, Python, et outils de visualisation requis.",
                requirements = listOf("SQL", "Python", "Data viz", "Statistics"),
                skills = listOf("Python", "SQL", "Tableau", "Pandas"),
                jobType = "stage",
                category = "Data",
                location = "Dakar",
                isRemote = true,
                budget = "$800 - $1,200",
                currency = "USD",
                status = "open",
                applicationsCount = 20,
                employer = com.rork.novary.data.model.User(
                    fullName = "DataCorp",
                    headline = "Analytics"
                )
            ),
            Job(
                id = "5",
                title = "Product Manager",
                description = "Gestion de produit pour une marketplace B2B. Roadmap, user stories, et coordination avec les équipes tech et business.",
                requirements = listOf("Product", "Agile", "Analytics", "Communication"),
                skills = listOf("Product Management", "Agile", "Jira", "Analytics"),
                jobType = "cdi",
                category = "Product",
                location = "Lagos",
                isRemote = false,
                budget = "$2,000 - $3,500",
                currency = "USD",
                status = "open",
                applicationsCount = 15,
                employer = com.rork.novary.data.model.User(
                    fullName = "MarketPro",
                    headline = "B2B Marketplace"
                )
            )
        )
    }

    val filteredJobs = jobs.filter { job ->
        (selectedCategory == "Tout" || job.category == selectedCategory) &&
        (searchQuery.isEmpty() ||
            job.title.contains(searchQuery, ignoreCase = true) ||
            job.description.contains(searchQuery, ignoreCase = true) ||
            job.skills.any { it.contains(searchQuery, ignoreCase = true) })
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Opportunités") },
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
                onClick = { navController.navigate("create_job") },
                containerColor = NovaryPrimary,
                shape = CircleShape
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Nouvelle offre",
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
            contentPadding = PaddingValues(vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Search bar
            item {
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    placeholder = { Text("Rechercher une mission...") },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Default.Search,
                            contentDescription = null,
                            tint = NovaryTextMuted
                        )
                    },
                    shape = RoundedCornerShape(16.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = NovaryPrimary,
                        unfocusedBorderColor = NovaryBorder,
                        focusedContainerColor = NovaryCard,
                        unfocusedContainerColor = NovaryCard,
                        focusedTextColor = NovaryTextPrimary,
                        unfocusedTextColor = NovaryTextPrimary
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                )
            }

            // Categories
            item {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                ) {
                    categories.forEach { category ->
                        val isSelected = selectedCategory == category
                        FilterChip(
                            selected = isSelected,
                            onClick = { selectedCategory = category },
                            label = {
                                Text(
                                    text = category,
                                    style = MaterialTheme.typography.bodySmall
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

            // Results count
            item {
                Text(
                    text = "${filteredJobs.size} opportunité${if (filteredJobs.size > 1) "s" else ""}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = NovaryTextMuted,
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
            }

            // Jobs list
            items(filteredJobs) { job ->
                JobCard(job = job, navController = navController)
            }
        }
    }
}

@Composable
private fun JobCard(job: Job, navController: NavController) {
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = NovaryCard,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
            .clickable { navController.navigate("job_detail/${job.id}") }
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            // Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .clip(CircleShape)
                            .background(NovaryPrimary.copy(alpha = 0.15f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = job.employer?.fullName?.take(1) ?: "?",
                            color = NovaryPrimary,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Column {
                        Text(
                            text = job.employer?.fullName ?: "Entreprise",
                            style = MaterialTheme.typography.bodyLarge,
                            fontWeight = FontWeight.SemiBold,
                            color = NovaryTextPrimary
                        )
                        Text(
                            text = job.employer?.headline ?: "",
                            style = MaterialTheme.typography.bodySmall,
                            color = NovaryTextMuted
                        )
                    }
                }

                // Type badge
                val typeColor = when (job.jobType) {
                    "freelance" -> NovarySuccess
                    "cdi" -> NovaryPrimary
                    "stage" -> NovaryWarning
                    else -> NovaryTextMuted
                }

                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = typeColor.copy(alpha = 0.15f)
                ) {
                    Text(
                        text = job.jobType.uppercase(),
                        style = MaterialTheme.typography.labelSmall,
                        color = typeColor,
                        fontWeight = FontWeight.Medium,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Title
            Text(
                text = job.title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = NovaryTextPrimary
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Description
            Text(
                text = job.description,
                style = MaterialTheme.typography.bodyMedium,
                color = NovaryTextSecondary,
                maxLines = 3,
                overflow = TextOverflow.Ellipsis
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Skills
            Row(
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                job.skills.take(4).forEach { skill ->
                    Surface(
                        shape = RoundedCornerShape(6.dp),
                        color = NovaryElevated
                    ) {
                        Text(
                            text = skill,
                            style = MaterialTheme.typography.bodySmall,
                            color = NovaryTextSecondary,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            HorizontalDivider(color = NovaryBorder.copy(alpha = 0.5f))

            Spacer(modifier = Modifier.height(8.dp))

            // Footer
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(
                            imageVector = if (job.isRemote) Icons.Default.Wifi else Icons.Default.LocationOn,
                            contentDescription = null,
                            tint = NovaryTextMuted,
                            modifier = Modifier.size(16.dp)
                        )
                        Text(
                            text = if (job.isRemote) "Remote" else job.location,
                            style = MaterialTheme.typography.bodySmall,
                            color = NovaryTextMuted
                        )
                    }

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.AttachMoney,
                            contentDescription = null,
                            tint = NovaryTextMuted,
                            modifier = Modifier.size(16.dp)
                        )
                        Text(
                            text = job.budget,
                            style = MaterialTheme.typography.bodySmall,
                            color = NovaryTextMuted
                        )
                    }
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.People,
                        contentDescription = null,
                        tint = NovaryTextMuted,
                        modifier = Modifier.size(16.dp)
                    )
                    Text(
                        text = "${job.applicationsCount} candidature${if (job.applicationsCount > 1) "s" else ""}",
                        style = MaterialTheme.typography.bodySmall,
                        color = NovaryTextMuted
                    )
                }
            }
        }
    }
}
