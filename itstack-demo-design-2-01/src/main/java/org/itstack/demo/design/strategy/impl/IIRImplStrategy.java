package org.itstack.demo.design.strategy.impl;

import org.itstack.demo.design.matter.IIR;
import org.itstack.demo.design.strategy.RedisStrategy;

import java.util.concurrent.TimeUnit;

public class IIRImplStrategy implements RedisStrategy {
    private IIR iir = new IIR();

    @Override
    public String get(String key) {
        return iir.get(key);
    }

    @Override
    public void set(String key, String value) {
        iir.set(key, value);
    }

    @Override
    public void set(String key, String value, long timeout, TimeUnit timeUnit) {
        iir.setExpire(key, value, timeout, timeUnit);
    }

    @Override
    public void del(String key) {
        iir.del(key);
    }
}