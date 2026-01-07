package com.natthaphong.mikishopapplication

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ProductActivity : BaseActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var searchEditText: EditText
    private lateinit var emptyTextView: TextView
    private lateinit var adapter: Adapter
    private val productList = ArrayList<ProductModel>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_product)
        setupToolbar("สินค้า")

        recyclerView = findViewById(R.id.recyclerview)
        searchEditText = findViewById(R.id.search)
        emptyTextView = findViewById(R.id.emptyTextView) // ต้องมี TextView ใน layout

        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.setHasFixedSize(true)
        recyclerView.itemAnimator = null
        recyclerView.setItemViewCacheSize(10)

        prepareProductList()

        adapter = Adapter(productList)
        recyclerView.adapter = adapter

        searchEditText.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                adapter.filter.filter(s) {
                    // แสดงข้อความเมื่อไม่มีผลลัพธ์
                    emptyTextView.visibility =
                        if (adapter.itemCount == 0) View.VISIBLE else View.GONE
                }
            }
            override fun afterTextChanged(s: Editable?) {}
        })
    }

    private fun prepareProductList() {
        productList.apply {
            add(ProductModel("ไส้กรอกอีสานทอดหมูยอทอด","30 บาท",R.drawable.s1, "ไส้กรอกอีสานทอดหมูยอทอดทำสดใหม่ทุกวัน"))
            add(ProductModel("หมูฝอยนุ่ม","30 บาท",R.drawable.s2, "หมูฝอยนุ่มเคี้ยวเพลินรสชาติอร่อยกำลังดีกลมกล่อม"))
            add(ProductModel("น้ำพริกกากหมูต้มยำ","30 บาท",R.drawable.s3, "น้ำพริกกากหมูต้มยำหอมเครื่องสมุนไพรกรอบมันจัดจ้านถึงใจ"))
            add(ProductModel("ปลาข้างเหลืองโรยงาทอด","30 บาท",R.drawable.s4, "ปลาข้างเหลืองโรยงาทอดกรอบนอกนุ่มในหอมงา"))
            add(ProductModel("ปลาซิวทอดกรอบ","30 บาท",R.drawable.s5, "ปลาซิวทอดกรอบกรอบเคี้ยวเพลินอร่อยกินเล่นได้ทุกเวลา"))
            add(ProductModel("ปลาหมึกทอด","30 บาท",R.drawable.s6, "ปลาหมึกทอดกรอบนอกนุ่มในรสชาติเค็มหวานพอดี"))
            add(ProductModel("ยำหมูมะนาว","30 บาท",R.drawable.s7, "ยำหมูมะนาวรสจัดจ้านเปรี้ยวแซ่บเนื้อหมูนุ่มเคี้ยวเพลิน"))
            add(ProductModel("ปลาช่อนทะเล","30 บาท",R.drawable.s8, "ปลาช่อนทะเลสดใหม่ทอดกรอบนอกนุ่มใน"))
            add(ProductModel("ผัดกวางตุ้งหมูสับ","30 บาท",R.drawable.s9, "ผัดกวางตุ้งหมูสับกรอบอร่อยผักสดหวานเนื้อหมูนุ่ม"))
            add(ProductModel("ซุปมะเขือ","30 บาท",R.drawable.s10, "ซุปมะเขือรสกลมกล่อมหอมสมุนไพรเต็มรสชาติอร่อยสบายท้อง"))
            add(ProductModel("หมูยอ","30 บาท",R.drawable.s11, "หมูยอรสเด็ด เนื้อเน้นๆ เต็มคำ อร่อยถูกใจ"))
            add(ProductModel("เนื้อย่าง","30 บาท",R.drawable.s12, "เนื้อย่างหอมๆ รสเข้มข้น อร่อยจนหยุดไม่อยู่"))
            add(ProductModel("หมูย่าง","30 บาท",R.drawable.s13, "หมูย่างชิ้นโต เนื้อนุ่มชุ่มซอส อร่อยฟินไม่เลี่ยน"))
        }
    }
}
