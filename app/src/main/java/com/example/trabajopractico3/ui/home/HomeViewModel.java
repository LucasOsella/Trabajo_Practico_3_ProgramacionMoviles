package com.example.trabajopractico3.ui.home;

import static java.security.AccessController.getContext;

import android.app.Application;
import android.util.Log;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.trabajopractico3.Model.Producto;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class HomeViewModel extends AndroidViewModel {

    public static ArrayList<Producto> listaProductos = new ArrayList<>();
    private MutableLiveData<String> mensaje = new MutableLiveData<>();
    public HomeViewModel(@NonNull Application application) {
        super(application);
    }

    public MutableLiveData<String> getMensaje() {
        return mensaje;
    }

    public void setMensaje(MutableLiveData<String> mensaje) {
        this.mensaje = mensaje;
    }

    public void cargar(String codigo, String descripcion, String precio) {
        if (codigo.trim().isEmpty() || descripcion.trim().isEmpty() || precio.trim().isEmpty()) {
            mensaje.setValue("Error: Todos los campos son obligatorios.");
            return;
        }
        for (Producto p : listaProductos) {
            if (p.getCodigo().trim().equalsIgnoreCase(codigo.trim())) {
                mensaje.setValue("Error: El código ya existe.");
                return;
            }
        }

        try {
            double precioDouble = Double.parseDouble(precio);
            Producto producto = new Producto(codigo.trim(), descripcion.trim(), precioDouble);
            listaProductos.add(producto);
            mensaje.setValue("Producto agregado correctamente.");
        } catch (NumberFormatException e) {
            mensaje.setValue("Error: Precio inválido.");
        }
    }


    public static ArrayList<Producto> getListaProductos() {

        return listaProductos;
    }
}
