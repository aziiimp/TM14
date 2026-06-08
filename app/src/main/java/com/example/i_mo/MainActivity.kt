package com.example.i_mo

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var rvBarang: RecyclerView
    private lateinit var viewModel: MainViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        rvBarang = findViewById(R.id.rvBarang)
        rvBarang.layoutManager = LinearLayoutManager(this)

        // Inisialisasi ViewModel arsitektur MVVM
        viewModel = ViewModelProvider(this)[MainViewModel::class.java]

        // Mengamati data barang, jika datang langsung pasang ke adapter
        viewModel.listBarang.observe(this) { dataBarang ->
            val adapter = BarangAdapter(dataBarang) { barang ->
                // Pindah ke DetailActivity saat salah satu baris di-klik
                val intent = Intent(this, DetailActivity::class.java)
                intent.putExtra("DATA_BARANG", barang)
                startActivity(intent)
            }
            rvBarang.adapter = adapter
        }

        // Mengamati jika terjadi error koneksi jaringan
        viewModel.errorFetch.observe(this) { pesanError ->
            Toast.makeText(this, "Koneksi Bermasalah: $pesanError", Toast.LENGTH_LONG).show()
        }

        // Mulai ambil data dari REST API dosen
        viewModel.ambilDataDariAPI()
    }
}