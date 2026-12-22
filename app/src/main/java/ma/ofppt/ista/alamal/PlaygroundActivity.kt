package ma.ofppt.ista.alamal

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.os.PersistableBundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.disklrucache.DiskLruCache
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.bottomnavigation.BottomNavigationView


// MODE COURS (Playground) : écran VIDE pour tester en direct les exemples montrés en cours.
// Écrivez le layout dans res/layout/activity_playground.xml et le code Kotlin ci-dessous, dans onCreate.
class PlaygroundActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setTheme(R.style.s15_Theme_AlAmalS15_SansBarre)
        setContentView(R.layout.activity_playground)


        val chargement = findViewById<View>(R.id.chargement)
        val txtPostes = findViewById<TextView>(R.id.txtPostes)
        val btnCompteur = findViewById<Button>(R.id.btnCompteur)
        val btnCharger = findViewById<Button>(R.id.btnCharger)
        val txtCompteur = findViewById<TextView>(R.id.txtCompteur)

        var click = 0
        btnCompteur.setOnClickListener {
            click += 1
            txtCompteur.text = "Clics : $click"
        }
        btnCharger.setOnClickListener {
            chargement.visibility = View.VISIBLE
            btnCharger.isEnabled = false

            txtPostes.text = Fonction pour charger les postes
        }
    }
}

fun chargerPostes(): String {
    return "Poste01\nPoste02\nPoste03\nPoste04\nPoste05\nPoste06\nPoste07\n"
}