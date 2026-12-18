package org.example.model;
import org.example.interfaces.Seguimiento;

import java.math.BigDecimal;
public class Gato extends Mascota implements Seguimiento {
    private BigDecimal pesoKg;

    public Gato(long id, String codigo, String nombre, BigDecimal pesoKg) {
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
    public String toString() {
        return "Gato" +
                "pesoKg=" + pesoKg +
                '}';
    }

    @Override
    public String getTipo() {
        return "dias ";
    }

    @Override
    public int obtenerDiasSeguimiento() {
        return 14;
    }

    @Override
    public String mostrarResultado() {
        return "";
    }
}
