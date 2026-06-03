package com.example.gitbersama;

import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    TextView tvNama, tvPw;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // Hubungkan dengan ID dari XML
        tvNama = findViewById(R.id.tvNama);
        tvPw = findViewById(R.id.tvPw);

        // Tangkap data dari Intent yang dikirim dari MainActivity2
        String namaDiterima = getIntent().getStringExtra("KIRIM_NAMA");
        String passwordDiterima = getIntent().getStringExtra("KIRIM_PASSWORD");

        // Set teks ke TextView
        if (namaDiterima != null && passwordDiterima != null) {
            tvNama.setText(namaDiterima);
            tvPw.setText(passwordDiterima);
        }
    }
}