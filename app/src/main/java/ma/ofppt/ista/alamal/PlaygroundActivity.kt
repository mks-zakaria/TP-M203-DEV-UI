package ma.ofppt.ista.alamal

import android.graphics.Color
import android.os.Bundle
import android.text.InputType
import android.view.View
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

// MODE COURS (Playground) : écran VIDE pour tester en direct les exemples montrés en cours.
// Écrivez le layout dans res/layout/activity_playground.xml et le code Kotlin ci-dessous, dans onCreate.
class PlaygroundActivity : AppCompatActivity() {


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_playground)
        val nom = findViewById<EditText>(R.id.edtNomFocus)
        val tel = findViewById<EditText>(R.id.edtTelFocus)
        val txtFocus = findViewById<TextView>(R.id.txtFocus)
        val tmp = ecouteurFocus(txtFocus)
        nom.onFocusChangeListener = tmp
        tel.onFocusChangeListener = tmp
    }
}
class ecouteurFocus(val txtFocus: TextView) : View.OnFocusChangeListener {
    override fun onFocusChange(v: View?, hasFocus: Boolean) {
        if (hasFocus) {
            v?.setBackgroundColor(Color.parseColor("#FFF3CD"))
            val champsSelectionnee = v as EditText
            txtFocus.text = "champ selectionneé: ${v.hint}"
        }
        else
            v?.setBackgroundColor(Color.TRANSPARENT)
    }
}