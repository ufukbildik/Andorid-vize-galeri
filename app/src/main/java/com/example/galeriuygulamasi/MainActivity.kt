package com.example.galeriuygulamasi

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // View'ları bağla
        val imageViewPhoto = findViewById<ImageView>(R.id.imageViewPhoto)
        val tvStatus = findViewById<TextView>(R.id.tvStatus)
        val btnSave = findViewById<Button>(R.id.btnSave)
        val btnCancel = findViewById<Button>(R.id.btnCancel)

        // Başlangıçta durum yazısını boş yap (emin olmak için)
        tvStatus.text = ""

        // Kaydet butonu
        btnSave.setOnClickListener {
            tvStatus.text = "Resim kaydedildi"
        }

        // İptal butonu
        btnCancel.setOnClickListener {
            tvStatus.text = "İptal edildi"
        }
    }
}