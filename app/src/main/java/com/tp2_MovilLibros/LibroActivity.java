package com.tp2_MovilLibros;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;

import com.tp2_MovilLibros.Modelo.Libro;
import com.tp2_MovilLibros.databinding.ActivityLibroBinding;

public class LibroActivity extends AppCompatActivity {

    private ActivityLibroBinding bindingLibro;

    private LibroActivityViewModel lvm;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        bindingLibro = ActivityLibroBinding.inflate(getLayoutInflater());
        lvm = ViewModelProvider.AndroidViewModelFactory.getInstance(getApplication()).create(LibroActivityViewModel.class);
        setContentView(bindingLibro.getRoot());

        lvm.getLibroMutable().observe(this, new Observer<Libro>() {
            @Override
            public void onChanged(Libro libro) {
                //pasar los atributos a la vista
                bindingLibro.tvTitulo.setText(libro.getTitulo());
                bindingLibro.tvEtiqueta.setText(libro.getEtiqueta());
                bindingLibro.tvAutor.setText(libro.getAutor());
                bindingLibro.tvAnio.setText(String.valueOf(libro.getAnio()));
                bindingLibro.tvPaginas.setText(String.valueOf(libro.getPaginas()));
                bindingLibro.tvDescripcion.setText(libro.getDescripcion());
                bindingLibro.tvEditorialISBN.setText("Editorial: " + libro.getEditorial() + "   -   ISBN: " + libro.getISNB() + ".");
            }
        });

        lvm.LeerLibro(getIntent());
    }
}