package org.example.model;
import org.example.interfaces.Seguimiento;

import  java.math.BigDecimal;
public class Perro extends Mascota implements Seguimiento  {
    private BigDecimal pesoKg;
    public Perro(long id, String codigo, String nombre) {
        super(id, codigo, nombre);
        this.pesoKg = pesoKg;
    }
    public BigDecimal getPesoKg() {
        return pesoKg;
    }

    public void setPesoKg(BigDecimal pesoKg) {
        this.pesoKg = pesoKg;
    }

    @Override
    public String getTipo() {
        return "Perro";
    }


    @Override
    public int obtenerDiasSeguimiento() {
        return 7;
    }

    @Override
    public String mostrarResultado() {
        return "Dias";
    }
}
