package com.example.a30_day_app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Simple30DaysAppTheme {
                Simple30DaysApp()
            }
        }
    }
}

@Composable
fun Simple30DaysApp() {
    var currentDay by remember { mutableStateOf(1) }
    var completedDays by remember { mutableStateOf(setOf<Int>()) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // En-tête
        Text(
            text = " 30 Jours Compose",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        // Progression
        val progress = if (completedDays.isNotEmpty()) completedDays.size / 30f else 0f
        LinearProgressIndicator(
            progress = { progress },
            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp)
                .padding(bottom = 16.dp)
        )

        Text(
            text = "Progression: ${completedDays.size}/30 jours (${(progress * 100).toInt()}%)",
            style = MaterialTheme.typography.bodyMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Jour actuel
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp),
            elevation = CardDefaults.cardElevation(4.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "Jour $currentDay",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = getDayContent(currentDay),
                    modifier = Modifier.padding(vertical = 8.dp)
                )

                if (currentDay !in completedDays) {
                    Button(
                        onClick = {
                            completedDays = completedDays + currentDay
                            if (currentDay < 30) currentDay++
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Marquer comme terminé ✓")
                    }
                } else {
                    Text(
                        " Terminé!",
                        color = Color.Green,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        // Navigation
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Button(
                onClick = { if (currentDay > 1) currentDay-- },
                enabled = currentDay > 1
            ) {
                Text("← Précédent")
            }

            Button(
                onClick = { if (currentDay < 30) currentDay++ },
                enabled = currentDay < 30
            ) {
                Text("Suivant →")
            }
        }

        // Liste des jours
        LazyColumn {
            items(30) { day ->
                val dayNumber = day + 1
                val isCompleted = dayNumber in completedDays

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(4.dp)
                        .clickable { currentDay = dayNumber },
                    elevation = CardDefaults.cardElevation(2.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = if (dayNumber == currentDay) Color.LightGray
                        else if (isCompleted) Color(0xFFE8F5E8)
                        else MaterialTheme.colorScheme.surface
                    )
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Jour $dayNumber",
                            modifier = Modifier.weight(1f)
                        )
                        if (isCompleted) {
                            Text(
                                text = "✅",
                                color = Color.Green
                            )
                        }
                    }
                }
            }
        }
    }
}

// Contenu des jours
fun getDayContent(day: Int): String {
    return when (day) {
        1 -> "Créer votre premier composant avec @Composable"
        2 -> "Apprendre les layouts : Column, Row, Box"
        3 -> "Découvrir les Modifiers pour styliser"
        4 -> "Gérer l'état avec mutableStateOf"
        5 -> "Créer des listes avec LazyColumn"
        6 -> "Navigation entre écrans"
        7 -> "Thème Material Design"
        8 -> "Créer des boutons personnalisés"
        9 -> "Animations simples"
        10 -> "Chargement d'images"
        11 -> "Gestion des formulaires"
        12 -> "État de chargement et erreurs"
        13 -> "Pull to refresh"
        14 -> "Sauvegarder des données localement"
        15 -> "Appels réseau simples"
        16 -> "Architecture MVVM"
        17 -> "Tests unitaires"
        18 -> "Tests d'interface"
        19 -> "Accessibilité"
        20 -> "Performance et recomposition"
        21 -> "Custom Layouts"
        22 -> "Canvas et dessin"
        23 -> "Gestes et interactions"
        24 -> "Theme switching (jour/nuit)"
        25 -> "Notifications locales"
        26 -> "Permissions"
        27 -> "CameraX intégration"
        28 -> "Base de données Room"
        29 -> "Dépendances Injection"
        30 -> "Projet final : Todo App complète"
        else -> "Jour $day - Contenu à définir"
    }
}

@Composable
fun Simple30DaysAppTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = lightColorScheme(
            primary = Color(0xFF2196F3),
            secondary = Color(0xFF03A9F4),
            background = Color(0xFFF5F5F5)
        ),
        content = content
    )
}