package ma.ofppt.ista.alamal

import android.content.Intent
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
        liste.adapter = PosteAdapter(postes)
    }
}

class PosteRichadapter(val poste: List<Poste>): RecyclerView.Adapter<PosteRichadapter.PosteViewHolder>(){
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): PosteViewHolder {
        val ligne = LayoutInflater.from(parent.context).inflate(R.layout.s11_item_poste_riche, parent, false)
       val holder = PosteViewHolder(ligne)
        ligne.setOnClickListener {

            val poste = poste[holder.bindingAdapterPosition]
            Toast.makeText(parent.context, "Poste : ${poste.nom} ", Toast.LENGTH_SHORT).show()
        }
        return  holder
    }

    override fun onBindViewHolder(
        holder: PosteViewHolder,
        position: Int
    ) {
        TODO("Not yet implemented")
    }

    override fun getItemCount(): Int {
        return poste.size
    }

    class PosteViewHolder (val ligne : View) : RecyclerView.ViewHolder(ligne){
        val texte: TextView = ligne.findViewById(R.id.texte)
    }
}

class PosteAdapter(val postes: List<String>) : RecyclerView.Adapter<PosteAdapter.PosteViewHolder>(){

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): PosteViewHolder {
        val ligne = LayoutInflater.from(parent.context).inflate(R.layout.s11_item_poste, parent, false)
       return PosteViewHolder(ligne)
    }

    override fun onBindViewHolder(
        holder: PosteViewHolder,
        position: Int
    ) {
        holder.nom.text = postes[position]
    }

    override fun getItemCount(): Int {
        return postes.size
    }

    class PosteViewHolder(val ligne: View): RecyclerView.ViewHolder(ligne){
        val nom: TextView = ligne.findViewById(R.id.nom)
    }
}


class Poste(val nom: String, val type: String, val prix: Int, val libre: Boolean)

fun genererPoste(): List<Poste>{
    val lstType = listOf("Gamer", "Bureautique", "Impression", "Visio")
    val lstPrix = listOf(15, 10, 3, 8)
    val poste = mutableListOf<Poste>()

    for (i in 1 .. 30){
        val t = (i - 1) % 4
        poste.add(Poste("Poste $i", lstType[t], lstPrix[t], i % 3 == 0))
    }
    return poste
}

