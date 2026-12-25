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
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.viewpager2.adapter.FragmentStateAdapter
import androidx.viewpager2.widget.ViewPager2
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.button.MaterialButton
import com.google.android.material.progressindicator.LinearProgressIndicator
import com.google.android.material.tabs.TabLayout
import com.google.android.material.tabs.TabLayoutMediator
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.w3c.dom.Text

// MODE COURS (Playground) : écran VIDE pour tester en direct les exemples montrés en cours.
// Écrivez le layout dans res/layout/activity_playground.xml et le code Kotlin ci-dessous, dans onCreate.
class PlaygroundActivity : AppCompatActivity() {


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_playground)
        val onglets = findViewById<TabLayout>(R.id.onglets)
        val pages = findViewById<ViewPager2>(R.id.pages)
        pages.adapter = PagesAdapter(this)

        TabLayoutMediator(onglets, pages){ tab, position ->
            if (position == 0)
                tab.text = "Accueil"
            else if (position == 1)
                tab.text = "Historique"
            else if(position == 2)
            tab.text = "parametres"
        }.attach()
    }
}

class AcceilFragment: Fragment(R.layout.s08_fragment_accueil)
class HistoriqueFragment: Fragment(R.layout.s08_fragment_historique)
class ParametresFragment: Fragment(R.layout.s08_fragment_parametres)

class PagesAdapter(activite: FragmentActivity): FragmentStateAdapter(activite) {
    override fun createFragment(position: Int): Fragment {
        if (position == 0)
            return AcceilFragment()
        else if (position == 1)
            return HistoriqueFragment()
        return ParametresFragment()
    }
    override fun getItemCount(): Int {
        return 3
    }
}
