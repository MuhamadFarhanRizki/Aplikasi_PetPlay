package com.example.petplay;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class StoreActivity extends AppCompatActivity {

    Button btnBeli1, btnBeli2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_store);

        btnBeli1 = findViewById(R.id.btnBeli1);
        btnBeli2 = findViewById(R.id.btnBeli2);

        View.OnClickListener beliListener = v -> Toast.makeText(
                StoreActivity.this,
                "Terima kasih, selanjutnya mohon melanjutkan ke pembayaran dan mohon ditunggu barangnya",
                Toast.LENGTH_LONG
        ).show();

        btnBeli1.setOnClickListener(beliListener);
        btnBeli2.setOnClickListener(beliListener);
    }
}