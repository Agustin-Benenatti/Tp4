package com.ab.tp4.ui.listar;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;

import com.ab.tp4.MainActivity;
import com.ab.tp4.model.Producto;

import java.util.List;
import java.util.stream.Collectors;

public class ListarViewModel extends AndroidViewModel {
    private final MutableLiveData<List<Producto>> productoLiveData = new MutableLiveData<>();
    public ListarViewModel(@NonNull Application application) {
        super(application);
    }

    public MutableLiveData<List<Producto>> getProductoLiveData(){
        return productoLiveData;
    }

    public void listadoOrdenado (){
        List<Producto> ordenado = MainActivity.listaProductos.stream()
                .sorted((p1,p2)->p1.getDescripcion().compareToIgnoreCase(p2.getDescripcion()))
                .collect(Collectors.toList());

        productoLiveData.setValue(ordenado);
    }
}
