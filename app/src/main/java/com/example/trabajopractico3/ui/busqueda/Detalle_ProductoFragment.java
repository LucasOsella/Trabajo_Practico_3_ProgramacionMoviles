package com.example.trabajopractico3.ui.busqueda;

import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.trabajopractico3.Model.Producto;
import com.example.trabajopractico3.R;
import com.example.trabajopractico3.databinding.FragmentBusquedaBinding;
import com.example.trabajopractico3.databinding.FragmentDetalleProductoBinding;

public class Detalle_ProductoFragment extends Fragment {

    private DetalleProductoViewModel mViewModel;
    private FragmentDetalleProductoBinding binding;

    public static Detalle_ProductoFragment newInstance() {
        return new Detalle_ProductoFragment();
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        mViewModel = new ViewModelProvider(this).get(DetalleProductoViewModel.class);
        binding = FragmentDetalleProductoBinding.inflate(inflater, container,false);
        View root = binding.getRoot();
        mViewModel.getMutableProducto().observe(getViewLifecycleOwner(), new Observer<Producto>() {
            @Override
            public void onChanged(Producto producto) {
                binding.tvCodigo.setText(producto.getCodigo());
                binding.tvDescripcion.setText(producto.getDescripcion());
                binding.tvPrecio.setText(String.valueOf(producto.getPrecio()));
            }
        });
        mViewModel.buscarProducto(getArguments());

        return root;
    }

}