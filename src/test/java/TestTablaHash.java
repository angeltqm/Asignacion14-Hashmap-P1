
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author angel
 */
import estructuras.TablaHash;

public class TestTablaHash {

    public static void main(String[] args) {
        TablaHash<String, Integer> mapa = new TablaHash<>();

        System.out.println("--- Prueba de Insercion ---");
        mapa.put("manzana", 5);
        mapa.put("pera", 3);
        mapa.put("uva", 12);

        System.out.println("Valor de manzana: " + mapa.get("manzana")); // Deberia ser 5
        System.out.println("Tamaño actual: " + mapa.size()); // Deberia ser 3

        System.out.println("\n--- Prueba de Actualización ---");
        mapa.put("manzana", 10);
        System.out.println("Nuevo valor de manzana: " + mapa.get("manzana")); // Deberia ser 10
        System.out.println("Tamaño después de update (debe ser igual): " + mapa.size());

        System.out.println("\n--- Prueba de Eliminación ---");
        Integer eliminado = mapa.remove("pera");
        System.out.println("Valor eliminado: " + eliminado); // 3
        System.out.println("¿Existe pera?: " + mapa.containsKey("pera")); // false

        System.out.println("\n--- Prueba de Resize Automático ---");
        // La capacidad inicial es 11. El umbral es 11 * 0.75 = 8.25.
        // Al insertar el elemento #9, se dispara el resize.

        // Reiniciamos tabla para prueba limpia
        mapa = new TablaHash<>();

        System.out.println("Insertando 9 elementos...");
        for (int i = 1; i <= 9; i++) {
            mapa.put("Clave" + i, i);
            System.out.println("Insertado Clave" + i + ". Size: " + mapa.size());
        }
        // Internamente, al llegar a 9 elementos, la capacidad deberia haberse duplicado a 22.

        System.out.println("Verificando consistencia post-resize:");
        System.out.println("Valor de Clave1: " + mapa.get("Clave1")); // Deberia seguir existiendo
        System.out.println("Valor de Clave9: " + mapa.get("Clave9"));
    }
}
