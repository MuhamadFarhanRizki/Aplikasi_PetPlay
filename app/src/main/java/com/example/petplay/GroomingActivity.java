package com.example.petplay;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class GroomingActivity extends AppCompatActivity {

    EditText editNamaHewan, editJenisHewan, editUsiaHewan, editLokasiGrooming;
    Button btnSubmit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_grooming);

        editNamaHewan = findViewById(R.id.editNamaHewan);
        editJenisHewan = findViewById(R.id.editJenisHewan);
        editUsiaHewan = findViewById(R.id.editUsiaHewan);
        editLokasiGrooming = findViewById(R.id.editLokasiGrooming);
        btnSubmit = findViewById(R.id.btnSubmit);

        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String nama = editNamaHewan.getText().toString();
                String jenis = editJenisHewan.getText().toString();
                String usia = editUsiaHewan.getText().toString();
                String lokasi = editLokasiGrooming.getText().toString();

                if (nama.isEmpty() || jenis.isEmpty() || usia.isEmpty() || lokasi.isEmpty()) {
                    Toast.makeText(GroomingActivity.this, "Harap isi semua data!", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(GroomingActivity.this, "Data berhasil disubmit! Mohon datang ke tempat perawatan.", Toast.LENGTH_LONG).show();
                }
            }
        });
    }
}