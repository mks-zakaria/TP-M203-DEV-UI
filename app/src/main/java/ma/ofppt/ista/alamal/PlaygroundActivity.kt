package ma.ofppt.ista.alamal

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.os.PersistableBundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.GravityCompat
import androidx.drawerlayout.widget.DrawerLayout
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.viewpager2.adapter.FragmentStateAdapter
import androidx.viewpager2.widget.ViewPager2
import com.bumptech.glide.disklrucache.DiskLruCache
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.navigation.NavigationView
import com.google.android.material.tabs.TabLayout
import com.google.android.material.tabs.TabLayoutMediator
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext


// MODE COURS (Playground) : écran VIDE pour tester en direct les exemples montrés en cours.
// Écrivez le layout dans res/layout/activity_playground.xml et le code Kotlin ci-dessous, dans onCreate.
class PlaygroundActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setTheme(R.style.s19_Theme_AlAmalS19_NoActionBar)
        setContentView(R.layout.activity_playground)
        val barre = findViewById<MaterialToolbar>(R.id.barre)
        setSupportActionBar(barre)
        val tiroir = findViewById<DrawerLayout>(R.id.tiroir)

        val button = ActionBarDrawerToggle(this, tiroir, barre, R.string.s19_ouvrir_tiroir, R.string.s19_fermer_tiroir)
        tiroir.addDrawerListener(button)
        button.syncState()

        val navView = findViewById<NavigationView>(R.id.navView)
        val txt = findViewById<TextView>(R.id.txt)
        navView.setNavigationItemSelectedListener {item ->
            txt.text = "Vous avez choisit : " + item.title
            tiroir.closeDrawer(GravityCompat.START)
            true
        }
    }}