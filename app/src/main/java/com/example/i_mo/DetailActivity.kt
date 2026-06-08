package com.example.i_mo

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        // Mengambil data objek Barang yang dikirim dari MainActivity secara aman lintas versi SDK Android
        val barang = if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.TIRAMISU) {
            intent.getSerializableExtra("DATA_BARANG", Barang::class.java)
        } else {
            @Suppress("DEPRECATION")
            intent.getSerializableExtra("DATA_BARANG") as? Barang
        }

        // Tampilkan data ke komponen Layout jika datanya berhasil diterima
        if (barang != null) {
            findViewById<TextView>(R.id.detNama).text = barang.nama_barang
            findViewById<TextView>(R.id.detKategori).text = "Kategori: ${barang.kategori}"
            findViewById<TextView>(R.id.detHarga).text = "Harga: Rp ${barang.harga}"
            findViewById<TextView>(R.id.detStok).text = "Stok tersisa: ${barang.stok}"
            findViewById<TextView>(R.id.detDeskripsi).text = barang.deskripsi
        }
    }
}