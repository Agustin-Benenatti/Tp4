package com.ab.tp4.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.ab.tp4.databinding.ItemProductoBinding;
import com.ab.tp4.model.Producto;
import java.util.List;

public class ProductoAdapter extends RecyclerView.Adapter<ProductoAdapter.ViewHolder> {

    private List<Producto> listaProductos;

    public ProductoAdapter(List<Producto> listaProductos) {
        this.listaProductos = listaProductos;
    }

    // Método para actualizar la lista cuando el ViewModel cambie los datos
    public void updateLista(List<Producto> nuevaLista) {
        this.listaProductos = nuevaLista;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Inflamos el layout del item usando View Binding
        ItemProductoBinding binding = ItemProductoBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false);
        return new ViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Producto producto = listaProductos.get(position);

        // Cargamos los datos en la vista
        holder.binding.tvItemCodigo.setText(producto.getCodigo());

        holder.binding.tvItemDescripcion.setText(producto.getDescripcion());

        // Formateamos el precio
        String precioFormateado = "$" + producto.getPrecio().toPlainString();
        holder.binding.tvItemPrecio.setText(precioFormateado);
    }

    @Override
    public int getItemCount() {
        return listaProductos.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        private final ItemProductoBinding binding;

        public ViewHolder(@NonNull ItemProductoBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}