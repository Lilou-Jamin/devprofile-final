
package com.example.devprofile

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.devprofile.ui.theme.DevProfileTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Button
import androidx.compose.foundation.clickable
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.width

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            DevProfileTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    EcranProfil(
                        nom = "Lilou Jamin",
                        role = "Etudiante en master d'informatique",
                        description = "Passionnée par le développement web, je souhaite devenir développeuse fullstack",
                        competences = listOf("VueJS", "Node", "Python"),
                        projets = listOf("AstroSpark - Interface web", "DevProfile - Application Android", "Mini Blockchain - Python"),
                        disponibilite = "Disponible pour une alternance",
                    )
                }
            }
        }
    }
}

@Composable
fun EcranProfil(
    nom: String,
    role: String,
    description: String,
    competences: List<String>,
    projets: List<String>,
    disponibilite: String,
    modifier: Modifier = Modifier
) {
    FicheProfil(
        nom = nom,
        role = role,
        description = description,
        competences = competences,
        projets = projets,
        disponibilite = disponibilite,
        onContactClick = {},
        onDisponibiliteClick = {},
        modifier = modifier
            .fillMaxWidth()
            .padding(16.dp)
    )
}

@Composable
fun EnteteProfil(
    nom: String,
    role: String,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier.size(100.dp)
            ) {
                Image(
                    painter = painterResource(R.drawable.ic_avatar),
                    contentDescription = "Avatar du développeur",
                    modifier = Modifier
                        .size(100.dp)
                        .background(
                            MaterialTheme.colorScheme.primary,
                            CircleShape
                        )
                        .padding(20.dp),
                    colorFilter = ColorFilter.tint(
                        MaterialTheme.colorScheme.onPrimary
                    )
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = nom,
                style = MaterialTheme.typography.headlineMedium
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = role,
                style = MaterialTheme.typography.bodyMedium,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
fun DescriptionProfil(
    description: String,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = "À propos",
                style = MaterialTheme.typography.titleLarge
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = description,
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}

@Composable
fun CompetenceProfil(
    competence: String,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer
        )
    ) {
        Text(
            text = competence,
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.padding(16.dp)
        )
    }
}

@Composable
fun ListeCompetences(
    competences: List<String>,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxWidth()
    ) {
        Text(
            text = "Mes compétences",
            style = MaterialTheme.typography.titleLarge
        )

        Spacer(modifier = Modifier.height(8.dp))

        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(competences) { competence ->
                CompetenceProfil(competence = competence)
            }
        }
    }
}

@Composable
fun ProjetProfil(
    projet: String,
    numero: Int,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = numero.toString().padStart(2, '0'),
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.primary
            )

            Spacer(modifier = Modifier.width(16.dp))

            Text(
                text = projet,
                style = MaterialTheme.typography.titleMedium
            )
        }
    }
}

@Composable
fun ListeProjets(
    projets: List<String>,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = "Mes projets",
            style = MaterialTheme.typography.titleLarge
        )

        projets.forEachIndexed { index, projet ->
            ProjetProfil(
                projet = projet,
                numero = index + 1
            )
        }
    }
}

@Composable
fun DisponibiliteProfil(
    disponibilite: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .semantics {
                contentDescription = "Consulter la disponibilité : $disponibilite"
            }
            .clickable(
                role = Role.Button,
                onClick = onClick
            )
    ) {
        Text(
            text = disponibilite,
            modifier = Modifier.padding(16.dp)
        )
    }
}

@Composable
fun ActionProfil(texte: String, onClick: () -> Unit, modifier: Modifier = Modifier) {
    Button(
        onClick = onClick,
        modifier = modifier.fillMaxWidth()
    ) {
        Text(text = texte)
    }
}


@Composable
fun FicheProfil(
    nom: String,
    role: String,
    description: String,
    competences: List<String>,
    projets: List<String>,
    disponibilite: String,
    onContactClick: () -> Unit,
    onDisponibiliteClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        EnteteProfil(nom = nom, role = role)

        DescriptionProfil(description = description)

        ListeCompetences(competences = competences)

        ListeProjets(projets = projets)

        DisponibiliteProfil(
            disponibilite = disponibilite,
            onClick = onDisponibiliteClick,
            modifier = Modifier.padding(8.dp)
        )

        ActionProfil(
            texte = "Me contacter",
            onClick = onContactClick,
            modifier = Modifier.padding(8.dp)
        )
    }
}

@Preview(
    name = "Profil Fullstack",
    showBackground = true
)
@Composable
fun PreviewProfilAndroid() {
    DevProfileTheme {
        EcranProfil(
            nom = "Lilou Jamin",
            role = "Etudiante en master d'informatique",
            description = "Passionnée par le développement web, je crée des applications web",
            competences = listOf("VueJS", "Node", "Python", "Kotlin", "Git / GitHub", "Docker"),
            disponibilite = "Disponible pour une alternance",
            projets = listOf("AstroSpark - Interface web", "DevProfile - Application Android", "Mini Blockchain - Python"),
        )
    }
}
