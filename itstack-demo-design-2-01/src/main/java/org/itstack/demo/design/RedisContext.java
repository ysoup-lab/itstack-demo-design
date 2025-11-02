package org.itstack.demo.design;

import org.itstack.demo.design.strategy.RedisStrategy;

import java.util.concurrent.TimeUnit;

public class RedisContext {
    private RedisStrategy redisStrategy;

    public RedisContext(RedisStrategy redisStrategy) {
        this.redisStrategy = redisStrategy;
    }

    public String get(String key) {
        return redisStrategy.get(key);
    }

    public void set(String key, String value) {
        redisStrategy.set(key, value);
    }

    public void set(String key, String value, long timeout, TimeUnit timeUnit) {
        redisStrategy.set(key, value, timeout, timeUnit);
    }

    public void del(String key) {
        redisStrategy.del(key);
    }
}