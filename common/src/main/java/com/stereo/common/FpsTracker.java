package com.stereo.common;

import java.util.ArrayDeque;
import java.util.Deque;

public class FpsTracker {
    private final Deque<Long> frames = new ArrayDeque<>();

    public void frame() {
        long now = System.currentTimeMillis();
        frames.addLast(now);
        while (!frames.isEmpty() && now - frames.peekFirst() > 1000) frames.removeFirst();
    }

    public int fps() {
        return frames.size();
    }
}
