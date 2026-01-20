package com.example.petplay;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class PlayActivity extends AppCompatActivity {

    private int pilihan = 0; // 0 = belum memilih, 1-4 = pilihan user

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_play);

        Button btnPilih1 = findViewById(R.id.btnPilih1);
        Button btnPilih2 = findViewById(R.id.btnPilih2);
        Button btnPilih3 = findViewById(R.id.btnPilih3);
        Button btnPilih4 = findViewById(R.id.btnPilih4);
        Button btnSubmit = findViewById(R.id.btnSubmit);

        btnPilih1.setOnClickListener(v -> pilihan = 1);
        btnPilih2.setOnClickListener(v -> pilihan = 2);
        btnPilih3.setOnClickListener(v -> pilihan = 3);
        btnPilih4.setOnClickListener(v -> pilihan = 4);

        btnSubmit.setOnClickListener(v -> {
            AlertDialog.Builder dialog = new AlertDialog.Builder(this);
            if (pilihan == 2) {
                dialog.setMessage("Selamat Jawaban mu Benar");
            } else {
                dialog.setMessage("Yah jawabannya Salah nih, Coba main lagi");
            }
            dialog.setPositiveButton("OK", null);
            dialog.show();
        });
    }
}