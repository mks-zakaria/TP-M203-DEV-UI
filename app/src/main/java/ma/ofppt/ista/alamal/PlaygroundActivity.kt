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

        val btnCalculer = findViewById<Button>(R.id.btnCalculer)
        val txtCalcul = findViewById<TextView>(R.id.txtCalcul)

        btnCalculer.setOnClickListener {
            txtCalcul.text = "Calcul en cours. Thread : ${Thread.currentThread().name}"
            btnCalculer.isEnabled = false
            lifecycleScope.launch {
            val res = compterPremiers(30000000)
            btnCalculer.isEnabled = true
            txtCalcul.text = "resultat : $res. Thread : ${Thread.currentThread().name}"
            }

        }

    }
}

suspend fun compterPremiers(max: Int): String {

    return withContext(Dispatchers.Default) {
        var nb = 0
        for (n in 2..max) {
            // n est premier s'il n'a aucun diviseur d entre 2 et la racine de n
            var premier = true
            var d = 2
            while (d * d <= n && premier) {
                if (n % d == 0) {
                    premier = false
                }
                d = d + 1
            }
            if (premier) {
                nb = nb + 1
            }
        }
        "Nombres premiers jusqu'à " + max + " : " + nb + "\nCalculé sur : " + Thread.currentThread().name
    }
}
