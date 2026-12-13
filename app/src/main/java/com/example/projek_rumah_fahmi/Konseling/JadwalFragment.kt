package com.example.projek_rumah_fahmi.Konseling

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.projek_rumah_fahmi.data.api.ApiError
import com.example.projek_rumah_fahmi.data.api.RetrofitClient
import com.example.projek_rumah_fahmi.data.model.JadwalKonseling
import com.example.projek_rumah_fahmi.databinding.FragmentKonselingListBinding
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import kotlinx.coroutines.launch

/**
 * Tab "Jadwal Sesi": CRUD tabel mobile.jadwal_konseling lewat Retrofit.
 * Hasil GET sudah membawa nama konselor (relasi foreign key).
 */
class JadwalFragment : Fragment() {
    private var _binding: FragmentKonselingListBinding? = null
    private val binding get() = _binding!!
    private lateinit var adapter: JadwalAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentKonselingListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.tvSubtitle.text = "Jadwal sesi konselingmu, tersimpan online di Supabase."
        binding.tvEmptyTitle.text = "Belum ada jadwal sesi"
        binding.tvEmptyDesc.text = "Tekan tombol + untuk membuat jadwal konseling."
        binding.fabAdd.contentDescription = "Tambah jadwal"

        adapter = JadwalAdapter(
            onEdit = { openForm(it) },
            onDelete = { confirmDelete(it) }
        )
        binding.rvData.layoutManager = LinearLayoutManager(requireContext())
        binding.rvData.adapter = adapter
        binding.fabAdd.setOnClickListener { openForm() }
        binding.swipeRefresh.setOnRefreshListener { loadJadwal() }
    }

    override fun onResume() {
        super.onResume()
        if (_binding != null) loadJadwal()
    }

    private fun openForm(j: JadwalKonseling? = null) {
        val intent = Intent(requireContext(), JadwalFormActivity::class.java)
        if (j != null) {
            intent.putExtra("id", j.id)
            intent.putExtra("konselor_id", j.konselorId)
            intent.putExtra("tanggal", j.tanggal)
            intent.putExtra("jam", j.jam.take(5))
            intent.putExtra("topik", j.topik)
            intent.putExtra("status", j.status)
        }
        startActivity(intent)
    }

    // READ -> GET /rest/v1/jadwal_konseling?select=*,konselor(nama,spesialisasi)
    private fun loadJadwal() {
        binding.swipeRefresh.isRefreshing = true
        viewLifecycleOwner.lifecycleScope.launch {
            try {
                val data = RetrofitClient.jadwalService.getJadwal(RetrofitClient.API_KEY)
                val b = _binding ?: return@launch
                adapter.updateData(data)
                b.layoutEmpty.isVisible = data.isEmpty()
            } catch (e: Exception) {
                if (_binding != null) toast("Gagal memuat jadwal → ${ApiError.from(e)}")
            } finally {
                _binding?.swipeRefresh?.isRefreshing = false
            }
        }
    }

    // DELETE -> DELETE /rest/v1/jadwal_konseling?id=eq.N
    private fun confirmDelete(j: JadwalKonseling) {
        MaterialAlertDialogBuilder(requireContext())
            .setTitle("Hapus Jadwal")
            .setMessage("Hapus jadwal sesi '${j.topik}'?")
            .setNegativeButton("Batal", null)
            .setPositiveButton("Hapus") { _, _ ->
                viewLifecycleOwner.lifecycleScope.launch {
                    try {
                        val response = RetrofitClient.jadwalService.deleteJadwal(
                            RetrofitClient.API_KEY, "eq.${j.id}"
                        )
                        if (response.isSuccessful) {
                            toast("Jadwal dihapus")
                            loadJadwal()
                        } else toast(ApiError.from(response))
                    } catch (e: Exception) {
                        toast("Koneksi gagal: ${ApiError.from(e)}")
                    }
                }
            }
            .show()
    }

    private fun toast(msg: String) =
        Toast.makeText(requireContext(), msg, Toast.LENGTH_LONG).show()

    override fun onDestroyView() {
        binding.rvData.adapter = null
        _binding = null
        super.onDestroyView()
    }
}
