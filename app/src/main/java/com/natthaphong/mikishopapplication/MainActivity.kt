package com.natthaphong.mikishopapplication

import android.animation.AnimatorSet
import android.animation.ObjectAnimator
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import android.view.animation.AccelerateDecelerateInterpolator
import android.view.animation.DecelerateInterpolator
import android.view.animation.OvershootInterpolator
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.widget.ConstraintLayout
import fragments.HomeFragment

class MainActivity : AppCompatActivity() {

    private lateinit var welcomeOverlay: ConstraintLayout
    private lateinit var welcomeLogo: ImageView
    private lateinit var welcomeText: TextView
    private lateinit var shopNameText: TextView
    private lateinit var mainContent: ConstraintLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // แสดง HomeFragment เป็นหน้าแรก
        if (savedInstanceState == null) {
            // เปิดแอพครั้งแรก - แสดงแอนิเมชันยินดีต้อนรับ
            initializeViews()
            startWelcomeAnimation()

            // โหลด HomeFragment หลังจากแอนิเมชันเสร็จ
            Handler(Looper.getMainLooper()).postDelayed({
                supportFragmentManager.beginTransaction()
                    .replace(R.id.fragment_container, HomeFragment())
                    .commit()
            }, 3200) // รอให้แอนิเมชันเล่นเสร็จก่อน
        } else {
            // กลับมาจาก rotate หรือ configuration change - ข้ามแอนิเมชัน
            initializeViews()
            welcomeOverlay.visibility = View.GONE
            mainContent.visibility = View.VISIBLE
            // Fragment จะถูก restore อัตโนมัติ
        }
    }

    private fun initializeViews() {
        welcomeOverlay = findViewById(R.id.welcomeOverlay)
        welcomeLogo = findViewById(R.id.welcomeLogo)
        welcomeText = findViewById(R.id.welcomeText)
        shopNameText = findViewById(R.id.shopNameText)
        mainContent = findViewById(R.id.mainContent)

        // ซ่อน main content ก่อน (เฉพาะตอนเปิดแอพครั้งแรก)
        if (mainContent.visibility != View.VISIBLE) {
            mainContent.visibility = View.GONE
        }
    }

    private fun startWelcomeAnimation() {
        // Animation 1: Logo ซูมเข้าและค่อยๆ ปรากฏ พร้อมเอฟเฟกต์กระดอน
        val logoScaleX = ObjectAnimator.ofFloat(welcomeLogo, "scaleX", 0.5f, 1.2f, 1f)
        val logoScaleY = ObjectAnimator.ofFloat(welcomeLogo, "scaleY", 0.5f, 1.2f, 1f)
        val logoAlpha = ObjectAnimator.ofFloat(welcomeLogo, "alpha", 0f, 1f)

        logoScaleX.interpolator = OvershootInterpolator()
        logoScaleY.interpolator = OvershootInterpolator()

        val logoAnimSet = AnimatorSet()
        logoAnimSet.playTogether(logoScaleX, logoScaleY, logoAlpha)
        logoAnimSet.duration = 800
        logoAnimSet.startDelay = 300

        // Animation 2: ข้อความ "ยินดีต้อนรับสู่" เลื่อนขึ้นและค่อยๆ ปรากฏ
        val welcomeTextTranslation = ObjectAnimator.ofFloat(welcomeText, "translationY", 20f, 0f)
        val welcomeTextAlpha = ObjectAnimator.ofFloat(welcomeText, "alpha", 0f, 1f)

        welcomeTextTranslation.interpolator = DecelerateInterpolator()

        val welcomeTextAnimSet = AnimatorSet()
        welcomeTextAnimSet.playTogether(welcomeTextTranslation, welcomeTextAlpha)
        welcomeTextAnimSet.duration = 600
        welcomeTextAnimSet.startDelay = 800

        // Animation 3: ชื่อร้าน "Mikki Shop" เลื่อนขึ้นและค่อยๆ ปรากฏ
        val shopNameTranslation = ObjectAnimator.ofFloat(shopNameText, "translationY", 20f, 0f)
        val shopNameAlpha = ObjectAnimator.ofFloat(shopNameText, "alpha", 0f, 1f)

        shopNameTranslation.interpolator = DecelerateInterpolator()

        val shopNameAnimSet = AnimatorSet()
        shopNameAnimSet.playTogether(shopNameTranslation, shopNameAlpha)
        shopNameAnimSet.duration = 600
        shopNameAnimSet.startDelay = 1200

        // เริ่มแอนิเมชันทั้งหมด
        logoAnimSet.start()
        welcomeTextAnimSet.start()
        shopNameAnimSet.start()

        // เฟดเอาต์หลัง 2.5 วินาที
        Handler(Looper.getMainLooper()).postDelayed({
            fadeOutWelcomeScreen()
        }, 2500)
    }

    private fun fadeOutWelcomeScreen() {
        // เฟดเอาต์ Welcome Screen ค่อยๆ หายไป
        val overlayFadeOut = ObjectAnimator.ofFloat(welcomeOverlay, "alpha", 1f, 0f)
        overlayFadeOut.duration = 600
        overlayFadeOut.interpolator = AccelerateDecelerateInterpolator()

        // แสดง main content และค่อยๆ ปรากฏ
        mainContent.visibility = View.VISIBLE
        mainContent.alpha = 0f

        val contentFadeIn = ObjectAnimator.ofFloat(mainContent, "alpha", 0f, 1f)
        contentFadeIn.duration = 800
        contentFadeIn.interpolator = DecelerateInterpolator()

        overlayFadeOut.start()

        // เริ่ม fade in หน้าหลักหลังจาก overlay เริ่มหายไป 200ms
        Handler(Looper.getMainLooper()).postDelayed({
            contentFadeIn.start()
        }, 200)

        // ซ่อน Welcome Overlay หลังจากแอนิเมชันเสร็จสมบูรณ์
        Handler(Looper.getMainLooper()).postDelayed({
            welcomeOverlay.visibility = View.GONE
        }, 600)
    }
}