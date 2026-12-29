package ma.ofppt.ista.alamal
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
class PlaygroundActivity : AppCompatActivity() {


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_playground)

        val btn = findViewById<Button>(R.id.btn)
        btn.setOnClickListener {
            startActivity(Intent(this, SalleActivity::class.java))
            overridePendingTransition(R.anim.s20_entrer_gauche,R.anim.s20_entrer_gauche)
        }

    }
}

class SalleActivity: AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.s20_activity_salle)
        val btnRetour = findViewById<Button>(R.id.btnRetour)
        btnRetour.setOnClickListener {
            finish()
            overridePendingTransition(R.anim.s20_entrer_gauche,R.anim.s20_entrer_gauche)
        }
    }
}