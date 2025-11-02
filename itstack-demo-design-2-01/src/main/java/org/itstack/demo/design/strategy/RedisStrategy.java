package org.itstack.demo.design.strategy;

import java.util.concurrent.TimeUnit;

public interface RedisStrategy {
    String get(String key);
    void set(String key, String value);
    void set(String key, String value, long timeout, TimeUnit timeUnit);
    void del(String key);
}