package fragments

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.natthaphong.mikishopapplication.R

class HomeFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_home, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val bottomNavigationView = view.findViewById<BottomNavigationView>(R.id.Main_bottom_navugation_view)

        // เพิ่มปุ่ม viewproduct สำหรับไปยังหน้า ProductFragment
        val viewProductButton = view.findViewById<Button>(R.id.viewproduct)
        viewProductButton.setOnClickListener {
            // เปลี่ยนไปยัง ProductFragment
            navigateToFragment(ProductFragment())

            // อัปเดต Bottom Navigation ให้ไฮไลต์เมนู Product
            bottomNavigationView.selectedItemId = R.id.productFragment
        }

        bottomNavigationView.setOnNavigationItemSelectedListener { menuItem ->
            when (menuItem.itemId) {
                R.id.homeFragment -> {
                    // อยู่ที่ HomeFragment แล้ว
                    true
                }
                R.id.productFragment -> {
                    // เปลี่ยนไปยัง ProductFragment
                    navigateToFragment(ProductFragment())
                    true
                }
                R.id.addressFragment -> {
                    // เปลี่ยนไปยัง AddressFragment
                    navigateToFragment(AddressFragment())
                    true
                }
                R.id.contactFragment -> {
                    // เปลี่ยนไปยัง ContactFragment
                    navigateToFragment(ContactFragment())
                    true
                }
                else -> false
            }
        }
    }

    override fun onResume() {
        super.onResume()
        // เมื่อ Fragment นี้กลับมาแสดง ให้รีเซต Bottom Navigation
        resetBottomNavigation()
    }

    private fun navigateToFragment(fragment: Fragment) {
        requireActivity().supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .addToBackStack(null)
            .commit()
    }

    private fun resetBottomNavigation() {
        val bottomNavigationView = requireActivity().findViewById<BottomNavigationView>(R.id.Main_bottom_navugation_view)
        bottomNavigationView?.post {
            // รีเซตการเลือกให้กลับไปที่เมนู Home
            bottomNavigationView.selectedItemId = R.id.homeFragment
        }
    }
}