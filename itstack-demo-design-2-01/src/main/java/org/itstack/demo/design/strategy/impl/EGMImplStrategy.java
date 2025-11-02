package org.itstack.demo.design.strategy.impl;

import org.itstack.demo.design.matter.EGM;
import org.itstack.demo.design.strategy.RedisStrategy;

import java.util.concurrent.TimeUnit;

public class EGMImplStrategy implements RedisStrategy {
    private EGM egm = new EGM();

    @Override
    public String get(String key) {
        return egm.gain(key);
    }

    @Override
    public void set(String key, String value) {
        egm.set(key, value);
    }

    @Override
    public void set(String key, String value, long timeout, TimeUnit timeUnit) {
        egm.setEx(key, value, timeout, timeUnit);
    }

    @Override
    public void del(String key) {
        egm.delete(key);
    }
}