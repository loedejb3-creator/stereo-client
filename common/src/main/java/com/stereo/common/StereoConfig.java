package com.stereo.common;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.File;
import java.nio.file.Files;

public class StereoConfig {
    public boolean hudEnabled = true;
    public boolean fpsEnabled = true;
    public boolean cpsEnabled = true;
    public boolean coordsEnabled = true;
    public boolean keystrokesEnabled = true;
    public boolean fullbright = false;
    public boolean hitDelayFix = true;
    public double zoomFactor = 4.0;
    public int hudColor = 0xFF7C4DFF; // stereo purple accent

    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static File file;

    public static StereoConfig load(File f) {
        file = f;
        try {
            if (f.exists()) {
                return GSON.fromJson(Files.readString(f.toPath()), StereoConfig.class);
            }
        } catch (Exception ignored) {
        }
        StereoConfig c = new StereoConfig();
        c.save();
        return c;
    }

    public void save() {
        try {
            if (file != null) {
                if (file.getParentFile() != null) Files.createDirectories(file.getParentFile().toPath());
                Files.writeString(file.toPath(), GSON.toJson(this));
            }
        } catch (Exception ignored) {
        }
    }
}
