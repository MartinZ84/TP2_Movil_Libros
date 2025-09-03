package com.tp2_MovilLibros;

import android.app.Application;
import android.content.Intent;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;

import com.tp2_MovilLibros.Modelo.Libro;

import java.util.Arrays;
import java.util.List;

public class MainActivityViewModel extends AndroidViewModel {


    private List<Libro> listaLibros = Arrays.asList(
            new Libro("Despierta","1234","Anthony De Melo", "Mundo", "Es un super libro", "Autoayuda", 2010, 100),
            new Libro("El dia que Nietsche lloró","5678","Louis Vilton", "Campana", "alta historia", "Drama", 2005, 302),
            new Libro("Un Mundo Feliz","9123","Aldous Houxley", "Banana", "Una critica al mundo moderno", "Ciencia ficción", 2013, 235));

    //private MutableLiveData<Libro> mutableLibro = new MutableLiveData<>();
    private MutableLiveData<String> mutableMensaje = new MutableLiveData<>();

    public MainActivityViewModel(@NonNull Application application) {
        super(application);
    }

    public void buscarLibro(String titulo){
        boolean encontrado = false;
        for (Libro libro : listaLibros)
        {
            if (libro.getTitulo().equalsIgnoreCase(titulo))  {
                //mutableLibro.setValue(libro);
                Intent intentLibro = new Intent(getApplication(),LibroActivity.class);
                intentLibro.putExtra("Libro", libro);
                intentLibro.setFlags(intentLibro.FLAG_ACTIVITY_NEW_TASK);
                getApplication().startActivity(intentLibro);
                encontrado = true;
                break; // salimos del loop
            }
            if (!encontrado) {
                mutableMensaje.setValue("No se encontró el libro con el título solicitado.");
            }


        }
    }
   // public MutableLiveData<Libro> getMutableLibro(){
   //     if (mutableLibro==null)
   //         mutableLibro = new MutableLiveData<>();
   //     return mutableLibro;
   // }

    public MutableLiveData<String> getMutableMensaje(){
        if (mutableMensaje==null)
            mutableMensaje = new MutableLiveData<>();
        return mutableMensaje;
    }

}
