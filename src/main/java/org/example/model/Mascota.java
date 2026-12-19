
package org.example.model;

public abstract class Mascota {

    private long id;
    private String codigo;
    private String nombre;

        public Mascota(long id, String codigo, String nombre) {
            if (codigo == null || codigo.isBlank()) {
                throw new IllegalArgumentException("El código es obligatorio");
            }
            if (nombre == null || nombre.isBlank()) {
                throw new IllegalArgumentException("El nombre es obligatorio");
            }
            this.id = id;
            this.codigo = codigo;
            this.nombre = nombre;
        }

    public long getId() {
        return id;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public abstract String getTipo();
}
