package com.example.medisecure.data

import com.example.medisecure.model.Medicine

object MedicineRepository {
    private val meds = mutableListOf<Medicine>()

    init {
        meds.add(Medicine(name = "Paracetamol", description = "Fever & pain relief", dosage = "500 mg", price = 20.0, stock = 50))
        meds.add(Medicine(name = "Dolo-650", description = "Pain & fever", dosage = "650 mg", price = 30.0, stock = 40))
        meds.add(Medicine(name = "Vicks Vaporub", description = "Cold & congestion", dosage = "Apply externally", price = 55.0, stock = 25))
        meds.add(Medicine(name = "Crocine Advance", description = "Pain reliever", dosage = "500 mg", price = 20.0, stock = 20))
        meds.add(Medicine(name = "Digene Tablets", description = "Antacid", dosage = "1 tablet", price = 40.0, stock = 30))
        meds.add(Medicine(name = "Cetirizine", description = "Allergy relief", dosage = "10 mg", price = 15.0, stock = 80))
        meds.add(Medicine(name = "Amoxicillin", description = "Antibiotic", dosage = "250 mg", price = 50.0, stock = 15))
        meds.add(Medicine(name = "Disprin", description = "Pain relief", dosage = "325 mg", price = 10.0, stock = 60))
    }

    fun getAll(): List<Medicine> = meds.toList()

    fun add(m: Medicine) { meds.add(m) }

    fun findById(id: Long): Medicine? = meds.find { it.id == id }

    fun update(m: Medicine) {
        val idx = meds.indexOfFirst { it.id == m.id }
        if (idx >= 0) meds[idx] = m
    }

    fun remove(id: Long) { meds.removeAll { it.id == id } }

    fun purchase(id: Long, qty: Int): Boolean {
        val med = findById(id) ?: return false
        return if (med.stock >= qty) {
            med.stock -= qty
            true
        } else false
    }
}
