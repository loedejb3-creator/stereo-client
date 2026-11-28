package com.stereo.common;

import java.util.ArrayDeque;
import java.util.Deque;

public class CpsTracker {
    private final Deque<Long> left = new ArrayDeque<>();
    private final Deque<Long> right = new ArrayDeque<>();

    public void leftClick() {
        push(left);
    }

    public void rightClick() {
        push(right);
    }

    private void push(Deque<Long> q) {
        long now = System.currentTimeMillis();
        q.addLast(now);
        trim(q, now);
    }

    public int leftCps() {
        return size(left);
    }

    public int rightCps() {
        return size(right);
    }

    private int size(Deque<Long> q) {
        long now = System.currentTimeMillis();
        while (!q.isEmpty() && now - q.peekFirst() > 1000) q.removeFirst();
        return q.size();
    }

    private void trim(Deque<Long> q, long now) {
        while (!q.isEmpty() && now - q.peekFirst() > 1000) q.removeFirst();
    }
}
