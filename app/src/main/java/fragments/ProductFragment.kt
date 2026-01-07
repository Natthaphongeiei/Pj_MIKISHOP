package fragments

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.ImageButton
import android.widget.TextView
import androidx.appcompat.widget.Toolbar
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.natthaphong.mikishopapplication.Adapter
import com.natthaphong.mikishopapplication.ProductModel
import com.natthaphong.mikishopapplication.R

class ProductFragment : Fragment() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var searchEditText: EditText
    private lateinit var emptyTextView: TextView
    private lateinit var toolbar: Toolbar
    private lateinit var backButton: ImageButton
    private lateinit var titleText: TextView
    private lateinit var adapter: Adapter

    // สร้าง list แยก
    private val productList = ArrayList<ProductModel>()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_product, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        initializeViews(view)
        setupToolbar()
        setupRecyclerView()
        prepareProductList()
        setupSearchFunction()
    }

    private fun initializeViews(view: View) {
        recyclerView = view.findViewById(R.id.recyclerview)
        searchEditText = view.findViewById(R.id.search)
        emptyTextView = view.findViewById(R.id.emptyTextView)
        toolbar = view.findViewById(R.id.toolbar)
        backButton = view.findViewById(R.id.backbutton)
        titleText = view.findViewById(R.id.tvtext)
    }

    private fun setupToolbar() {
        titleText.text = "สินค้า"
        backButton.setOnClickListener {
            requireActivity().supportFragmentManager.popBackStack()
        }
    }

    private fun setupRecyclerView() {
        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        recyclerView.setHasFixedSize(true)
        recyclerView.itemAnimator = null

        // ใช้วิธีนี้แทน
        adapter = Adapter(ArrayList())
        recyclerView.adapter = adapter
    }

    private fun prepareProductList() {
        productList.apply {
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

        // อัปเดต adapter ด้วยข้อมูล
        adapter.updateData(productList)
    }

    private fun setupSearchFunction() {
        searchEditText.addTextChangedListener(object : android.text.TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                adapter.filter.filter(s) {
                    // แสดงข้อความเมื่อไม่มีผลลัพธ์
                    emptyTextView.visibility = if (adapter.itemCount == 0) View.VISIBLE else View.GONE
                }
            }

            override fun afterTextChanged(s: android.text.Editable?) {}
        })
    }
}