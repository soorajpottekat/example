package com.sc.util;

import com.sc.util.cache.CacheException;
import com.sc.util.cache.CacheImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.function.Function;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

class CacheImplTest {

    private CacheImpl<String, Integer> cache;


    @BeforeEach
    void setUp() {
        cache = new CacheImpl();
        Function<String, Integer> valFun = String::length;
        cache.setValueFunction(valFun);
    }


    @Test
    void testNullKey() {
        CacheException cacheException = assertThrows(CacheException.class, () -> cache.get(null));
        assertEquals("Invalid cache key : null", cacheException.getMessage());
    }

    @Test
    void testNotInQueueCallOnlyOnce() {
        Function mock = mock(Function.class);
        when(mock.apply("test")).thenReturn(Integer.valueOf(4));
        cache.setValueFunction(mock);
        cache.get("test");
        cache.get("test");
        cache.get("test");
        cache.get("test");
        verify(mock, times(1)).apply("test");
    }

    @Test
    void computeAndInQueueCalledReturnSameAnswer() {
        String key = "Test String";
        // from compute call
        Integer result = cache.get(key);
        assertEquals(key.length(), result);
        // From cache
        result = cache.get(key);
        assertEquals(key.length(), result);
    }

    @Test
    void testIfTheValFunctionIsNull() {
        cache.setValueFunction(null);
        CacheException cacheException = assertThrows(CacheException.class, () -> cache.get("test"));
        assertEquals("The value function is not set", cacheException.getMessage());
    }
}