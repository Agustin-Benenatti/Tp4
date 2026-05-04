package com.ab.tp4.ui.listar;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.ab.tp4.adapter.ProductoAdapter;
import com.ab.tp4.databinding.FragmentListarBinding;

import java.util.ArrayList;

public class ListarFragment extends Fragment {
    private FragmentListarBinding binding;
    private ListarViewModel vm;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {


        binding = FragmentListarBinding.inflate(inflater, container, false);
        vm = new ViewModelProvider(this).get(ListarViewModel.class);

        binding.rvProductos.setLayoutManager(new LinearLayoutManager(getContext()));

        ProductoAdapter adapter = new ProductoAdapter(new ArrayList<>());
        binding.rvProductos.setAdapter(adapter);

        vm.getProductoLiveData().observe(getViewLifecycleOwner(),lista ->{
            adapter.updateLista(lista);

        });
        vm.listadoOrdenado();

        return binding.getRoot();

    }
}
