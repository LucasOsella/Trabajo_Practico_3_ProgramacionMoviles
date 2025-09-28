package com.example.trabajopractico3.ui.gallery;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.trabajopractico3.Model.Producto;
import com.example.trabajopractico3.R;

import java.util.ArrayList;

public class ProductoAdapter extends RecyclerView.Adapter<ProductoAdapter.ViewHolder> {

    private ArrayList<Producto> lista;
    private Context context;
    private LayoutInflater layoutInflater;

    public ProductoAdapter(ArrayList<Producto> lista, LayoutInflater layoutInflater, Context context) {
        this.lista = lista;
        this.context= context;
        this.layoutInflater = layoutInflater;
    }

    public void setLista(ArrayList<Producto> nuevaLista) {
        this.lista = nuevaLista;
        notifyDataSetChanged();
    }


    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.producto_adapter_item, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Producto producto = lista.get(position);
        holder.codigo.setText(producto.getCodigo());
        holder.descripcion.setText(producto.getDescripcion());
        holder.precio.setText(String.valueOf(producto.getPrecio()));
    }

    @Override
    public int getItemCount() {
        return lista.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView codigo, descripcion, precio;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            codigo = itemView.findViewById(R.id.tvCodigoItem);
            descripcion = itemView.findViewById(R.id.tvDescripItem);
            precio = itemView.findViewById(R.id.tvPrecioItem);
        }
    }
}
