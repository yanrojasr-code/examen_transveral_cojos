package org.example.model;
import org.example.interfaces.Seguimiento;

import  java.math.BigDecimal;
public class Perro extends Mascota implements Seguimiento  {
    private BigDecimal pesoKg;

    //contructor
    public Perro(long id, String codigo, String nombre, BigDecimal pesoKg) {
        super(id, codigo, nombre);
        setPesoKg(pesoKg);
    }
    //getter
    public BigDecimal getPesoKg() {
        return pesoKg;
    }
    //Seter

    public void setPesoKg(BigDecimal pesoKg) {
       if (pesoKg == null || pesoKg.compareTo(BigDecimal.ZERO) <= 0){
           throw new IllegalArgumentException("El peso debe ser positivo");
       }
       this.pesoKg = pesoKg;
    }

    @Override
    public String toString() {
        return "Perro" +
                "| codigo: " + getCodigo() +
                "| nombre: " + getNombre()+
                "| peso: " + getPesoKg() + "kg";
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
        return obtenerDiasSeguimiento() + " dias";
    }
}
