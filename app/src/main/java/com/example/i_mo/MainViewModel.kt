package com.example.i_mo

import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.android.volley.NoConnectionError
import com.android.volley.ParseError
import com.android.volley.Request
import com.android.volley.ServerError
import com.android.volley.TimeoutError
import com.android.volley.toolbox.JsonObjectRequest
import com.android.volley.toolbox.Volley
import org.json.JSONObject

class MainViewModel(application: Application) : AndroidViewModel(application) {

    private val _listBarang = MutableLiveData<List<Barang>>()
    val listBarang: LiveData<List<Barang>> get() = _listBarang

    private val _errorFetch = MutableLiveData<String>()
    val errorFetch: LiveData<String> get() = _errorFetch

    fun ambilDataDariAPI() {
        // 1. PASTIKAN IP INI SESUAI DENGAN HASIL 'ipconfig' DI LAPTOP ANDA
        // 2. PASTIKAN NAMA FOLDER 'imo' ATAU 'imo_api' SUDAH BENAR
        val urlAPI = "http://192.168.1.10/imo_api/barang.php"

        Log.d("IMo_DEBUG", "Menghubungi: $urlAPI")
        val queue = Volley.newRequestQueue(getApplication())

        val jsonObjectRequest = JsonObjectRequest(Request.Method.GET, urlAPI, null,
            { response ->
                Log.d("IMo_DEBUG", "Response Sukses: $response")
                parseJSONData(response)
            },
            { error ->
                val errorMessage = when (error) {
                    is TimeoutError -> "RTO: Server lambat atau IP salah"
                    is NoConnectionError -> "Koneksi Ditolak: Cek Wi-Fi & Firewall Laptop"
                    is ServerError -> "Server Error: ${error.networkResponse?.statusCode}"
                    is ParseError -> "Format JSON Salah (Bukan JSONObject)"
                    else -> "Error: ${error.javaClass.simpleName} - ${error.message ?: "Cek IP"}"
                }
                Log.e("IMo_DEBUG", errorMessage)
                _errorFetch.value = errorMessage
            }
        )
        queue.add(jsonObjectRequest)
    }

    private fun parseJSONData(response: JSONObject) {
        val dataList = ArrayList<Barang>()
        try {
            // Jika PHP Anda tidak membungkus array dalam "data", sesuaikan di sini
            val arrayKey = "data"
            if (!response.has(arrayKey)) {
                _errorFetch.value = "Kunci '$arrayKey' tidak ada di JSON"
                return
            }

            val jsonArray = response.getJSONArray(arrayKey)
            for (i in 0 until jsonArray.length()) {
                val obj = jsonArray.getJSONObject(i)
                dataList.add(Barang(
                    obj.getInt("id"),
                    obj.getString("nama_barang"),
                    obj.getString("kategori"),
                    obj.getInt("stok"),
                    obj.getInt("harga"),
                    obj.getString("deskripsi")
                ))
            }
            _listBarang.value = dataList
        } catch (e: Exception) {
            _errorFetch.value = "Gagal baca data: ${e.localizedMessage}"
        }
    }
}