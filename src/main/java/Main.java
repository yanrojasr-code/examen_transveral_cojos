import org.example.model.Mascota;
import org.example.model.Perro;
import org.example.model.Gato;
import java.math.BigDecimal;
import java.util.ArrayList;
public class Main {
    public static void main(String[] args) {
        ArrayList<Mascota> mascotas = new ArrayList<>();

        Perro perro = new Perro( 1,"P001", "Thomas", new BigDecimal("12.5"));

        Gato gato = new  Gato( 2,"G001","Sakura", new BigDecimal("4.2"));

        mascotas.add(perro);
        mascotas.add(gato);



        for (Mascota mascota: mascotas) {
            System.out.println(mascota);
            System.out.println("Tipo:" +mascota.getTipo());
            if (mascota instanceof org.example.interfaces.Seguimiento){
                org.example.interfaces.Seguimiento seguimiento = (org.example.interfaces.Seguimiento) mascota;
                System.out.println("Seguimiento: " + seguimiento.mostrarResultado());

            }
            System.out.println("---------");
        }
        Mascota encontrada = buscarPorCodigo( mascotas, "P001", "Perro");

        if (encontrada != null) {
            System.out.println("Mascota encontrada: " + encontrada);
        } else {
            System.out.println("Mascota no encontrada");
        }
        Mascota resultado = buscarPorCodigo(mascotas, "G001", "Gato");

        if (resultado != null) {
            System.out.println("Resultado de búsqueda: " + resultado);
        } else {
            System.out.println("Mascota no encontrada");
        }
    }

    public static Mascota buscarPorCodigo(ArrayList<Mascota> mascotas, String codigo, String tipo) {

        for (Mascota mascota : mascotas) {

            if (mascota.getCodigo().equalsIgnoreCase(codigo)
                     && mascota.getTipo().equalsIgnoreCase(tipo)) {
                return mascota;

            }
        }

        return null;
    }
}
