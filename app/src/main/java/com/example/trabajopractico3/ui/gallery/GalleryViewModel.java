package com.example.trabajopractico3.ui.gallery;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.trabajopractico3.Model.Producto;
import com.example.trabajopractico3.ui.home.HomeViewModel;

import java.util.ArrayList;

public class GalleryViewModel extends ViewModel {

    private MutableLiveData<ArrayList<Producto>> mLista;

    public GalleryViewModel() {
        mLista = new MutableLiveData<>(new ArrayList<>());
    }

    public MutableLiveData<ArrayList<Producto>> getmLista() {
        return mLista;
    }

    public void cargarLista() {
        ArrayList<Producto> productos = new ArrayList<>(HomeViewModel.listaProductos);
        mLista.setValue(productos);
    }

}
