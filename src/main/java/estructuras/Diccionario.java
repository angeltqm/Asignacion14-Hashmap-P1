package estructuras;

import java.util.LinkedList;

/**
 *
 * @author angel
 */
public interface Diccionario<K, V> {

    void put(K key, V value);

    V get(K key);

    V remove(K key);

    boolean containsKey(K key);

    int size();
}
