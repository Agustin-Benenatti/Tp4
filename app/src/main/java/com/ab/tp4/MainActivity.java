package com.ab.tp4;

import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.ab.tp4.databinding.ActivityMainBinding;
import com.ab.tp4.model.Producto;
import com.ab.tp4.ui.cargar.CargarFragment;
import com.ab.tp4.ui.listar.ListarFragment;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    // La lista estática que pide la consigna
    public static ArrayList<Producto> listaProductos = new ArrayList<>();

    private ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Configuración de View Binding
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

       binding.bottomNavigation.setOnItemSelectedListener( item ->{

           int idFragment = item.getItemId();

           if(idFragment == R.id.nav_cargar){
               reemplazarFragment(new CargarFragment());
               return true;
           }

           if(idFragment == R.id.nav_listar){
               reemplazarFragment(new ListarFragment());
               return true;
           }

           if(idFragment == R.id.nav_salir){
               mostrarDialogoSalida();
               return false;
           }

           return false;
       });
        if (savedInstanceState == null) {
            reemplazarFragment(new CargarFragment());
        }
    }
    private void reemplazarFragment(Fragment fragment) {
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.fragment_container, fragment)
                .commit();

        binding.vistaBienvenida.setVisibility(View.GONE);
    }

    private void mostrarDialogoSalida() {
        new AlertDialog.Builder(this)
                .setTitle("Cerrar Aplicación")
                .setMessage("¿Estás seguro que deseas salir?")
                .setCancelable(false)
                .setPositiveButton("Sí", (dialog, which) -> {
                    finish(); // Cierra la actividad actual
                })
                .setNegativeButton("No", (dialog, which) -> {
                    dialog.dismiss(); // Solo cierra el cartelito
                })
                .show();
    }
}