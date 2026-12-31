package ma.ofppt.ista.alamal

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringArrayResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ma.ofppt.ista.alamal.tp.s38.ui.theme.AlAmalTheme


class PlaygroundActivity : AppCompatActivity() {


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AlAmalTheme {
                EcranEtape("Etape 08") {
                    ApplicationSnack()
                }
            }
        }


    }
}

@Composable
fun ApplicationSnack() {
    var onglets by remember { mutableStateOf(0) }
    Scaffold(
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    selected = onglets == 0,
                    onClick = { onglets = 0 },
                    label = { Text("Commader") },
                    icon = {
                        Icon(
                            painterResource(R.drawable.s33_ic_reserver),
                            contentDescription = null
                        )
                    }
                )
                    NavigationBarItem(
                        selected = onglets == 1,
                        onClick = { onglets = 1 },
                        label = { Text("Commades") },
                        icon = {
                            Icon(
                                painterResource(R.drawable.s33_ic_etoile),
                                contentDescription = null,
                                modifier = Modifier.size(24.dp),
                            )
                        }
                    )

            }
        }
    ) { innerPadding ->
        Column(Modifier.padding(innerPadding)) {
            if (onglets == 0 )
                EcranCommander()
             else
                EcranCommandes()
        }

    }
}


@Composable
fun EcranCommander() {
    Column(Modifier.verticalScroll(rememberScrollState())) {
        Box(){
            Image(
                painter = painterResource(R.drawable.s33_salle_postes),
                contentScale = ContentScale.Crop,
                contentDescription = null,
                modifier = Modifier.fillMaxWidth().height(120.dp)
            )

            Text(text = "Snack Al Amal",
                color = Color.White,
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.align(Alignment.BottomStart).background(Color.Green).padding(10.dp))
        }
    }
}

@Composable
fun EcranCommandes() {
    Text(text = " Les commandes")
}


@Composable
fun DureeSession() {
    var heures by remember { mutableStateOf(1) }

    Column {
        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalAlignment = Alignment.CenterVertically

        ) {

            OutlinedButton(onClick = { heures -= 1 }, enabled = heures > 1) { Text(text = "-") }
            Text(text = "$heures H", fontSize = 28.sp)
            Button(onClick = { heures += 1 }, enabled = heures < 4) { Text(text = "+") }
        }
        Text(text = "Totale : ${heures * 5}", fontSize = 18.sp)
        if (heures < 3)
            Text(text = "Un thé est offert à partir de 3H !", fontSize = 18.sp, color = Color.Red)
        else
            Text(text = "Un thé est offert !", fontSize = 18.sp, color = Color.Green)

    }

}

@Composable
fun etape01() {

    var nbr by remember { mutableStateOf(0) }

    Column(Modifier.fillMaxSize()) {

        Text(text = "Le nombre des clients est : $nbr")
        Button(onClick = { nbr += 1 }) {
            Text(text = "Un client est arrivee !")
        }
    }
}

@Composable
fun EcranEtape(titre: String, contenue: @Composable () -> Unit) {
    Column(
        Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        Text(
            text = titre,
            color = Color.White,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.primary)
                .statusBarsPadding()
                .padding(16.dp)
        )
        Box(
            Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            contenue()
        }

    }
}


@Composable
fun Bienvenue(nom: String) {
    Text(text = "Biemvenue: " + nom)
}


@Preview
@Composable
fun BienvenuePreview() {
    Bienvenue("Ahemd")
}


@Composable
fun LigneDePoste(nom: String, poste: Int) {
    Text(text = "Client: $nom, utilise le poste $poste")
}

@Composable
fun Etape04() {
    Column(Modifier.fillMaxSize()) {

        LigneDePoste("Ahmed", 1)
        LigneDePoste("Mhahmed", 2)
        LigneDePoste("Hayat", 3)
        LigneDePoste("Amin", 4)
        LigneDePoste("Amina", 5)

    }
}

@Composable
fun Etape05() {
    var client = listOf("Ahmed", "Mohammed", "Amina", "Hayat")
    Column(Modifier.fillMaxWidth()) {
        Text(text = "Le nombre des clients du jours: ${client.size}")
        for (i in 0 until client.size) {
            Text(text = "Le client ${client[i]} occupe le poste ${i + 1}")
        }
    }
}


@Composable
fun etatDuPoste(numero: Int, libre: Boolean) {
    if (libre) {
        Text(text = "Poste numero $numero : libre", color = Color.Green)
    } else
        Text(text = "Poste numero $numero : occupee", color = Color.Red)
}

@Composable
fun Etape06() {
    val etatPoste = listOf(true, false, false, true, true, false)
    Column {
        for (i in 0 until etatPoste.size)
            etatDuPoste(i + 1, etatPoste[i])
    }
}

// les images

@Composable
fun Etape07() {
    Column() {
        Image(
            painter = painterResource(
                R.drawable.s32_salle_postes
            ),
            contentDescription = "La salle des postes"
        )
        Text(text = "Cybercafe ala Amal: 12 Postes")
    }
}

@Composable
fun Etape08() {
    val horaires = stringArrayResource(R.array.s32_horaires)
    Column {
        Text(
            text = stringResource(R.string.s32_slogan),
            color = Color.Red,
            fontWeight = FontWeight.Bold
        )
        for (h in horaires) {
            Text(text = h)
        }
    }
}