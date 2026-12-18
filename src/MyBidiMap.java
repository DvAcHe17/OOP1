public interface MyBidiMap<K, V> extends MyMap<K, V> {

    K getKey(V value);

    boolean containsValue(V value);

    K removeByValue(V value);

    // Обе стороны меняют одни и те же данные
    MyBidiMap<V, K> inverse();
}
