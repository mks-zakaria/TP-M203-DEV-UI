package ma.ofppt.ista.alamal

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ma.ofppt.ista.alamal.R
import ma.ofppt.ista.alamal.tp.s38.ui.theme.AlAmalTheme


class PlaygroundActivity : AppCompatActivity() {


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AlAmalTheme {
                EcranEtape("Etape 04"){
                    ApplicationSnack()
                }
            }
        }


    }
}

@Composable
fun etape01() {

    var nbr by remember { mutableStateOf(0) }

    Column(Modifier.fillMaxSize()) {

    Text(text = "Le nombre des clients est : $nbr" )
        Button(onClick = {nbr+= 1}){
            Text(text = "Un client est arrivee !")
        }
    }
    }

@Composable
fun EcranEtape(titre: String, contenue: @Composable () -> Unit) {
    Column(Modifier
        .fillMaxSize()
        .background(MaterialTheme.colorScheme.background)) {
        Text(
            text = titre,
            color = Color.White,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.primary)
                .padding(16.dp)
        )
        Box(Modifier
            .fillMaxSize()
            .padding(16.dp)) {
            contenue()
        }

    }
}


@Composable
fun Bienvenue(nom: String){
    Text(text = "Biemvenue: " + nom)
}


@Preview
@Composable
fun BienvenuePreview(){
    Bienvenue("Ahemd")
}


@Composable
fun LigneDePoste(nom: String, poste: Int){
    Text(text = "Client: $nom, utilise le poste $poste")
}

@Composable
fun Etape04(){
    Column(Modifier.fillMaxSize()) {

    LigneDePoste("Ahmed", 1)
    LigneDePoste("Mhahmed", 2)
    LigneDePoste("Hayat", 3)
    LigneDePoste("Amin", 4)
    LigneDePoste("Amina", 5)

    }
}

@Composable
fun Etape05(){
    var client = listOf("Ahmed", "Mohammed", "Amina", "Hayat")
    Column(Modifier.fillMaxWidth()) {
        Text(text = "Le nombre des clients du jours: ${client.size}")
        for (i in 0 until  client.size){
            Text(text = "Le client ${client[i]} occupe le poste ${i+1}")
        }
    }
}

// Q1 — deux onglets
@Composable
fun ApplicationSnack() {
    var onglet by remember { mutableStateOf(0) }
    Scaffold(
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    selected = onglet == 0,
                    onClick = { onglet = 0 },
                    icon = { Icon(painterResource(R.drawable.s33_ic_reserver), null) },
                    label = { Text("Commander") }
                )
                NavigationBarItem(
                    selected = onglet == 1,
                    onClick = { onglet = 1 },
                    icon = {
                        Icon(painterResource(R.drawable.s33_ic_etoile), null, Modifier.size(24.dp))
                    },
                    label = { Text("Commandes") }
                )
            }
        }
    ) { m->
        Column(Modifier.padding(m).padding(16.dp)) {
            if (onglet == 0) {
                EcranCommander()
            } else {
                EcranCommandes()
            }
        }
    }
}

// Q1 — premier onglet
@Composable
fun EcranCommander() {
    Column(Modifier.verticalScroll(rememberScrollState())) {
        // Q2 — le titre posé sur la photo
        Box {
            Image(
                painter = painterResource(R.drawable.s33_salle_postes),
                contentDescription = "La salle Al Amal",
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxWidth().height(120.dp)
            )
            Text(
                text = "Snack Al Amal",
                color = Color.White,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .background(Color(0xFF1B7F3B))
                    .padding(8.dp)
            )
        }

    }



}

// Q1 — deuxième onglet
@Composable
fun EcranCommandes() {
    Text(text = "Les commandes", fontSize = 24.sp)
}