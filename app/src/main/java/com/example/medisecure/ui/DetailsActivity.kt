package com.example.medisecure.ui

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.medisecure.R
import com.example.medisecure.model.Medicine

class DetailsActivity : AppCompatActivity() {
    private var medicine: Medicine? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_medicine_details)

        medicine = intent.getParcelableExtra("medicine")

        val tvName = findViewById<TextView>(R.id.tvMedicineName)
        val tvDesc = findViewById<TextView>(R.id.tvDescription)
        val btnBuy = findViewById<Button>(R.id.btnBuy)
        val btnBack = findViewById<Button>(R.id.btnBack)

        medicine?.let { m ->
            tvName.text = "💊 ${m.name}"
            tvDesc.text = "Description: ${m.description}\nDosage: ${m.dosage}\nStock: ${m.stock}\nPrice: ₹${m.price}"
        }

        btnBuy.setOnClickListener {
            if (medicine == null) return@setOnClickListener
            if (medicine!!.stock <= 0) {
                Toast.makeText(this, "Out of stock", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val i = Intent(this, PaymentActivity::class.java)
            i.putExtra("medicine", medicine)
            startActivity(i)
        }

        btnBack.setOnClickListener { finish() }
    }
}
