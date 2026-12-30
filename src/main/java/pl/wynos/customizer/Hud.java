package pl.wynos.customizer;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;

public final class Hud {
    public static boolean render(MinecraftClient mc, DrawContext ctx) {
        Config cfg = Config.get();
        if (!cfg.enabled) return false;
        float cx = ctx.getScaledWindowWidth() / 2f, cy = ctx.getScaledWindowHeight() / 2f;
        double gs = mc.getWindow().getScaleFactor();
        cfg.cross.draw(ctx, cx, cy, gs, 32, 0xFF000000 | cfg.cross.color);
        float progress = mc.player.getAttackCooldownProgress(0f);
        if (cfg.indicator && progress < 1f) {
            cfg.attack.draw(ctx, cx, cy, gs, 32, 0x50000000 | cfg.attack.color);
            cfg.attack.draw(ctx, cx, cy, gs, (int) (progress * 32), 0xFF000000 | cfg.attack.color);
        }
        return true;
    }
}
