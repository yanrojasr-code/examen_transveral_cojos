package org.example.model;
import org.example.interfaces.Seguimiento;

import java.math.BigDecimal;
public class Gato extends Mascota implements Seguimiento {
    private BigDecimal pesoKg;

    public Gato(long id, String codigo, String nombre, BigDecimal pesoKg) {
        super(id, codigo, nombre);
        setPesoKg(pesoKg);
    }
    public BigDecimal getPesoKg() {
        return pesoKg;
    }
    public void setPesoKg(BigDecimal pesoKg){
        if (pesoKg == null || pesoKg.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("El peso debe ser positivo");
        }
        this.pesoKg = pesoKg;
    }

    @Override
    public String toString() {
        return "Gato" +
                " | codigo: " + getCodigo() +
                " | nombre: " + getNombre() +
                " | peso: "  + getPesoKg() + "kg";
    }

    @Override
    public String getTipo() {
        return   "Gato";
    }

    @Override
    public int obtenerDiasSeguimiento() {
        return 14;
    }

    @Override
    public String mostrarResultado() {
        return obtenerDiasSeguimiento() + " dias";
    }
}
