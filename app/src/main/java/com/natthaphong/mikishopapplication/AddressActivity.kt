package com.natthaphong.mikishopapplication

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.ImageButton
import android.widget.Toolbar
import android.widget.TextView
import android.content.pm.PackageManager
import android.net.Uri
import android.widget.Button
import android.widget.ImageView
import com.google.android.material.button.MaterialButton
import com.google.android.material.floatingactionbutton.FloatingActionButton
import java.net.URL
import androidx.core.net.toUri

class AddressActivity : BaseActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_address)
        setupToolbar("ที่อยู่ร้าน")

        val bthMap = findViewById<Button>(R.id.GoogleMap)

        bthMap.setOnClickListener {
            val mapUrl =  "https://maps.app.goo.gl/itTkK89HPafMAcu69"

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
}


