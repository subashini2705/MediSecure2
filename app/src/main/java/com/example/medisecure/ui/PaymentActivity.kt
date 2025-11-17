package com.example.medisecure.ui

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.medisecure.R
import com.example.medisecure.data.MedicineRepository
import com.example.medisecure.model.Medicine

class PaymentActivity : AppCompatActivity() {
    private var medicine: Medicine? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_payment)

        medicine = intent.getParcelableExtra("medicine")

        val etPayee = findViewById<EditText>(R.id.etPayeeName)
        val etUpi = findViewById<EditText>(R.id.etUpiId)
        val etAmount = findViewById<EditText>(R.id.etAmount)
        val etNote = findViewById<EditText>(R.id.etNote)
        val btnPay = findViewById<Button>(R.id.btnPay)
        val tvStatus = findViewById<TextView>(R.id.tvStatus)

        medicine?.let { m ->
            etAmount.setText(String.format("%.2f", m.price))
            etNote.setText(m.name)
        }

        btnPay.setOnClickListener {
            val amount = etAmount.text.toString().toDoubleOrNull() ?: 0.0
            if (amount <= 0) {
                Toast.makeText(this, "Enter valid amount", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            tvStatus.text = "Processing payment..."
            // Mock success
            tvStatus.text = "Payment successful. Dispensing medicine..."

            medicine?.let { m ->
                val ok = MedicineRepository.purchase(m.id, 1)
                if (ok) {
                    Toast.makeText(this, "Dispensed: ${m.name}", Toast.LENGTH_LONG).show()
                    tvStatus.text = "Payment successful. Dispensed ${m.name}."
                } else {
                    tvStatus.text = "Dispense failed: out of stock"
                }
            }
        }
    }
}
