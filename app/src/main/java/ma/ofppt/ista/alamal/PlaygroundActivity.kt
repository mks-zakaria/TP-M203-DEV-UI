package ma.ofppt.ista.alamal

import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.widget.EditText

import androidx.appcompat.app.AppCompatActivity


// MODE COURS (Playground) : écran VIDE pour tester en direct les exemples montrés en cours.
// Écrivez le layout dans res/layout/activity_playground.xml et le code Kotlin ci-dessous, dans onCreate.
class PlaygroundActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_playground)

        val edtTraitementNom = findViewById<EditText>(R.id.edtNomFocus)
        val edtTraitementTel = findViewById<EditText>(R.id.edtTelFocus)
        val insA = a()
        edtTraitementNom.onFocusChangeListener = insA
        edtTraitementTel.onFocusChangeListener = insA
    }
}

class a : View.OnFocusChangeListener {
    override fun onFocusChange(v: View?, hasFocus: Boolean) {
        if (hasFocus) {
            v?.setBackgroundColor(Color.parseColor("#FFF3CD"))
        } else {
            v?.setBackgroundColor(Color.TRANSPARENT)
        }
    }

}
// comment lire le focus dun element
// changer la couleur darrier plan de lelement
// en focus en jaune :"#FFF3CD"
// et lelement iddle doit avoire un arriere
// plan transparent .
