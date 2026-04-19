package com.app.cafe.coffeorder

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class DetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        val img = findViewById<ImageView>(R.id.imgCoffee)
        val tvNama = findViewById<TextView>(R.id.tvNama)
        val tvDesc = findViewById<TextView>(R.id.tvDesc)
        val tvHarga = findViewById<TextView>(R.id.tvHarga)
        val btnAdd = findViewById<Button>(R.id.btnAdd)

        val nama = intent.getStringExtra("NAMA")
        val desc = intent.getStringExtra("DESC")
        val harga = intent.getIntExtra("HARGA", 0)
        val gambar = intent.getIntExtra("GAMBAR", 0)

        tvNama.text = nama
        tvDesc.text = desc
        tvHarga.text = "Rp $harga"
        img.setImageResource(gambar)

        btnAdd.setOnClickListener {
            CartManager.cartList.add("$nama - Rp $harga")
            Toast.makeText(this, "Ditambahkan ke keranjang", Toast.LENGTH_SHORT).show()
        }
    }
}