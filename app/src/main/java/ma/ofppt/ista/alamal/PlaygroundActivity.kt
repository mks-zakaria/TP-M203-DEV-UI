package ma.ofppt.ista.alamal

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.os.PersistableBundle
import android.text.InputType
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.button.MaterialButton
import com.google.android.material.progressindicator.LinearProgressIndicator
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.w3c.dom.Text

// MODE COURS (Playground) : écran VIDE pour tester en direct les exemples montrés en cours.
// Écrivez le layout dans res/layout/activity_playground.xml et le code Kotlin ci-dessous, dans onCreate.
class PlaygroundActivity : AppCompatActivity() {


    override fun onCreate(savedInstanceState: Bundle?) {
        setTheme(R.style.s15_Theme_AlAmalS15_SansBarre)
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_playground)

        val btnCharger = findViewById<Button>(R.id.btnCharger)
        val txtPostes = findViewById<TextView>(R.id.txtPostes)
        val chargement  = findViewById<View>(R.id.chargement)

        val txtChargement = findViewById<TextView>(R.id.txtChargement)
        val btnCompteur = findViewById<Button>(R.id.btnCompteur)
        val txtCompteur = findViewById<TextView>(R.id.txtCompteur)

        var clicks = 0
        btnCompteur.setOnClickListener {
            clicks +=1
            txtCompteur.text = "Clics : $clicks"
        }


        btnCharger.setOnClickListener {
            chargement.visibility = View.VISIBLE
            txtChargement.text = "Chargement en cours !!"
            btnCharger.isEnabled = false
            lifecycleScope.launch {
                val postes = chargerPostes()
                chargement.visibility = View.GONE
                txtChargement.text = "Chargement terminee !!"
                btnCharger.isEnabled = true
                txtPostes.text = postes
            }


        }
    }
}

suspend fun chargerPostes():String{
    return withContext(Dispatchers.IO) {
        delay(5000)
        "Poste 01\nPoste 02\nPoste 03\nPoste 04\nPoste 05\nPoste 06"
    }
}

