package com.example.trabajopractico3.ui.busqueda;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Toast;

import com.example.trabajopractico3.Model.Producto;
import com.example.trabajopractico3.R;
import com.example.trabajopractico3.databinding.FragmentBusquedaBinding;
import com.example.trabajopractico3.databinding.FragmentGalleryBinding;
import com.example.trabajopractico3.ui.gallery.GalleryViewModel;

import java.util.ArrayList;


public class BusquedaFragment extends Fragment {
    private BusquedaViewModel mv;
    private FragmentBusquedaBinding binding;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentBusquedaBinding.inflate(inflater, container, false);
        mv = new ViewModelProvider(this).get(BusquedaViewModel.class);
        View root = binding.getRoot();

        binding.btnBuscar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String codigo = binding.etBuscar.getText().toString();
                Bundle bundle = new Bundle();
                mv.verificar(bundle);
                bundle.putString("codigo", codigo);
                Navigation.findNavController(getActivity(), R.id.nav_host_fragment_content_main).navigate(R.id.detalle_ProductoFragment, bundle);
            }
        });

        return root;
    }
}