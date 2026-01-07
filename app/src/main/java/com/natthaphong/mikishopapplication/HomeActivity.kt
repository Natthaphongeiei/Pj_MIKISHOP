package com.natthaphong.mikishopapplication
import android.content.Intent
import android.widget.ImageButton
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat


class HomeActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_home)

        val bthproduct = findViewById<ImageButton>(R.id.bh1)
        bthproduct.setOnClickListener {
            val bhtintent = Intent(this, ProductActivity::class.java)
            startActivity(bhtintent)
        }
        val bhtaddress = findViewById<ImageButton>(R.id.bh2)
        bhtaddress.setOnClickListener {
            val  bhtintent1 = Intent(this, AddressActivity::class.java)
            startActivity(bhtintent1)
        }
        val bhtcontact = findViewById<ImageButton>(R.id.bh3)
        bhtcontact.setOnClickListener {
            val bhtintent2 = Intent(this, ContactActivity::class.java)
            startActivity(bhtintent2)
        }
        val viewproduct = findViewById<Button>(R.id.viewproduct)
        viewproduct.setOnClickListener {
            val bhtintent3 = Intent(this, ProductActivity::class.java)
            startActivity(bhtintent3)
        }
    }
}