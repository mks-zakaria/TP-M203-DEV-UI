package ma.ofppt.ista.alamal

import android.content.Intent
import android.os.Bundle
import android.os.PersistableBundle
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.disklrucache.DiskLruCache


// MODE COURS (Playground) : écran VIDE pour tester en direct les exemples montrés en cours.
// Écrivez le layout dans res/layout/activity_playground.xml et le code Kotlin ci-dessous, dans onCreate.
class PlaygroundActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_playground)

        val postes = mutableListOf<String>()
        for (i in 1..30){
            postes.add("Poste $i")
        }
        val liste = findViewById<RecyclerView>(R.id.liste)
        liste.layoutManager = LinearLayoutManager(this)
        liste.adapter =
    }
}

class PosteAdapter(val postes: List<String>) :
    RecyclerView.Adapter<PosteAdapter.PosteViewHolder>(){
    class PosteViewHolder(ligne: View): RecyclerView.ViewHolder(ligne){
        val nom: TextView = ligne.findViewById(R.id.nom)

    }
//    1/ creer une ligne
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): PosteAdapter.PosteViewHolder {
        // inflate
    }

//    2 : ecrire le texte convenable dans chaque position
    override fun onBindViewHolder(holder: PosteAdapter.PosteViewHolder, position: Int) {
        TODO("Not yet implemented")
    }

    // le nombre totale des elements
    override fun getItemCount(): Int {
        TODO("Not yet implemented")
    }

}
