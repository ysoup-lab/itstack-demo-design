package org.itstack.demo.design.cuisine.impl;

import org.itstack.demo.design.CacheService;
import org.itstack.demo.design.RedisContext;
import org.itstack.demo.design.strategy.RedisStrategy;
import org.itstack.demo.design.strategy.impl.EGMImplStrategy;
import org.itstack.demo.design.strategy.impl.IIRImplStrategy;
import org.itstack.demo.design.strategy.impl.RedisUtilsStrategy;
import org.itstack.demo.design.strategy.impl.RedisClusterStrategy;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

public class CacheServiceImpl implements CacheService {

    private static final Map<Integer, RedisStrategy> STRATEGY_MAP = new HashMap<>();

    static {
        STRATEGY_MAP.put(1, new EGMImplStrategy());
        STRATEGY_MAP.put(2, new IIRImplStrategy());
        STRATEGY_MAP.put(3, new RedisUtilsStrategy()); // 默认实现
        STRATEGY_MAP.put(4, new RedisClusterStrategy()); // Redis集群实现
    }

    @Override
    public String get(String key, int redisType) {
        RedisContext context = new RedisContext(STRATEGY_MAP.getOrDefault(redisType, STRATEGY_MAP.get(3)));
        return context.get(key);
    }

    @Override
    public void set(String key, String value, int redisType) {
        RedisContext context = new RedisContext(STRATEGY_MAP.getOrDefault(redisType, STRATEGY_MAP.get(3)));
        context.set(key, value);
    }

    @Override
    public void set(String key, String value, long timeout, TimeUnit timeUnit, int redisType) {
        RedisContext context = new RedisContext(STRATEGY_MAP.getOrDefault(redisType, STRATEGY_MAP.get(3)));
        context.set(key, value, timeout, timeUnit);
    }

    @Override
    public void del(String key, int redisType) {
        RedisContext context = new RedisContext(STRATEGY_MAP.getOrDefault(redisType, STRATEGY_MAP.get(3)));
        context.del(key);
    }
}
