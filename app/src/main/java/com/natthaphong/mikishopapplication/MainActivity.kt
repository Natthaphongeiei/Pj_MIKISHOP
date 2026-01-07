package com.natthaphong.mikishopapplication

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import fragments.HomeFragment

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // แสดง HomeFragment เป็นหน้าแรก
        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, HomeFragment()) // เปลี่ยนเป็น ID container ของคุณ
                .commit()
        }
    }
}