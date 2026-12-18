package org.example.model;

public class Mascota {


    public class gato       {


package org.example.model;

        public abstract class Mascota {

            // Atributos
            private long id;
            private String codigo;
            private String nombre;

            // Constructor
            public Mascota(long id, String codigo, String nombre) {
                this.id = id;
                this.codigo = codigo;
                this.nombre = nombre;
            }

            // Getters
            public long getId() {
                return id;
            }

            public String getCodigo() {
                return codigo;
            }

            public String getNombre() {
                return nombre;
            }

            // Método abstracto
            public abstract String getTipo();
        }
