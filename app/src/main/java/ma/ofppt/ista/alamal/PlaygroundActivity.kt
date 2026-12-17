package ma.ofppt.ista.alamal

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.os.PersistableBundle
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


        val edtText = findViewById<EditText>(R.id.saisieClient)
        val btn = findViewById<Button>(R.id.btnDetail)

        btn.setOnClickListener {
            val client = edtText.text.toString()
            val poste = 7
            val intention = Intent(this, DetailPosteActivity::class.java)
            intention.putExtra("client", client)
            intention.putExtra("poste", poste)
            startActivity(intention)

        }
    }
}

class DetailPosteActivity: AppCompatActivity(){
    override fun onCreate(savedInstanceState: Bundle?, ) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.s09_activity_detail)

        val client = intent.getStringExtra("client")
        val poste = intent.getIntExtra("poste", 0)

        val txtDetail = findViewById<TextView>(R.id.txtDetail)
        txtDetail.text = "Poste $poste est occupé par : $client !"
        val btnRetour = findViewById<Button>(R.id.btnRetour)
        btnRetour.setOnClickListener {
            finish()
        }
    }
}