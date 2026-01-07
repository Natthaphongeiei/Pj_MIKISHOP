package fragments

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.natthaphong.mikishopapplication.R

class AddressFragment : Fragment() {

    private lateinit var bottomNavigationView: BottomNavigationView

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_address, container, false)

        setupViews(view)
        setupBottomNavigation(view)

        return view
    }

    override fun onResume() {
        super.onResume()
        bottomNavigationView.selectedItemId = R.id.addressFragment
    }

    private fun setupBottomNavigation(view: View) {
        bottomNavigationView = view.findViewById(R.id.Main_bottom_navugation_view)

        bottomNavigationView.setOnNavigationItemSelectedListener { menuItem ->
            when (menuItem.itemId) {
                R.id.homeFragment -> {
                    navigateToFragment(HomeFragment())
                    true
                }
                R.id.productFragment -> {
                    navigateToFragment(ProductFragment())
                    true
                }
                R.id.addressFragment -> {
                    true
                }
                R.id.contactFragment -> {
                    navigateToFragment(ContactFragment())
                    true
                }
                else -> false
            }
        }
    }

    private fun setupViews(view: View) {
        val btnMap = view.findViewById<Button>(R.id.GoogleMap)

        btnMap.setOnClickListener {
            val mapUrl = "https://maps.app.goo.gl/itTkK89HPafMAcu69"

            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(mapUrl))
            intent.setPackage("com.google.android.apps.maps")

            try {
                startActivity(intent)
            } catch (e: Exception) {
                val browserIntent = Intent(Intent.ACTION_VIEW, Uri.parse(mapUrl))
                startActivity(browserIntent)
            }
        }
    }

    private fun navigateToFragment(fragment: Fragment) {
        requireActivity().supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .addToBackStack(null)
            .commit()
    }
}