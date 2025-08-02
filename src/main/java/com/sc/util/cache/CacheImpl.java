package com.sc.util.cache;

import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;

public class CacheImpl<K, V> implements Cache<K, V> {

    private Function<K, V> valueFunction;
    private ConcurrentHashMap<K, V> store;

    public CacheImpl() {
        this.store = new ConcurrentHashMap<K, V>();
    }

    @Override
    public V get(K key) {
        try {
            return store.computeIfAbsent(key, valueFunction);
        } catch (Exception ex) {
            // To do throw and exception or gracefully exit with logs
            // preferred choice is failfast and through exception.
            if (valueFunction == null)
                throw new CacheException("The value function is not set");
            throw new CacheException("Invalid cache key : " + key, ex);
        }
    }

    public void setValueFunction(final Function<K, V> valueFunction) {
        this.valueFunction = valueFunction;
    }
}
