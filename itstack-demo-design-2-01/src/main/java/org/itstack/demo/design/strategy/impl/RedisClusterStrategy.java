package org.itstack.demo.design.strategy.impl;

import org.itstack.demo.design.matter.RedisCluster;
import org.itstack.demo.design.strategy.RedisStrategy;

import java.util.concurrent.TimeUnit;

public class RedisClusterStrategy implements RedisStrategy {
    private RedisCluster redisCluster = new RedisCluster();

    @Override
    public String get(String key) {
        return redisCluster.get(key);
    }

    @Override
    public void set(String key, String value) {
        redisCluster.set(key, value);
    }

    @Override
    public void set(String key, String value, long timeout, TimeUnit timeUnit) {
        redisCluster.set(key, value, timeout, timeUnit);
    }

    @Override
    public void del(String key) {
        redisCluster.del(key);
    }
}