package com.physicslab.util;

import java.util.concurrent.atomic.AtomicLong;

public class IdGenerator {

    private static final AtomicLong COUNTER = new AtomicLong(1);

    public static Long nextId() {
        return COUNTER.getAndIncrement();
    }
}