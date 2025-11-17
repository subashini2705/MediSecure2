package com.example.medisecure.ui

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.medisecure.R
import com.example.medisecure.data.MedicineRepository
import com.example.medisecure.model.Medicine

class MainActivity : AppCompatActivity() {

    // keep a local reference to the RecyclerView so 'rvMedicines' is never unresolved
    private lateinit var rvMedicines: RecyclerView
    private lateinit var adapter: MedicineAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // ensure this points to the layout file that contains the RecyclerView id rvMedicines
        setContentView(R.layout.activity_dashboard)

        // find the RecyclerView by id (this avoids generated binding issues)
        rvMedicines = findViewById(R.id.rvMedicines)

        // setup layout manager and adapter
        rvMedicines.layoutManager = LinearLayoutManager(this)
        adapter = MedicineAdapter(this, MedicineRepository.getAll()) { med ->
            // on item click: open details
            val i = Intent(this, DetailsActivity::class.java)
            i.putExtra("medicine", med)
            startActivity(i)
        }
        rvMedicines.adapter = adapter

        // add button to open add activity (optional; safe if present)
        findViewById<android.view.View?>(R.id.btnAddMedicine)?.setOnClickListener {
            startActivity(Intent(this, AddMedicineActivity::class.java))
        }
    }

    override fun onResume() {
        super.onResume()
        // refresh list in case items were added/changed
        adapter.update(MedicineRepository.getAll())
    }
}
