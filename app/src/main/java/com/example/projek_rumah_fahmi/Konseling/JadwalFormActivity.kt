package com.example.projek_rumah_fahmi.Konseling

import android.app.DatePickerDialog
import android.app.TimePickerDialog
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.example.projek_rumah_fahmi.R
import com.example.projek_rumah_fahmi.data.api.ApiError
import com.example.projek_rumah_fahmi.data.api.RetrofitClient
import com.example.projek_rumah_fahmi.data.model.Konselor
import com.example.projek_rumah_fahmi.databinding.ActivityJadwalFormBinding
import kotlinx.coroutines.launch
import java.util.Calendar
import java.util.Locale

/**
 * Form Tambah (POST) / Edit (PATCH) jadwal konseling.
 * Pilihan konselor diambil dari tabel konselor (GET) -> ini yang mengisi foreign key konselor_id.
 */
class JadwalFormActivity : AppCompatActivity() {
    private lateinit var binding: ActivityJadwalFormBinding
    private var daftarKonselor: List<Konselor> = emptyList()
    private var selectedKonselorId: Long? = null
    private var tanggal: String? = null   // yyyy-MM-dd
    private var jam: String? = null       // HH:mm

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityJadwalFormBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom)
            insets
        }

        val isEdit = intent.hasExtra("id")
        val jadwalId = intent.getLongExtra("id", 0)

        binding.tvFormTitle.text = if (isEdit) "Edit Jadwal Sesi" else "Buat Jadwal Sesi"
        binding.btnSave.text = if (isEdit) "Update" else "Simpan"
        binding.btnBack.setOnClickListener { finish() }

        if (isEdit) {
            selectedKonselorId = intent.getLongExtra("konselor_id", 0)
            tanggal = intent.getStringExtra("tanggal")
            jam = intent.getStringExtra("jam")
            binding.etTopik.setText(intent.getStringExtra("topik"))
            when (intent.getStringExtra("status")) {
                "Terjadwal" -> binding.chipTerjadwal.isChecked = true
                "Selesai" -> binding.chipSelesai.isChecked = true
                else -> binding.chipMenunggu.isChecked = true
            }
        } else {
            binding.chipMenunggu.isChecked = true
        }
        binding.etTanggal.setText(tanggal)
        binding.etJam.setText(jam)

        binding.etTanggal.setOnClickListener { pilihTanggal() }
        binding.etJam.setOnClickListener { pilihJam() }
        binding.actKonselor.setOnItemClickListener { _, _, position, _ ->
            selectedKonselorId = daftarKonselor[position].id
        }

        loadKonselor()

        binding.btnSave.setOnClickListener {
            val topik = binding.etTopik.text.toString().trim()
            val konselorId = selectedKonselorId
            val status = when (binding.chipGroupStatus.checkedChipId) {
                R.id.chipTerjadwal -> "Terjadwal"
                R.id.chipSelesai -> "Selesai"
                else -> "Menunggu"
            }
            if (konselorId == null || tanggal == null || jam == null || topik.isBlank()) {
                Toast.makeText(this, "Isi konselor, tanggal, jam, dan topik", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val data = mapOf<String, Any>(
                "konselor_id" to konselorId,
                "tanggal" to tanggal!!,
                "jam" to jam!!,
                "topik" to topik,
                "status" to status
            )

            binding.btnSave.isEnabled = false
            lifecycleScope.launch {
                try {
                    val api = RetrofitClient.jadwalService
                    val response = if (isEdit) {
                        api.editJadwal(RetrofitClient.API_KEY, "eq.$jadwalId", data)   // PATCH
                    } else {
                        api.addJadwal(RetrofitClient.API_KEY, data)                    // POST
                    }
                    if (response.isSuccessful) {
                        Toast.makeText(this@JadwalFormActivity, "Jadwal tersimpan di Supabase ✅", Toast.LENGTH_SHORT).show()
                        finish()
                    } else {
                        Toast.makeText(this@JadwalFormActivity, ApiError.from(response), Toast.LENGTH_LONG).show()
                    }
                } catch (e: Exception) {
                    Toast.makeText(this@JadwalFormActivity, "Koneksi gagal: ${ApiError.from(e)}", Toast.LENGTH_LONG).show()
                }
                binding.btnSave.isEnabled = true
            }
        }
    }

    // GET konselor untuk mengisi dropdown pilihan
    private fun loadKonselor() {
        lifecycleScope.launch {
            try {
                daftarKonselor = RetrofitClient.konselorService.getKonselor(RetrofitClient.API_KEY)
                val names = daftarKonselor.map { "${it.nama} (${it.spesialisasi})" }
                binding.actKonselor.setAdapter(
                    ArrayAdapter(this@JadwalFormActivity, android.R.layout.simple_list_item_1, names)
                )
                // Mode edit: tampilkan nama konselor yang sudah dipilih
                val index = daftarKonselor.indexOfFirst { it.id == selectedKonselorId }
                if (index >= 0) binding.actKonselor.setText(names[index], false)
                if (daftarKonselor.isEmpty()) {
                    Toast.makeText(this@JadwalFormActivity, "Tambahkan konselor dulu di tab Konselor", Toast.LENGTH_LONG).show()
                }
            } catch (e: Exception) {
                Toast.makeText(this@JadwalFormActivity, "Gagal memuat daftar konselor → ${ApiError.from(e)}", Toast.LENGTH_LONG).show()
            }
        }
    }

    private fun pilihTanggal() {
        val c = Calendar.getInstance()
        DatePickerDialog(this, { _, y, m, d ->
            tanggal = String.format(Locale.US, "%04d-%02d-%02d", y, m + 1, d)
            binding.etTanggal.setText(tanggal)
        }, c.get(Calendar.YEAR), c.get(Calendar.MONTH), c.get(Calendar.DAY_OF_MONTH)).show()
    }

    private fun pilihJam() {
        val c = Calendar.getInstance()
        TimePickerDialog(this, { _, h, min ->
            jam = String.format(Locale.US, "%02d:%02d", h, min)
            binding.etJam.setText(jam)
        }, c.get(Calendar.HOUR_OF_DAY), 0, true).show()
    }
}
