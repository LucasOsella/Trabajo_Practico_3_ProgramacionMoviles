package com.example.trabajopractico3.ui.busqueda;

import android.app.Application;
import android.os.Bundle;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.example.trabajopractico3.ui.home.HomeViewModel;
import com.example.trabajopractico3.Model.Producto;

import java.util.ArrayList;

public class BusquedaViewModel extends ViewModel {
    public MutableLiveData<Producto> productoMutableLiveData;
    private MutableLiveData<String> mensaje = new MutableLiveData<>();

    public BusquedaViewModel() {
        productoMutableLiveData = new MutableLiveData<>();
    }

    public MutableLiveData<String> getMensaje() {
        return mensaje;
    }

    public void setMensaje(MutableLiveData<String> mensaje) {
        this.mensaje = mensaje;
    }

    public MutableLiveData<Producto> getProductoMutableLiveData() {
        if (productoMutableLiveData == null) {
            productoMutableLiveData = new MutableLiveData<>();
        }
        return productoMutableLiveData;
    }
    public void verificar (Bundle bundle){
        if (bundle==null){
            mensaje.setValue("El campo no puede estar vacio");
            return;
        }
        if (bundle.isEmpty()){
            mensaje.setValue("El campo no puede estar vacio");
            return;
        }

    }


}
