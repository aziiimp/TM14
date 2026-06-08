package com.example.i_mo

import java.io.Serializable

data class Barang(
    val id: Int,
    val nama_barang: String,
    val kategori: String,
    val stok: Int,
    val harga: Int,
    val deskripsi: String
) : Serializable // Digunakan agar data objek bisa dikirim antar Activity
