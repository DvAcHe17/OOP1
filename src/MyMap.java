import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.function.BiConsumer;

public interface MyMap<K, V> {

    interface Entry<K, V> {
        K getKey();
        V getValue();
    }

    V put(K key, V value);

    V get(K key);

    V remove(K key);

    boolean containsKey(K key);

    int size();

    boolean isEmpty();

    void clear();

    // Снимок ключей в порядке обхода
    List<K> keys();

    // Значения идут в том же порядке
    List<V> values();

    // Изменения в обработчике не влияют на текущий обход
    default void forEach(BiConsumer<? super K, ? super V> action) {
        Objects.requireNonNull(action);
        Iterator<V> values = values().iterator();
        for (K key : keys()) {
            action.accept(key, values.next());
        }
    }
}
