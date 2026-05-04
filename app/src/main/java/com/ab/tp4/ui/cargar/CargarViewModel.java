package com.ab.tp4.ui.cargar;

import android.app.Application;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.ab.tp4.MainActivity;
import com.ab.tp4.model.Producto;

import java.math.BigDecimal;

public class CargarViewModel extends AndroidViewModel {
    private final MutableLiveData<String> toastMessage = new MutableLiveData<>();
    public CargarViewModel(@NonNull Application application) {
        super(application);
    }

    public LiveData<String> getToast(){
        return toastMessage;
    }

    public void cargar(Producto producto){
        try {
            if (producto.getCodigo().isEmpty() || producto.getDescripcion().isEmpty()) {
                toastMessage.setValue("Error: No puede haber campos vacíos");
                return;
            }
            boolean existeCod = MainActivity.listaProductos.stream()
                    .anyMatch(p -> p.getCodigo().equalsIgnoreCase(producto.getCodigo()));

            if(existeCod){
                toastMessage.setValue("Ya existe un producto con ese codigo");
                return;
            }
            boolean existeDesc = MainActivity.listaProductos.stream()
                    .anyMatch(p ->p.getDescripcion().equalsIgnoreCase(producto.getDescripcion()));
            if(existeDesc) {
                toastMessage.setValue("Ya existe un producto con esa descripción");
                return;
            }
            if(producto.getPrecio() == null || producto.getPrecio().compareTo(BigDecimal.ZERO) <= 0){
                toastMessage.setValue("El precio tiene que ser superior a 0(cero)");
                return;
            }

            MainActivity.listaProductos.add(producto);
            toastMessage.setValue("Producto cargado con éxito");


        }catch (Exception e){
            Log.e("ViewModelProducto","error: "+e.getMessage());
        }
    }
}
