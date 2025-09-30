package com.example.trabajopractico3.ui.busqueda;

import android.os.Bundle;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.trabajopractico3.Model.Producto;
import com.example.trabajopractico3.ui.home.HomeViewModel;

import java.util.ArrayList;

public class DetalleProductoViewModel extends ViewModel {
    private MutableLiveData<Producto> mutableProducto;
    private MutableLiveData<String> mensaje = new MutableLiveData<>();

    public LiveData<Producto>getMutableProducto(){
        if (mutableProducto==null){
            mutableProducto=new MutableLiveData<>();
        }
        return mutableProducto;
    }
    public MutableLiveData<String> getMensaje() {
        return mensaje;
    }

    public void setMensaje(MutableLiveData<String> mensaje) {
        this.mensaje = mensaje;
    }

    public void buscarProducto(Bundle bundle) {
        String codigo = bundle.getString("codigo", ""); // el EditText lo pasa en el bundle
        if (codigo.trim().isEmpty()) {
            mensaje.setValue("Error: Todos los campos son obligatorios.");
            return;
        }

        ArrayList<Producto> lista = HomeViewModel.getListaProductos(); // lista compartida
        Producto encontrado = null;
        if (lista != null) {
            for (Producto p : lista) {
                if (p.getCodigo().equals(codigo)) {
                    encontrado = p;
                    break;
                }
            }
        }

        if (encontrado!=null){
            mutableProducto.setValue(encontrado);
        }else{
            mensaje.setValue("No se encontro el producto");
        }
    }

}