package com.natthaphong.mikishopapplication
import android.widget.ImageButton
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
open class BaseActivity : AppCompatActivity() {
    protected fun setupToolbar(title: String) {
        val toolbar: Toolbar = findViewById(R.id.toolbar)
        val tvTitle: TextView = findViewById(R.id.tvtext)
        val back: ImageButton = findViewById(R.id.backbutton)

        tvTitle.text = title

        back.setOnClickListener {
            finish()
        }

       setSupportActionBar(toolbar)
        supportActionBar?.setDisplayShowTitleEnabled(false)
    }


}