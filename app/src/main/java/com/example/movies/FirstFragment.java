package com.example.movies;

// ARCHIVO LEGACY - NO USAR - SERÁ ELIMINADO
// Este archivo es del proyecto antiguo "Movies"
// El nuevo proyecto "ReUseAR" usa código Kotlin en com.example.reusear

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;


public class FirstFragment extends Fragment {

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Legacy fragment - not used
        return inflater.inflate(android.R.layout.simple_list_item_1, container, false);
    }
}
