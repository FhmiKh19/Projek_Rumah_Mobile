package com.example.projek_rumah_fahmi.Konseling

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.example.projek_rumah_fahmi.data.api.ApiError
import com.example.projek_rumah_fahmi.data.api.RetrofitClient
import com.example.projek_rumah_fahmi.databinding.ActivityKonselorFormBinding
import kotlinx.coroutines.launch

/**
 * Satu form untuk Tambah (POST) dan Edit (PATCH) konselor.
 * Mode edit ditandai dengan adanya extra "id" di Intent.
 */
class KonselorFormActivity : AppCompatActivity() {
    private lateinit var binding: ActivityKonselorFormBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityKonselorFormBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom)
            insets
        }

        val isEdit = intent.hasExtra("id")
        val konselorId = intent.getLongExtra("id", 0)

        binding.tvFormTitle.text = if (isEdit) "Edit Konselor" else "Tambah Konselor"
        binding.btnSave.text = if (isEdit) "Update" else "Simpan"
        binding.btnBack.setOnClickListener { finish() }

        if (isEdit) {
            binding.etNama.setText(intent.getStringExtra("nama"))
            binding.etSpesialisasi.setText(intent.getStringExtra("spesialisasi"))
            binding.etWhatsapp.setText(intent.getStringExtra("no_whatsapp"))
            binding.etPengalaman.setText(intent.getIntExtra("pengalaman_tahun", 0).toString())
        }

        binding.btnSave.setOnClickListener {
            val nama = binding.etNama.text.toString().trim()
            val spesialisasi = binding.etSpesialisasi.text.toString().trim()
            val wa = binding.etWhatsapp.text.toString().trim()
            val pengalaman = binding.etPengalaman.text.toString().trim().toIntOrNull()

            if (nama.isBlank() || spesialisasi.isBlank() || wa.isBlank() || pengalaman == null) {
                Toast.makeText(this, "Isi semua kolom dengan benar", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Body JSON: key = nama kolom di tabel Supabase
            val data = mapOf<String, Any>(
                "nama" to nama,
                "spesialisasi" to spesialisasi,
                "no_whatsapp" to wa,
                "pengalaman_tahun" to pengalaman
            )

            binding.btnSave.isEnabled = false
            lifecycleScope.launch {
                try {
                    val api = RetrofitClient.konselorService
                    val response = if (isEdit) {
                        api.editKonselor(RetrofitClient.API_KEY, "eq.$konselorId", data)   // PATCH
                    } else {
                        api.addKonselor(RetrofitClient.API_KEY, data)                      // POST
                    }
                    if (response.isSuccessful) {
                        Toast.makeText(this@KonselorFormActivity, "Data tersimpan di Supabase ✅", Toast.LENGTH_SHORT).show()
                        finish()
                    } else {
                        Toast.makeText(this@KonselorFormActivity, ApiError.from(response), Toast.LENGTH_LONG).show()
                    }
                } catch (e: Exception) {
                    Toast.makeText(this@KonselorFormActivity, "Koneksi gagal: ${ApiError.from(e)}", Toast.LENGTH_LONG).show()
                }
                binding.btnSave.isEnabled = true
            }
        }
    }
}
