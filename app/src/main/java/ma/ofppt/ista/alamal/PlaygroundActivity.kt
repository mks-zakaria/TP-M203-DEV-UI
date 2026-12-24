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
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.button.MaterialButton

// MODE COURS (Playground) : écran VIDE pour tester en direct les exemples montrés en cours.
// Écrivez le layout dans res/layout/activity_playground.xml et le code Kotlin ci-dessous, dans onCreate.
class PlaygroundActivity : AppCompatActivity() {


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setTheme(R.style.s15_Theme_AlAmalS15_SansBarre)
        setContentView(R.layout.activity_playground)

        val barre = findViewById<MaterialToolbar>(R.id.barre)
        val txt = findViewById<TextView>(R.id.page)
        val navBas = findViewById<BottomNavigationView>(R.id.navBas)

        barre.setOnMenuItemClickListener {
            element ->
            txt.text = "Action: " + element.title
            true
        }
        navBas.setOnItemSelectedListener {
            element ->
            txt.text = "Page: " + element.title
            true
        }

    }
}
