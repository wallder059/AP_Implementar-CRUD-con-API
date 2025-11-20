package com.example.ap_apiconexion_1811;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class ProductAdapter extends RecyclerView.Adapter<ProductAdapter.ViewHolder> {
    private List<Producto> productos;

    public ProductAdapter(List<Producto> productos) {
        this.productos = productos;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_producto, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Producto p = productos.get(position);
        holder.txtProducto.setText(p.getProducto1());
        holder.txtPrecio.setText(String.format("$%.2f", p.getPrecio()));
        holder.txtCategoria.setText(p.getCategoria());
        holder.txtUnidad.setText(p.getUnidadMedida());
        holder.txtEmpresa.setText(String.valueOf(p.getIdEmpresa()));
    }

    @Override
    public int getItemCount() {
        return productos.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtProducto, txtPrecio, txtCategoria, txtUnidad, txtEmpresa;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            txtProducto = itemView.findViewById(R.id.txtProducto);
            txtPrecio = itemView.findViewById(R.id.txtPrecio);
            txtCategoria = itemView.findViewById(R.id.txtCategoria);
            txtUnidad = itemView.findViewById(R.id.txtUnidad);
            txtEmpresa = itemView.findViewById(R.id.txtEmpresa);
        }
    }
}
