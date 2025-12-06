package redes;

import estructuras.TablaHash;
import java.util.List;
import java.util.Collections;
import java.util.Comparator;

public class TablaRuteo {

    private TablaHash<String, Ruta> tabla;
    private int consultasExitosas;
    private int consultasFallidas;

    public TablaRuteo() {
        this.tabla = new TablaHash<>();
        this.consultasExitosas = 0;
        this.consultasFallidas = 0;
    }

    public void agregarRuta(Ruta ruta) {
        String clave = ruta.getRedDestino();

        if (tabla.containsKey(clave)) {
            Ruta rutaExistente = tabla.get(clave);
            if (ruta.getMetrica() < rutaExistente.getMetrica()) {
                tabla.put(clave, ruta);
                System.out.println("[UPDATE] Ruta mejorada: " + clave);
            }
        } else {
            tabla.put(clave, ruta);
            System.out.println("[ADD] Nueva ruta: " + clave);
        }
    }

    public Ruta buscarRuta(String ipDestino) {
        // Necesitas haber agregado el metodo keySet() en tu clase TablaHash
        // Si te marca error aqui, revisa el paso 1 de mi respuesta anterior
        List<String> redesConocidas = tabla.keySet();

        // Ordenar de más específico (prefijo largo) a menos específico
        redesConocidas.sort((a, b) -> Integer.compare(b.length(), a.length()));

        for (String redCidr : redesConocidas) {
            if (ipPerteneceARedSimplificado(ipDestino, redCidr)) {
                consultasExitosas++;
                return tabla.get(redCidr);
            }
        }

        // Buscar ruta por defecto (default gateway)
        if (tabla.containsKey("0.0.0.0/0")) {
            consultasExitosas++;
            return tabla.get("0.0.0.0/0");
        }

        consultasFallidas++;
        return null;
    }

    public boolean eliminarRuta(String redDestino) {
        if (tabla.containsKey(redDestino)) {
            tabla.remove(redDestino);
            System.out.println("[DELETE] Ruta eliminada: " + redDestino);
            return true;
        }
        return false;
    }

    private boolean ipPerteneceARedSimplificado(String ip, String redCidr) {
        // Ignoramos la ruta por defecto en el bucle principal
        if (redCidr.equals("0.0.0.0/0")) {
            return false;
        }

        // Separamos la IP de la máscara (ej: "192.168.1.0" de "/24")
        String prefijo = redCidr.split("/")[0];

        // Quitamos los .0 al final para obtener el prefijo puro
        // Ej: "192.168.1.0" -> "192.168.1."
        if (prefijo.endsWith(".0")) {
            prefijo = prefijo.substring(0, prefijo.lastIndexOf("."));
        }
        if (prefijo.endsWith(".0")) {
            prefijo = prefijo.substring(0, prefijo.lastIndexOf("."));
        }

        // Verificamos si la IP empieza con ese prefijo
        return ip.startsWith(prefijo);
    }

    public void imprimirEstadisticas() {
        System.out.println("========================================");
        System.out.println("ESTADISTICAS DE LA TABLA DE RUTEO:");
        System.out.println("- Total de rutas activas: " + tabla.size());
        System.out.println("- Consultas exitosas: " + consultasExitosas);
        System.out.println("- Consultas fallidas: " + consultasFallidas);
        if (consultasExitosas + consultasFallidas > 0) {
            double tasa = (double) consultasExitosas / (consultasExitosas + consultasFallidas) * 100;
            System.out.printf("- Tasa de exito: %.1f %% %n", tasa);
        }
        System.out.println("========================================");
    }
}
