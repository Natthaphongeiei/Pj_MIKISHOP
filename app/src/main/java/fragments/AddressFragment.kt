package fragments

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageButton
import android.widget.TextView
import com.natthaphong.mikishopapplication.R

class AddressFragment : Fragment() {

    private lateinit var titleText: TextView
    private lateinit var backButton: ImageButton

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        val view = inflater.inflate(R.layout.fragment_address, container, false)

        setupToolbar(view)
        setupViews(view)

        return view
    }

    private fun setupToolbar(view: View) {
        // กำหนดค่า TextView และ ImageButton จาก layout
        titleText = view.findViewById(R.id.tvtext) // เปลี่ยนเป็น ID จริงใน layout ของคุณ
        backButton = view.findViewById(R.id.backbutton) // เปลี่ยนเป็น ID จริงใน layout ของคุณ

        titleText.text = "ที่อยู่ร้าน"
        backButton.setOnClickListener {
            requireActivity().supportFragmentManager.popBackStack()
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
                // ถ้าแอป Google Maps ไม่ติดตั้ง ให้เปิดในบราวเซอร์
                val browserIntent = Intent(Intent.ACTION_VIEW, Uri.parse(mapUrl))
                startActivity(browserIntent)
            }
        }
    }
}