package com.stereo.common;

import java.io.File;

public final class StereoState {
    public static final FpsTracker FPS = new FpsTracker();
    public static final CpsTracker CPS = new CpsTracker();
    public static StereoConfig CONFIG = new StereoConfig();
    public static boolean zoomActive = false;

    private StereoState() {}

    public static void init(File configDir) {
        CONFIG = StereoConfig.load(new File(configDir, "stereo-client.json"));
    }
}
