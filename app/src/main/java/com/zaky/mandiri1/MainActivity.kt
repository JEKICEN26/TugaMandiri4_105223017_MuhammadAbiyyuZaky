package com.zaky.mandiri1

import android.content.Intent
import android.os.Bundle
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    
    private val listMahasiswa = mutableListOf("Zaky", "Ahmad", "Budi", "Citra", "Dewi")
    private lateinit var adapter: MahasiswaAdapter
    private var lastClickedPosition: Int = -1

    // Launcher untuk menerima hasil dari ProfileActivity
    private val profileLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == RESULT_OK) {
            val updatedName = result.data?.getStringExtra("UPDATED_NAME")
            if (updatedName != null && lastClickedPosition != -1) {
                // Update data di list dan beritahu adapter
                listMahasiswa[lastClickedPosition] = updatedName
                adapter.notifyItemChanged(lastClickedPosition)
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val rvMahasiswa = findViewById<RecyclerView>(R.id.rvMahasiswa)
        
        adapter = MahasiswaAdapter(listMahasiswa) { name ->
            lastClickedPosition = listMahasiswa.indexOf(name)
            val intent = Intent(this, ProfileActivity::class.java)
            intent.putExtra("EXTRA_NAME", name)
            profileLauncher.launch(intent) // Gunakan launcher, bukan startActivity
        }

        rvMahasiswa.layoutManager = LinearLayoutManager(this)
        rvMahasiswa.adapter = adapter
    }
}