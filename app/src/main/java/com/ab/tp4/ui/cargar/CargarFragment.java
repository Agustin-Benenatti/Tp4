package com.ab.tp4.ui.cargar;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.ab.tp4.databinding.FragmentCargarBinding;
import com.ab.tp4.model.Producto;

import java.math.BigDecimal;

public class CargarFragment extends Fragment {
    private FragmentCargarBinding binding;
    private CargarViewModel vm;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentCargarBinding.inflate(inflater, container,false);
        vm = new ViewModelProvider(this).get(CargarViewModel.class);

        vm.getToast().observe(getViewLifecycleOwner(),msj ->{
            Toast.makeText(getContext(),msj, Toast.LENGTH_SHORT).show();
            if(msj.contains("éxito")){
                LimpiarCampos();
            }
        });

        binding.btnGuardar.setOnClickListener(v ->{
            String codigo = binding.etCodigo.getText().toString();
            String descripcion = binding.etDescripcion.getText().toString();
            String precioStr = binding.etPrecio.getText().toString();
            BigDecimal precio = precioStr.isEmpty() ? BigDecimal.ZERO : new BigDecimal(precioStr);

            vm.cargar(new Producto(
                    codigo,
                    descripcion,
                    precio
            ));

        });
        return binding.getRoot();
    }

    //Metodo para limpiar los campos luego de crear un producto
    private void LimpiarCampos(){
        binding.etCodigo.setText("");
        binding.etDescripcion.setText("");
        binding.etPrecio.setText("");
    }
}
