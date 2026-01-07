package fragments

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.natthaphong.mikishopapplication.R

class ContactFragment : Fragment() {

    private lateinit var bottomNavigationView: BottomNavigationView

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_contact, container, false)

        setupViews(view)
        setupBottomNavigation(view)

        return view
    }

    override fun onResume() {
        super.onResume()
        bottomNavigationView.selectedItemId = R.id.contactFragment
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
                    navigateToFragment(AddressFragment())
                    true
                }
                R.id.contactFragment -> {
                    true
                }
                else -> false
            }
        }
    }

    private fun setupViews(view: View) {
        val btnFacebook = view.findViewById<ImageButton>(R.id.f)
        val callBtn = view.findViewById<ImageButton>(R.id.c)

        btnFacebook.setOnClickListener {
            openFacebook()
        }

        callBtn.setOnClickListener {
            val phoneNumber = "0950925812"
            val intent = Intent(Intent.ACTION_DIAL)
            intent.data = Uri.parse("tel:$phoneNumber")
            startActivity(intent)
        }
    }

    private fun openFacebook() {
        try {
            val intent = Intent(Intent.ACTION_VIEW,
                Uri.parse("fb://facewebmodal/f?href=https://www.facebook.com/share/1CbqjCH5YG/"))
            startActivity(intent)
        } catch (e: Exception) {
            val intent = Intent(Intent.ACTION_VIEW,
                Uri.parse("https://www.facebook.com/share/1CbqjCH5YG/"))
            startActivity(intent)
        }
    }

    private fun navigateToFragment(fragment: Fragment) {
        requireActivity().supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .addToBackStack(null)
            .commit()
    }
}