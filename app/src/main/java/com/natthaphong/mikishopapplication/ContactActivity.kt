package com.natthaphong.mikishopapplication

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.appcompat.widget.Toolbar
import android.widget.ImageButton
import android.widget.Toast

class ContactActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_contact)

        enableEdgeToEdge()

        // ตั้งค่า Toolbar
        setupToolbar("ติดต่อ")

        val bthFacebook = findViewById<ImageButton>(R.id.f)
        val callbtn = findViewById<ImageButton>(R.id.c)

        bthFacebook.setOnClickListener {
            openf()  // กลับไปใช้ชื่อเดิม
        }

        callbtn.setOnClickListener {
            val p = "0950925812"  // กลับไปใช้ logic เดิม
            val intent2 = Intent(Intent.ACTION_DIAL)
            intent2.data = Uri.parse("tel:$p")
            startActivity(intent2)
        }
    }

    private fun setupToolbar(title: String) {
        try {
            val toolbar = findViewById<Toolbar>(R.id.toolbar)
            setSupportActionBar(toolbar)
            supportActionBar?.title = title
            supportActionBar?.setDisplayHomeAsUpEnabled(true)
        } catch (e: Exception) {
            supportActionBar?.title = title
            supportActionBar?.setDisplayHomeAsUpEnabled(true)
        }
    }

    private fun openf() {  // กลับไปใช้ชื่อเดิม
        try {
            val intent1 = Intent(Intent.ACTION_VIEW,
                Uri.parse("fb://facewebmodal/f?href=https://www.facebook.com/share/1CbqjCH5YG/"))
            startActivity(intent1)
        } catch (e: Exception) {
            val intent1 = Intent(Intent.ACTION_VIEW,
                Uri.parse("https://www.facebook.com/share/1CbqjCH5YG/"))
            startActivity(intent1)
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressed()
        return true
    }
}