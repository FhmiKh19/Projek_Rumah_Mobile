package com.example.projek_rumah_fahmi.Info

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.ArrayAdapter
import android.widget.SimpleAdapter
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.projek_rumah_fahmi.R
import com.example.projek_rumah_fahmi.databinding.ActivityInfoBinding

/**
 * Pusat Info MindSpace
 * - Pertemuan 5: Toolbar, Option Menu, CoordinatorLayout (Toolbar hilang saat di-scroll)
 * - Pertemuan 7: ListView dengan ArrayAdapter, SimpleAdapter, dan Custom Adapter (+ Glide)
 */
class InfoActivity : AppCompatActivity() {

    private lateinit var binding: ActivityInfoBinding

    // Data untuk ArrayAdapter (simple_list_item_1)
    private val layananList = listOf(
        "📞 Layanan SEJIWA - 119 ext 8",
        "🏥 Puskesmas terdekat - layanan kesehatan jiwa",
        "🎓 Konseling kampus - Unit Bimbingan Konseling",
        "💬 Into The Light Indonesia - komunitas pencegahan bunuh diri",
        "🧑‍⚕️ Psikolog klinis - praktik mandiri / rumah sakit",
        "🚑 Gawat darurat - 112",
        "🤝 Konseling Online MindSpace - menu Profil"
    )

    // Data untuk SimpleAdapter (simple_list_item_2): judul + deskripsi
    private val tipsList = listOf(
        mapOf("judul" to "Tidur cukup", "deskripsi" to "Usahakan tidur 7–9 jam agar emosi lebih stabil."),
        mapOf("judul" to "Latihan napas 4-7-8", "deskripsi" to "Tarik 4 detik, tahan 7 detik, hembuskan 8 detik."),
        mapOf("judul" to "Tulis jurnal", "deskripsi" to "Menuliskan perasaan membantu mengenali pemicunya."),
        mapOf("judul" to "Bergerak aktif", "deskripsi" to "Jalan kaki 20 menit sehari bisa memperbaiki mood."),
        mapOf("judul" to "Batasi media sosial", "deskripsi" to "Kurangi scrolling sebelum tidur agar pikiran tenang."),
        mapOf("judul" to "Terhubung dengan orang lain", "deskripsi" to "Cerita ke teman atau keluarga yang dipercaya."),
        mapOf("judul" to "Makan teratur", "deskripsi" to "Gula darah stabil membantu konsentrasi dan suasana hati."),
        mapOf("judul" to "Minta bantuan profesional", "deskripsi" to "Jika sedih berkepanjangan, hubungi psikolog atau konselor.")
    )

