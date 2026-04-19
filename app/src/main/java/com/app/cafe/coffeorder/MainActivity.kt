package com.app.cafe.coffeorder

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnEspresso = findViewById<Button>(R.id.btnEspresso)
        val btnLatte = findViewById<Button>(R.id.btnLatte)
        val btnCart = findViewById<Button>(R.id.btnCart)

        btnEspresso.setOnClickListener {
            openDetail("Espresso", "Kopi hitam pekat", 15000, R.drawable.espresso)
        }

        btnLatte.setOnClickListener {
            openDetail("Latte", "Kopi susu lembut", 20000, R.drawable.latte)
        }

        btnCart.setOnClickListener {
            startActivity(Intent(this, CartActivity::class.java))
        }
    }

    private fun openDetail(nama: String, desc: String, harga: Int, gambar: Int) {
        val intent = Intent(this, DetailActivity::class.java)
        intent.putExtra("NAMA", nama)
        intent.putExtra("DESC", desc)
        intent.putExtra("HARGA", harga)
        intent.putExtra("GAMBAR", gambar)
        startActivity(intent)
    }
}