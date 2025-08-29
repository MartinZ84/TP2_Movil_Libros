package com.tp2_MovilLibros.Modelo;


import java.io.Serializable;

public class Libro implements Serializable {
        private String titulo;
        private String ISNB;
        private String autor;
        private String editorial;
        private String descripcion;
        private String etiqueta;
        private int anio;
        private int paginas;

        public Libro(String titulo, String ISNB, String autor, String editorial, String descripcion, String etiqueta, int anio, int paginas) {
            this.titulo = titulo;
            this.ISNB = ISNB;
            this.autor = autor;
            this.editorial = editorial;
            this.descripcion = descripcion;
            this.etiqueta = etiqueta;
            this.anio = anio;
            this.paginas = paginas;
        }

        public int getPaginas() {
            return paginas;
        }

        public int getAnio() {
            return anio;
        }

        public String getEtiqueta() {
            return etiqueta;
        }

        public String getDescripcion() {
            return descripcion;
        }

        public String getEditorial() {
            return editorial;
        }

        public String getAutor() {
            return autor;
        }

        public String getISNB() {
            return ISNB;
        }

        public String getTitulo() {
            return titulo;
        }

        public void setTitulo(String titulo) {
            this.titulo = titulo;
        }

        public void setISNB(String ISNB) {
            this.ISNB = ISNB;
        }

        public void setAutor(String autor) {
            this.autor = autor;
        }

        public void setEditorial(String editorial) {
            this.editorial = editorial;
        }

        public void setDescripcion(String descripcion) {
            this.descripcion = descripcion;
        }

        public void setEtiqueta(String etiqueta) {
            this.etiqueta = etiqueta;
        }

        public void setAnio(int anio) {
            this.anio = anio;
        }

        public void setPaginas(int paginas) {
            this.paginas = paginas;
        }
    }
