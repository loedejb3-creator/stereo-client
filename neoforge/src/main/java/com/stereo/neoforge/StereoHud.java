package com.stereo.neoforge;

import com.stereo.common.StereoConfig;
import com.stereo.common.StereoState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.entity.player.Player;

public final class StereoHud {
    private StereoHud() {}

    public static void draw(GuiGraphics g) {
        StereoConfig c = StereoState.CONFIG;
        if (!c.hudEnabled) return;
        Minecraft mc = Minecraft.getInstance();
        Player player = mc.player;
        if (player == null || mc.font == null) return;
        int x = 5, y = 5;
        if (c.fpsEnabled) y = line(g, "FPS: " + StereoState.FPS.fps(), x, y);
        if (c.cpsEnabled) y = line(g, "CPS: " + StereoState.CPS.leftCps() + " L | " + StereoState.CPS.rightCps() + " R", x, y);
        if (c.coordsEnabled) y = line(g, "XYZ: " + player.getBlockX() + " " + player.getBlockY() + " " + player.getBlockZ()
                + "  (" + facing(mc) + ")", x, y);
        if (c.keystrokesEnabled) drawKeystrokes(g, mc, x, y, c);
    }

    private static String facing(Minecraft mc) {
        var d = mc.player.getDirection();
        return switch (d) {
            case NORTH -> "N (-Z)";
            case SOUTH -> "S (+Z)";
            case WEST -> "W (-X)";
            case EAST -> "E (+X)";
            default -> d.getName();
        };
    }

    private static int line(GuiGraphics g, String s, int x, int y) {
        var font = Minecraft.getInstance().font;
        int w = font.width(s);
        g.fill(x - 2, y - 2, x + w + 2, y + 11, 0x99000000);
        g.drawString(font, s, x, y, 0xFFFFFFFF);
        return y + 13;
    }

    private static void drawKeystrokes(GuiGraphics g, Minecraft mc, int x, int y, StereoConfig c) {
        var o = mc.options;
        boolean w = o.keyUp.isDown(), a = o.keyLeft.isDown(), s = o.keyDown.isDown(), d = o.keyRight.isDown();
        boolean lmb = o.keyAttack.isDown(), rmb = o.keyUse.isDown(), sp = o.keyJump.isDown();
        int sz = 18, gap = 2, row = sz + gap;
        int total = sz * 3 + gap * 2, half = (total - gap) / 2;

        key(g, "W", w, x + row, y, sz, sz, c);
        key(g, "A", a, x, y + row, sz, sz, c);
        key(g, "S", s, x + row, y + row, sz, sz, c);
        key(g, "D", d, x + row * 2, y + row, sz, sz, c);
        key(g, "LMB " + StereoState.CPS.leftCps(), lmb, x, y + row * 2, half, sz, c);
        key(g, "RMB " + StereoState.CPS.rightCps(), rmb, x + half + gap, y + row * 2, half, sz, c);
        key(g, "SPACE", sp, x, y + row * 3, total, 8, c);
    }

    private static void key(GuiGraphics g, String label, boolean pressed, int x, int y, int w, int h, StereoConfig c) {
        var font = Minecraft.getInstance().font;
        g.fill(x, y, x + w, y + h, pressed ? c.hudColor : 0x99000000);
        g.drawString(font, label, x + (w - font.width(label)) / 2, y + (h - 8) / 2, pressed ? 0xFFFFFFFF : 0x88FFFFFF);
    }
}
