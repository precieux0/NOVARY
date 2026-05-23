package com.rork.novary.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.rork.novary.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun LegalScreenScaffold(
    navController: NavController,
    title: String,
    content: @Composable () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(title) },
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
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(NovaryBlack),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                content()
            }
        }
    }
}

@Composable
fun LegalNoticeScreen(navController: NavController) {
    LegalScreenScaffold(navController = navController, title = "Mentions Légales") {
        Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
            LegalSection(title = "Éditeur du site") {
                LegalText("Nom de la société : Okitakoy Corp")
                LegalText("Fondée par : Précieux Okitakoy")
                LegalText("Adresse : Modifiable via les paramètres administrateur")
                LegalText("Email support : support@okitakoycorp.com")
            }

            LegalSection(title = "Hébergement") {
                LegalText("NOVARY est hébergé sur des infrastructures cloud sécurisées.")
                LegalText("Les données sont stockées via Supabase (PostgreSQL) et respectent les normes de sécurité internationales.")
            }

            LegalSection(title = "Propriété intellectuelle") {
                LegalText("L'ensemble du contenu de NOVARY (textes, images, logos, code source) est la propriété exclusive d'Okitakoy Corp.")
                LegalText("Toute reproduction, distribution ou utilisation sans autorisation écrite préalable est strictement interdite.")
            }

            LegalSection(title = "Responsabilité") {
                LegalText("Okitakoy Corp s'efforce d'assurer l'exactitude des informations diffusées sur NOVARY.")
                LegalText("La plateforme ne saurait être tenue responsable des contenus publiés par ses utilisateurs.")
            }

            LegalSection(title = "Contact") {
                LegalText("Pour toute question relative aux mentions légales, contactez-nous à :")
                LegalText("Email : legal@okitakoycorp.com")
                LegalText("Support : support@okitakoycorp.com")
            }
        }
    }
}

@Composable
fun PrivacyPolicyScreen(navController: NavController) {
    LegalScreenScaffold(navController = navController, title = "Politique de Confidentialité") {
        Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
            LegalSection(title = "Collecte des données") {
                LegalText("NOVARY collecte les données nécessaires au fonctionnement de la plateforme :")
                LegalBullet("Nom, prénom, email")
                LegalBullet("Photo de profil, bio, compétences")
                LegalBullet("Expériences professionnelles, projets, portfolio")
                LegalBullet("Données de navigation (anonymisées)")
                LegalText("Nous ne collectons que les données strictement nécessaires et avec votre consentement explicite.")
            }

            LegalSection(title = "Utilisation des données") {
                LegalText("Vos données sont utilisées pour :")
                LegalBullet("Créer et personnaliser votre profil")
                LegalBullet("Mettre en relation professionnelle")
                LegalBullet("Vous proposer des opportunités adaptées")
                LegalBullet("Améliorer la plateforme")
            }

            LegalSection(title = "Sécurité et stockage") {
                LegalText("Vos données sont stockées sur Supabase (PostgreSQL) avec chiffrement AES-256.")
                LegalText("Nous utilisons des connexions HTTPS/TLS pour toutes les transmissions de données.")
                LegalText("Les mots de passe sont hashés avec bcrypt et jamais stockés en clair.")
            }

            LegalSection(title = "Vos droits (RGPD)") {
                LegalText("Conformément au RGPD, vous disposez des droits suivants :")
                LegalBullet("Droit d'accès à vos données")
                LegalBullet("Droit de rectification")
                LegalBullet("Droit à l'effacement (droit à l'oubli)")
                LegalBullet("Droit à la portabilité")
                LegalBullet("Droit d'opposition au traitement")
                LegalText("Pour exercer vos droits, contactez-nous à : privacy@okitakoycorp.com")
            }

            LegalSection(title = "Suppression de compte") {
                LegalText("Vous pouvez supprimer votre compte à tout moment depuis les paramètres.")
                LegalText("La suppression est définitive et entraîne l'effacement de toutes vos données personnelles sous 30 jours.")
            }

            LegalSection(title = "Cookies") {
                LegalText("NOVARY utilise des cookies essentiels au fonctionnement de la plateforme.")
                LegalText("Nous n'utilisons pas de cookies tiers à des fins de tracking publicitaire.")
            }
        }
    }
}

