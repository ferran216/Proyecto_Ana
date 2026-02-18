package com.example.movies;

// ARCHIVO LEGACY - NO USAR - SERÁ ELIMINADO
// Este archivo es del proyecto antiguo "Movies"
// El nuevo proyecto "ReUseAR" usa código Kotlin en com.example.reusear

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

class MainActivity_fixed extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Legacy activity - not used
        setContentView(android.R.layout.simple_list_item_1);
    }
}

