package com.example.medisecure.ui

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.medisecure.R
import com.example.medisecure.data.MedicineRepository
import com.example.medisecure.model.Medicine

class AddMedicineActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_medicine)

        val etName = findViewById<EditText>(R.id.etMedicineName)
        val etDesc = findViewById<EditText>(R.id.etDescription)
        val etDosage = findViewById<EditText>(R.id.etDosage)
        val etPrice = findViewById<EditText>(R.id.etPrice)
        val etStock = findViewById<EditText>(R.id.etStock)
        val btnAdd = findViewById<Button>(R.id.btnAdd)
        val btnClear = findViewById<Button>(R.id.btnClear)

        btnAdd.setOnClickListener {
            val name = etName.text.toString().trim()
            val desc = etDesc.text.toString().trim()
            val dosage = etDosage.text.toString().trim()
            val price = etPrice.text.toString().trim().toDoubleOrNull() ?: 0.0
            val stock = etStock.text.toString().trim().toIntOrNull() ?: 0

            if (name.isEmpty()) {
                Toast.makeText(this, "Enter medicine name", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val med = Medicine(name = name, description = desc, dosage = dosage, price = price, stock = stock)
            MedicineRepository.add(med)
            Toast.makeText(this, "Medicine added", Toast.LENGTH_SHORT).show()
            finish()
        }

        btnClear.setOnClickListener {
            etName.text.clear()
            etDesc.text.clear()
            etDosage.text.clear()
            etPrice.text.clear()
            etStock.text.clear()
        }
    }
}
