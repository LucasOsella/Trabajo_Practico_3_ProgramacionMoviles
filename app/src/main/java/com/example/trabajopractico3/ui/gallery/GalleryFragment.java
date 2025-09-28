package com.example.trabajopractico3.ui.gallery;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.trabajopractico3.Model.Producto;
import com.example.trabajopractico3.databinding.FragmentGalleryBinding;

import java.util.ArrayList;

public class GalleryFragment extends Fragment {

    private FragmentGalleryBinding binding;
    private GalleryViewModel mv;
    private ProductoAdapter adapter;



    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {

        mv = new ViewModelProvider(this).get(GalleryViewModel.class);
        binding = FragmentGalleryBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        GridLayoutManager glm = new GridLayoutManager(getContext(), 1, GridLayoutManager.VERTICAL, false);
        binding.lwLista.setLayoutManager(glm);

        adapter = new ProductoAdapter(new ArrayList<>(), getLayoutInflater(), getContext());
        binding.lwLista.setAdapter(adapter);

        mv.getmLista().observe(getViewLifecycleOwner(), productos -> {
            adapter.setLista(productos);
        });

        mv.cargarLista();

        return root;
    }


    @Override
    public void onDestroy() {
        super.onDestroy();
    }

}