@Composable
fun TermsOfServiceScreen(navController: NavController) {
    LegalScreenScaffold(navController = navController, title = "Conditions d'Utilisation") {
        Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
            LegalSection(title = "Acceptation des conditions") {
                LegalText("En utilisant NOVARY, vous acceptez les présentes conditions d'utilisation.")
                LegalText("Si vous n'acceptez pas ces conditions, veuillez ne pas utiliser la plateforme.")
            }

            LegalSection(title = "Compte utilisateur") {
                LegalText("Vous devez créer un compte pour accéder à certaines fonctionnalités.")
                LegalText("Vous êtes responsable de la confidentialité de vos identifiants.")
                LegalText("Vous devez fournir des informations exactes et à jour.")
            }

            LegalSection(title = "Comportements interdits") {
                LegalText("Les comportements suivants sont strictement interdits :")
                LegalBullet("Harcèlement, intimidation ou discrimination")
                LegalBullet("Contenu illégal, diffamatoire ou frauduleux")
                LegalBullet("Spam, phishing ou tentatives d'escroquerie")
                LegalBullet("Usurpation d'identité")
                LegalBullet("Contenu violant la propriété intellectuelle")
                LegalBullet("Activités nuisibles à la sécurité de la plateforme")
            }

            LegalSection(title = "Contenu utilisateur") {
                LegalText("Vous conservez les droits sur le contenu que vous publiez.")
                LegalText("Vous accordez à NOVARY une licence non exclusive pour afficher votre contenu sur la plateforme.")
                LegalText("NOVARY se réserve le droit de modérer ou supprimer tout contenu inapproprié.")
            }

            LegalSection(title = "Responsabilités") {
                LegalText("NOVARY est une plateforme de mise en relation et ne garantit pas l'aboutissement des collaborations.")
                LegalText("Les utilisateurs sont responsables des échanges et transactions effectués via la plateforme.")
            }

            LegalSection(title = "Sanctions") {
                LegalText("En cas de violation des conditions d'utilisation, NOVARY peut :")
                LegalBullet("Avertir l'utilisateur")
                LegalBullet("Suspendre temporairement le compte")
                LegalBullet("Supprimer définitivement le compte")
                LegalBullet("Signaler aux autorités compétentes si nécessaire")
            }

            LegalSection(title = "Modifications") {
                LegalText("NOVARY se réserve le droit de modifier ces conditions à tout moment.")
                LegalText("Les utilisateurs seront notifiés des modifications importantes.")
            }
        }
    }
}

@Composable
fun FAQScreen(navController: NavController) {
    LegalScreenScaffold(navController = navController, title = "FAQ") {
        Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
            LegalSection(title = "Qu'est-ce que NOVARY ?") {
                LegalText("NOVARY est une plateforme professionnelle nouvelle génération dédiée aux freelances, étudiants, développeurs, créateurs tech, designers et entrepreneurs africains. Notre mission est de créer un réseau professionnel moderne, humain et orienté opportunités réelles.")
            }

            LegalSection(title = "Comment fonctionne la plateforme ?") {
                LegalText("Créez votre profil professionnel, partagez vos projets, publiez sur le feed, explorez les missions freelance, et connectez-vous avec d'autres professionnels via la messagerie intégrée.")
            }

            LegalSection(title = "Comment devenir freelance sur NOVARY ?") {
                LegalText("1. Créez un compte avec votre email\n2. Complétez votre profil avec vos compétences\n3. Activez le statut 'Disponible pour missions'\n4. Postulez aux offres qui vous correspondent\n5. Construisez votre réputation avec les badges et avis")
            }

            LegalSection(title = "Comment créer un portfolio ?") {
                LegalText("Votre profil NOVARY sert de portfolio professionnel. Ajoutez vos projets, expériences, compétences et liens vers vos créations externes (GitHub, Behance, etc.).")
            }

            LegalSection(title = "À propos d'Okitakoy Corp") {
                LegalText("Okitakoy Corp est une entreprise technologique fondée par Précieux Okitakoy avec la vision de créer des plateformes numériques modernes pour l'Afrique et le monde.")
            }

            LegalSection(title = "Vision et Mission") {
                LegalText("Vision : Devenir la plateforme professionnelle de référence pour l'Afrique numérique.")
                LegalText("Mission : Connecter les talents africains avec des opportunités mondiales grâce à la technologie.")
            }

            LegalSection(title = "Contact") {
                LegalText("Email support : support@okitakoycorp.com")
                LegalText("Site web : okitakoycorp.com")
                LegalText("Pour les partenariats : partnerships@okitakoycorp.com")
            }

            LegalSection(title = "Futur du projet") {
                LegalText("NOVARY évolue constamment. Voici ce qui arrive prochainement :")
                LegalBullet("Intégration de paiements pour abonnements premium")
                LegalBullet("Badge premium et vérification d'identité")
                LegalBullet("Recrutement sponsorisé")
                LegalBullet("Outils professionnels avancés")
                LegalBullet("Application iOS")
                LegalBullet("Intelligence artificielle assistée")
            }
        }
    }
}

@Composable
private fun LegalSection(title: String, content: @Composable () -> Unit) {
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = NovaryCard,
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                color = NovaryTextPrimary
            )
            Spacer(modifier = Modifier.height(8.dp))
            content()
        }
    }
}

@Composable
private fun LegalText(text: String) {
    Text(
        text = text,
        style = MaterialTheme.typography.bodyMedium,
        color = NovaryTextSecondary,
        modifier = Modifier.padding(vertical = 4.dp)
    )
}

@Composable
private fun LegalBullet(text: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 2.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = "•",
            color = NovaryPrimary,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = text,
            style = MaterialTheme.typography.bodyMedium,
            color = NovaryTextSecondary,
            modifier = Modifier.weight(1f)
        )
    }
}
