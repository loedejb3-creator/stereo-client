package com.stereo.fabric;

import com.stereo.common.StereoConfig;
import com.stereo.common.StereoState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;

public final class StereoFabricHud {
    private StereoFabricHud() {}

    public static void draw(DrawContext g) {
        StereoConfig c = StereoState.CONFIG;
        if (!c.hudEnabled) return;
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null) return;
        TextRenderer font = mc.textRenderer;
        int x = 5, y = 5;
        if (c.fpsEnabled) y = line(g, font, "FPS: " + StereoState.FPS.fps(), x, y);
        if (c.cpsEnabled) y = line(g, font, "CPS: " + StereoState.CPS.leftCps() + " L | " + StereoState.CPS.rightCps() + " R", x, y);
        if (c.coordsEnabled) y = line(g, font, "XYZ: " + mc.player.getBlockPos().getX() + " " + mc.player.getBlockPos().getY()
                + " " + mc.player.getBlockPos().getZ() + "  (" + facing(mc) + ")", x, y);
        if (c.keystrokesEnabled) drawKeystrokes(g, font, mc, x, y, c);
    }

    private static String facing(MinecraftClient mc) {
        var d = mc.player.getHorizontalFacing();
        return switch (d) {
            case NORTH -> "N (-Z)";
            case SOUTH -> "S (+Z)";
            case WEST -> "W (-X)";
            case EAST -> "E (+X)";
            default -> d.getName();
        };
    }

    private static int line(DrawContext g, TextRenderer font, String s, int x, int y) {
        int w = font.getWidth(s);
        g.fill(x - 2, y - 2, x + w + 2, y + 11, 0x99000000);
        g.drawTextWithShadow(font, s, x, y, 0xFFFFFFFF);
        return y + 13;
    }

    private static void drawKeystrokes(DrawContext g, TextRenderer font, MinecraftClient mc, int x, int y, StereoConfig c) {
        var o = mc.options;
        boolean w = o.forwardKey.isPressed(), a = o.leftKey.isPressed(), s = o.backKey.isPressed(), d = o.rightKey.isPressed();
        boolean lmb = o.attackKey.isPressed(), rmb = o.useKey.isPressed(), sp = o.jumpKey.isPressed();
        int sz = 18, gap = 2, row = sz + gap;
        int total = sz * 3 + gap * 2, half = (total - gap) / 2;

        key(g, font, "W", w, x + row, y, sz, sz, c);
        key(g, font, "A", a, x, y + row, sz, sz, c);
        key(g, font, "S", s, x + row, y + row, sz, sz, c);
        key(g, font, "D", d, x + row * 2, y + row, sz, sz, c);
        key(g, font, "LMB " + StereoState.CPS.leftCps(), lmb, x, y + row * 2, half, sz, c);
        key(g, font, "RMB " + StereoState.CPS.rightCps(), rmb, x + half + gap, y + row * 2, half, sz, c);
        key(g, font, "SPACE", sp, x, y + row * 3, total, 8, c);
    }

    private static void key(DrawContext g, TextRenderer font, String label, boolean pressed, int x, int y, int w, int h, StereoConfig c) {
        g.fill(x, y, x + w, y + h, pressed ? c.hudColor : 0x99000000);
        g.drawTextWithShadow(font, label, x + (w - font.getWidth(label)) / 2, y + (h - 8) / 2, pressed ? 0xFFFFFFFF : 0x88FFFFFF);
    }
}