    // Data untuk Custom Adapter
    private val artikelList = listOf(
        ArtikelModel(
            "Kesehatan Mental: Memperkuat Respons Kita",
            "Pengertian kesehatan mental dan faktor yang memengaruhinya.",
            "WHO",
            "https://picsum.photos/seed/mindspace-health/200/200",
            "https://www.who.int/news-room/fact-sheets/detail/mental-health-strengthening-our-response"
        ),
        ArtikelModel(
            "Depresi",
            "Gejala, faktor risiko, dan cara penanganan depresi.",
            "WHO",
            "https://picsum.photos/seed/mindspace-depresi/200/200",
            "https://www.who.int/news-room/fact-sheets/detail/depression"
        ),
        ArtikelModel(
            "Gangguan Kecemasan",
            "Mengenali rasa cemas berlebih dan kapan perlu bantuan.",
            "WHO",
            "https://picsum.photos/seed/mindspace-cemas/200/200",
            "https://www.who.int/news-room/fact-sheets/detail/anxiety-disorders"
        ),
        ArtikelModel(
            "Gangguan Mental",
            "Jenis-jenis gangguan mental dan dukungan yang tersedia.",
            "WHO",
            "https://picsum.photos/seed/mindspace-mental/200/200",
            "https://www.who.int/news-room/fact-sheets/detail/mental-disorders"
        ),
        ArtikelModel(
            "Kesehatan Mental Remaja",
            "Tantangan kesehatan mental pada usia remaja dan mahasiswa.",
            "WHO",
            "https://picsum.photos/seed/mindspace-remaja/200/200",
            "https://www.who.int/news-room/fact-sheets/detail/adolescent-mental-health"
        )
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityInfoBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Toolbar sebagai ActionBar + tombol back
        setSupportActionBar(binding.toolbarInfo)
        supportActionBar?.apply {
            title = "Pusat Info MindSpace"
            subtitle = "Layanan, tips, dan artikel"
            setDisplayHomeAsUpEnabled(true)
            setDisplayShowHomeEnabled(true)
            setHomeAsUpIndicator(R.drawable.ic_arrow_back)
        }

        // Ganti isi ListView sesuai tombol yang dipilih
        binding.toggleListType.addOnButtonCheckedListener { _, checkedId, isChecked ->
            if (!isChecked) return@addOnButtonCheckedListener
            when (checkedId) {
                R.id.btnListLayanan -> tampilkanLayanan()
                R.id.btnListTips -> tampilkanTips()
                R.id.btnListArtikel -> tampilkanArtikel()
            }
        }

        tampilkanLayanan()
    }

    // ArrayAdapter + simple_list_item_1
    private fun tampilkanLayanan() {
        binding.txtListCaption.text = "Daftar layanan bantuan (ArrayAdapter)"
        val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, layananList)
        binding.lvInfo.adapter = adapter
        binding.lvInfo.setOnItemClickListener { _, _, position, _ ->
            Toast.makeText(this, layananList[position], Toast.LENGTH_SHORT).show()
        }
    }

    // SimpleAdapter + simple_list_item_2
    private fun tampilkanTips() {
        binding.txtListCaption.text = "Tips menjaga kesehatan mental (SimpleAdapter)"
        val adapter = SimpleAdapter(
            this,
            tipsList,
            android.R.layout.simple_list_item_2,
            arrayOf("judul", "deskripsi"),
            intArrayOf(android.R.id.text1, android.R.id.text2)
        )
        binding.lvInfo.adapter = adapter
        binding.lvInfo.setOnItemClickListener { _, _, position, _ ->
            Toast.makeText(this, "Tips: ${tipsList[position]["judul"]}", Toast.LENGTH_SHORT).show()
        }
    }

    // Custom Adapter (BaseAdapter) + Glide, klik membuka WebView
    private fun tampilkanArtikel() {
        binding.txtListCaption.text = "Artikel pilihan, ketuk untuk membaca (Custom Adapter)"
        binding.lvInfo.adapter = ArtikelAdapter(this, artikelList)
        binding.lvInfo.setOnItemClickListener { _, _, position, _ ->
            val artikel = artikelList[position]
            bukaWeb(artikel.url, artikel.judul)
        }
    }

    private fun bukaWeb(url: String, judul: String) {
        val intent = Intent(this, WebViewActivity::class.java)
        intent.putExtra(WebViewActivity.EXTRA_URL, url)
        intent.putExtra(WebViewActivity.EXTRA_TITLE, judul)
        startActivity(intent)
    }

    // Option Menu
    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.menu_info, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            android.R.id.home -> {
                onBackPressedDispatcher.onBackPressed()
                true
            }
            R.id.action_web -> {
                bukaWeb(WebViewActivity.DEFAULT_URL, "Situs WHO")
                true
            }
            R.id.action_about -> {
                AlertDialog.Builder(this)
                    .setTitle("Tentang Pusat Info")
                    .setMessage("Kumpulan layanan bantuan, tips harian, dan artikel kesehatan mental untuk pengguna MindSpace.")
                    .setPositiveButton("Tutup") { dialog, _ -> dialog.dismiss() }
                    .show()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }
}
