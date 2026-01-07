package com.natthaphong.mikishopapplication

import android.content.Context
import android.os.Bundle
import android.content.Intent
import android.graphics.BitmapFactory
import android.graphics.BitmapFactory.Options
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.*
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.bottomsheet.BottomSheetDialog
import fragments.AddressFragment
import fragments.ContactFragment

class Adapter(private var countryList: ArrayList<ProductModel>) :
    RecyclerView.Adapter<Adapter.ViewHolder>(), Filterable {

    private val countryListFULL: ArrayList<ProductModel> = ArrayList(countryList)
    private var filteredList: ArrayList<ProductModel> = ArrayList(countryList)

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val Pname: TextView = itemView.findViewById(R.id.nameproduct)
        val Pimg: ImageView = itemView.findViewById(R.id.imageproduct)
        val Pprice: TextView = itemView.findViewById(R.id.piceproduct)
        val bthdis: Button = itemView.findViewById(R.id.dis)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_row, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val product = filteredList[position]
        holder.Pname.text = product.productName
        holder.Pprice.text = product.productPrice

        // โหลดรูปภาพด้วย downsampling
        loadImageWithSampling(holder.Pimg, product.productimg, 150)

        holder.bthdis.setOnClickListener {
            showPopup(holder.itemView.context, product)
        }
    }

    override fun getItemCount(): Int = filteredList.size

    override fun getItemId(position: Int): Long =
        filteredList[position].productName.hashCode().toLong()

    private fun showPopup(context: Context, product: ProductModel) {
        val dialog = BottomSheetDialog(context)
        val view = LayoutInflater.from(context).inflate(R.layout.popup_item, null)

        val Dp = view.findViewById<ImageView>(R.id.Dimageproduct)
        val Dn = view.findViewById<TextView>(R.id.dnp)
        val Ddis = view.findViewById<TextView>(R.id.dis2)
        val Dcall = view.findViewById<Button>(R.id.bbh2)
        val Dmaps = view.findViewById<Button>(R.id.bbh3)
        val closeButton = view.findViewById<ImageButton>(R.id.Dcross)

        closeButton.setOnClickListener { dialog.dismiss() }
        Dn.text = product.productName
        Ddis.text = "${product.productDis}\nราคา: ${product.productPrice}"

        // โหลดรูปภาพสำหรับ popup ด้วยขนาดใหญ่กว่าเล็กน้อย
        loadImageWithSampling(Dp, product.productimg, 300)

        Dcall.setOnClickListener {
            dialog.dismiss()
            val fragment = ContactFragment().apply {
                arguments = Bundle().apply {
                    putString("type", "call")
                }
            }
            (context as? androidx.fragment.app.FragmentActivity)?.supportFragmentManager
                ?.beginTransaction()
                ?.replace(R.id.fragment_container, fragment)
                ?.addToBackStack(null)
                ?.commit()
        }

        Dmaps.setOnClickListener {
            dialog.dismiss()
            val fragment = AddressFragment().apply {
                arguments = Bundle().apply {
                    putString("type", "map")
                }
            }
            (context as? androidx.fragment.app.FragmentActivity)?.supportFragmentManager
                ?.beginTransaction()
                ?.replace(R.id.fragment_container, fragment)
                ?.addToBackStack(null)
                ?.commit()
        }

        dialog.setContentView(view)
        dialog.show()
    }

    // ฟังก์ชันโหลดรูปภาพด้วย downsampling
    private fun loadImageWithSampling(imageView: ImageView, resourceId: Int, targetSize: Int) {
        // อ่านเฉพาะขนาดของรูปภาพ
        val options = BitmapFactory.Options().apply {
            inJustDecodeBounds = true
        }
        BitmapFactory.decodeResource(imageView.context.resources, resourceId, options)

        // คำนวณ sampling size
        val scaleFactor = calculateInSampleSize(options, targetSize, targetSize)

        // โหลดรูปภาพด้วย sampling
        val decodeOptions = BitmapFactory.Options().apply {
            inSampleSize = scaleFactor
            inPreferredConfig = android.graphics.Bitmap.Config.RGB_565 // ใช้ memory น้อยลง
        }

        // โหลดและแสดงผล
        val bitmap = BitmapFactory.decodeResource(
            imageView.context.resources,
            resourceId,
            decodeOptions
        )
        imageView.setImageBitmap(bitmap)
    }

    private fun calculateInSampleSize(
        options: BitmapFactory.Options,
        reqWidth: Int,
        reqHeight: Int
    ): Int {
        // ความสูงและความกว้างของรูปภาพต้นฉบับ
        val height = options.outHeight
        val width = options.outWidth
        var inSampleSize = 1

        if (height > reqHeight || width > reqWidth) {
            val halfHeight = height / 2
            val halfWidth = width / 2

            // คำนวณค่าที่ใหญ่ที่สุดของ inSampleSize
            while (halfHeight / inSampleSize >= reqHeight &&
                halfWidth / inSampleSize >= reqWidth) {
                inSampleSize *= 2
            }
        }

        return inSampleSize
    }

    override fun getFilter(): Filter {
        return object : Filter() {
            override fun performFiltering(constraint: CharSequence?): FilterResults {
                val filteredList = if (constraint.isNullOrEmpty()) {
                    ArrayList(countryListFULL)
                } else {
                    val filterPattern = constraint.toString().lowercase().trim()
                    countryListFULL.filter {
                        it.productName.lowercase().contains(filterPattern) ||
                                it.productDis.lowercase().contains(filterPattern)
                    } as ArrayList<ProductModel>
                }
                return FilterResults().apply { values = filteredList }
            }

            @Suppress("UNCHECKED_CAST")
            override fun publishResults(constraint: CharSequence?, results: FilterResults?) {
                filteredList = results?.values as? ArrayList<ProductModel> ?: ArrayList()
                notifyDataSetChanged()
            }
        }
    }

    fun updateData(newList: List<ProductModel>) {
        countryListFULL.clear()
        countryListFULL.addAll(newList)
        filteredList.clear()
        filteredList.addAll(newList)
        notifyDataSetChanged()
    }
}