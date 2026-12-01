package ma.ofppt.ista.alamal

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

// MODE COURS (Playground) : écran VIDE pour tester en direct les exemples montrés en cours.
// Écrivez le layout dans res/layout/activity_playground.xml et le code Kotlin ci-dessous, dans onCreate.
class PlaygroundActivity : AppCompatActivity() {


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_playground)

        val btnClick = findViewById<Button>(R.id.btnClick)
        val edtClick = findViewById<EditText>(R.id.edtClick)
        val txtClick = findViewById<TextView>(R.id.txtClick)
        btnClick.setOnClickListener {
            val txtTemp = edtClick.text.toString()
            if (!txtTemp.trim().isEmpty()) {
                txtClick.text = "Fiche creée pour: $txtTemp"
            }
        }
        // etape 02 : Comment demmarer un EditText en mode majuscule
    }
}