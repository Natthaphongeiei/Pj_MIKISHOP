package fragments

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.natthaphong.mikishopapplication.R

class ContactFragment : Fragment() {

    // ประกาศตัวแปรสำหรับ custom toolbar
    private lateinit var titleText: TextView
    private lateinit var backButton: ImageButton

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        val view = inflater.inflate(R.layout.fragment_contact, container, false)

        // ตั้งค่า custom toolbar (ต้องมี TextView และ ImageButton ใน layout)
        setupCustomToolbar(view)

        setupViews(view)
        return view
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // ตั้งค่า Toolbar ผ่าน Activity (แบบเก่า - ยังใช้งานได้)
        setupActivityToolbar("ติดต่อ")
    }

    private fun setupCustomToolbar() {
        // ฟังก์ชันนี้ใช้ TextView และ ImageButton ที่อยู่ใน Fragment layout
        titleText.text = "ติดต่อ"
        backButton.setOnClickListener {
            requireActivity().supportFragmentManager.popBackStack()
        }
    }

    private fun setupCustomToolbar(view: View) {
        try {
            // พยายามหา View จาก layout ของ Fragment
            // ตรวจสอบว่าใน fragment_contact.xml มี View เหล่านี้หรือไม่
            titleText = view.findViewById(R.id.tvtext)  // เปลี่ยนเป็น ID จริงใน layout ของคุณ
            backButton = view.findViewById(R.id.backbutton) // เปลี่ยนเป็น ID จริงใน layout ของคุณ

            // ตั้งค่าค่าเริ่มต้น
            titleText.text = "ติดต่อ"
            backButton.setOnClickListener {
                requireActivity().supportFragmentManager.popBackStack()
            }
        } catch (e: Exception) {
            // ถ้าไม่เจอ View ใน layout (อาจไม่มี TextView และ ImageButton ใน layout นี้)
            // ไม่ต้องทำอะไร หรือ log ข้อความเตือน
            // Log.d("ContactFragment", "Custom toolbar views not found: ${e.message}")
        }
    }

    private fun setupActivityToolbar(title: String) {
        // ตั้งค่า Toolbar ผ่าน Activity (สำหรับ ActionBar)
        (activity as? AppCompatActivity)?.apply {
            supportActionBar?.title = title
            supportActionBar?.setDisplayHomeAsUpEnabled(true)
            supportActionBar?.setDisplayShowHomeEnabled(true)

            // ตั้งค่า navigation icon
            supportActionBar?.setHomeAsUpIndicator(R.drawable.backbutton)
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
            // พยายามเปิดในแอป Facebook
            val intent = Intent(Intent.ACTION_VIEW,
                Uri.parse("fb://facewebmodal/f?href=https://www.facebook.com/share/1CbqjCH5YG/"))
            startActivity(intent)
        } catch (e: Exception) {
            // ถ้าไม่มีแอป Facebook ให้เปิดในเบราว์เซอร์
            val intent = Intent(Intent.ACTION_VIEW,
                Uri.parse("https://www.facebook.com/share/1CbqjCH5YG/"))
            startActivity(intent)
        }
    }
}