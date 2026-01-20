package com.example.petplay;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;

public class DashboardActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);


    }

    // Fungsi saat klik menu Grooming
    public void openGrooming(View view) {
        Intent intent = new Intent(this, GroomingActivity.class);
        startActivity(intent);
    }

    // Fungsi saat klik menu Toko
    public void openStore(View view) {
        Intent intent = new Intent(this, StoreActivity.class);
        startActivity(intent);
    }

    // Fungsi saat klik menu Forum
    public void openForum(View view) {
        Intent intent = new Intent(this, ForumActivity.class);
        startActivity(intent);
    }

    // Fungsi saat klik menu Main
    public void openFun(View view) {
        Intent intent = new Intent(this, PlayActivity.class);
        startActivity(intent);
    }
}