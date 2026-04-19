package com.app.cafe.coffeorder

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class CartActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cart)

        val tvCart = findViewById<TextView>(R.id.tvCart)

        if (CartManager.cartList.isEmpty()) {
            tvCart.text = "Keranjang kosong 🛒"
        } else {
            tvCart.text = CartManager.cartList.joinToString("\n")
        }
    }
}