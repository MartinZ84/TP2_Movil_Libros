package com.tp2_MovilLibros;

import android.app.Application;
import android.content.Intent;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.tp2_MovilLibros.Modelo.Libro;

public class LibroActivityViewModel extends AndroidViewModel {

    private MutableLiveData<Libro> libroMutable;
    public LibroActivityViewModel(@NonNull Application application) {
        super(application);
    }

    public LiveData<Libro> getLibroMutable() {
        if(libroMutable == null){
            libroMutable = new MutableLiveData<>();
        }
        return libroMutable;
    }

    //Recuperar libro
    public void LeerLibro(Intent libroIntent){
        Libro libRecuperado = (Libro)libroIntent.getSerializableExtra("Libro");
        libroMutable.setValue(libRecuperado);
    }
}
