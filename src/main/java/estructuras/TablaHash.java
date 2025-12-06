package estructuras;

import java.util.LinkedList;
import java.util.List;
import java.util.ArrayList;

/**
 * Implementacion de tabla hash con encadenamiento separado . Soporta tipos
 * genericos y redimensionamiento dinamico .
 *
 * El factor de carga maximo es 0.75 , tras lo cual se duplica la capacidad
 * automaticamente .
 *
 * @param <K> Tipo de las claves
 * @param <V> Tipo de los valores
 * @author Angel
 * @version 1.0
 */
public class TablaHash<K, V> implements Diccionario<K, V> {

    //Clase interna: Almacena un par clase-valor
    private class Nodo {

        K key;
        V value;

        public Nodo(K key, V value) {
            this.key = key;
            this.value = value;
        }
    }

    // Atributos principales
    private LinkedList<Nodo>[] tabla; // Arreglo de listas (buckets)
    private int size;                 // Cantidad de elementos almacenados (N)
    private int capacidad;            // Tamaño del arreglo (M)
    private static final double FACTOR_CARGA_MAX = 0.75;

    /**
     * Constructor por defecto Inicializa la tabla con capacidad 11 (número
     * primo)
     */
    @SuppressWarnings("unchecked")
    public TablaHash() {
        this.capacidad = 11;
        this.tabla = new LinkedList[capacidad];
        this.size = 0;

        // IMPORTANTE: Inicializar cada posición del arreglo
        for (int i = 0; i < capacidad; i++) {
            tabla[i] = new LinkedList<>();
        }
    }

    // Operaciones basicas
    /**
     * Calcula el índice en el arreglo para una clave dada. Maneja correctamente
     * valores negativos del hashCode.
     *
     * @param key La clave a hashear
     * @return Indice valido en el rango
     */
    private int hash(K key) {
        // Operación AND bit a bit para eliminar el signo negativo
        return (key.hashCode() & 0x7fffffff) % capacidad;
    }

    /**
     * Método put(K key, V value) Calcula indice usando hash Obtener la lista en
     * tabla Recorrer la lista buscando si key ya existe incrementar size ++
     * Verificar factor de carga
     */
    @Override
    public void put(K key, V value) {
        int indice = hash(key);
        LinkedList<Nodo> lista = tabla[indice];

        // Recorrer la lista buscando si key ya existe
        for (Nodo nodo : lista) {
            if (nodo.key.equals(key)) {
                nodo.value = value; // Actualiza valor existente
                return;             // Terminar
            }
        }

        // Si no existe crear new Nodo y agregarlo
        lista.add(new Nodo(key, value));
        size++;

        // Verificar factor de carga: Si size / capacidad >= 0.75 -> resize()
        // Hacer cast a double para que la división sea decimal
        if ((double) size / capacidad >= FACTOR_CARGA_MAX) {
            resize();
        }
    }

    /**
     * Método get(K key) Calcular indice = hash(key) Recorrer tabla Si encuentra
     * nodo con nodo.key.equals(key), retornar nodo.value Si termina el
     * recorrido sin encontrar, retornar null
     */
    @Override
    public V get(K key) {
        int indice = hash(key);
        LinkedList<Nodo> lista = tabla[indice];

        for (Nodo nodo : lista) {
            if (nodo.key.equals(key)) {
                return nodo.value;
            }
        }
        return null;
    }

    /**
     * Método remove(K key) Calcular indice Recorrer la lista usando un iterador
     * Al encontrar la clave, guardar el valor, eliminar el nodo, decrementar
     * size--, retornar el valor Si no se encuentra, retornar null.
     */
    @Override
    public V remove(K key) {
        int indice = hash(key);
        LinkedList<Nodo> lista = tabla[indice];

        for (int i = 0; i < lista.size(); i++) {
            Nodo nodo = lista.get(i);
            if (nodo.key.equals(key)) {
                V valorEliminado = nodo.value;
                lista.remove(i);
                size--;
                return valorEliminado;
            }
        }
        return null;
    }

    /**
     * Verifica si una clave existe en la tabla
     *
     * @param key La clave a verificar
     * @return true si existe, false en caso contrario
     */
    @Override
    public boolean containsKey(K key) {
        return get(key) != null;
    }

    /**
     * Retorna la cantidad de elementos almacenados
     *
     * @return El tamaño actual de la tabla
     */
    @Override
    public int size() {
        return size;
    }

    // Implementacion del metodo resize
    /**
     * Redimensiona la tabla hash cuando el factor de carga supera el umbral.
     * Duplica la capacidad y reubica todos los elementos (rehashing).
     */
    @SuppressWarnings("unchecked")
    private void resize() {
        LinkedList<Nodo>[] tablaVieja = tabla;
        capacidad = capacidad * 2;
        tabla = new LinkedList[capacidad];

        // Inicializar cada posicion del nuevo arreglo
        for (int i = 0; i < capacidad; i++) {
            tabla[i] = new LinkedList<>();
        }

        // Reinsertar todos los elementos
        size = 0; //Sera incrementado por put()

        for (LinkedList<Nodo> bucket : tablaVieja) {
            for (Nodo nodo : bucket) {
                put(nodo.key, nodo.value); //Recalcula indices automaticamente
            }
        }
    }
    /**
     * Necesario para iterar sobre las redes en la tabla de ruteo
     * @return una lista con todas las claves almacenadas
     */
    public List<K> keySet(){
        List<K> claves = new ArrayList<>();
        for (LinkedList<Nodo> bucket : tabla){
            for (Nodo nodo : bucket){
                claves.add(nodo.key);
            }
        }
        return claves;
    }
}
