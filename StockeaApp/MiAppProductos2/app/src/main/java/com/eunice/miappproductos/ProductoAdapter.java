package com.eunice.miappproductos;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class ProductoAdapter extends RecyclerView.Adapter<ProductoAdapter.ViewHolder> {

    private List<Producto> productos;

    public ProductoAdapter(List<Producto> productos) {
        this.productos = productos;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvNombre, tvDetalles;
        Button btnEditar, btnEliminar;

        public ViewHolder(View itemView) {
            super(itemView);
            tvNombre = itemView.findViewById(R.id.tvNombre);
            tvDetalles = itemView.findViewById(R.id.tvDetalles);
            btnEditar = itemView.findViewById(R.id.btnEditar);
            btnEliminar = itemView.findViewById(R.id.btnEliminar);
        }
    }

    @NonNull
    @Override
    public ProductoAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_producto, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ProductoAdapter.ViewHolder holder, int position) {
        Producto p = productos.get(position);

        holder.tvNombre.setText(p.nombre + " (" + p.codigo + ")");
        holder.tvDetalles.setText("Categoría: " + p.categoria + "\nCantidad: " + p.cantidad +
                "\nPrecio: $" + p.precio + "\nProveedor: " + p.proveedor +
                "\nDescripción: " + p.descripcion + "\nFecha: " + p.fecha);

        holder.btnEditar.setOnClickListener(v -> {
            Intent intent = new Intent(v.getContext(), EditarProductoActivity.class);
            intent.putExtra("id", p.id);
            intent.putExtra("nombre", p.nombre);
            intent.putExtra("codigo", p.codigo);
            intent.putExtra("categoria", p.categoria);
            intent.putExtra("cantidad", p.cantidad);
            intent.putExtra("precio", p.precio);
            intent.putExtra("proveedor", p.proveedor);
            intent.putExtra("descripcion", p.descripcion);
            intent.putExtra("fecha", p.fecha);
            v.getContext().startActivity(intent);
        });

        holder.btnEliminar.setOnClickListener(v -> {
            productos.remove(position);
            notifyItemRemoved(position);
            notifyItemRangeChanged(position, productos.size());
        });
    }

    @Override
    public int getItemCount() {
        return productos.size();
    }
}
