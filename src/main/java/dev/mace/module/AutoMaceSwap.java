package dev.mace.module;

import dev.mace.MaceClient;
import dev.mace.config.MaceConfig;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.Items;

/** Selects the mace during a fall; does not initiate attacks. */
public final class AutoMaceSwap extends ClientModule {
    private int restoreSlot = -1;
    private boolean selectedByModule;
    private long lastSwapMs;

    public AutoMaceSwap() { super("Auto Mace Swap"); }
    public void applyConfig(MaceConfig config) { setEnabled(config.autoMaceSwap); }

    @Override public void tick(MinecraftClient client) {
        if (client.player == null || client.world == null) return;
        int maceSlot = -1;
        for (int i = 0; i < 9; i++) {
            if (client.player.getInventory().getStack(i).isOf(Items.MACE)) { maceSlot = i; break; }
        }
        boolean falling = client.player.getVelocity().y < -0.08 && !client.player.isOnGround();
        long now = System.currentTimeMillis();
        if (falling && maceSlot >= 0 && !selectedByModule
                && now - lastSwapMs >= MaceClient.CONFIG.maceSwapDelayMs) {
            restoreSlot = client.player.getInventory().getSelectedSlot();
            client.player.getInventory().setSelectedSlot(maceSlot);
            selectedByModule = true;
            lastSwapMs = now;
        } else if ((!falling || maceSlot < 0) && selectedByModule) {
            restore(client);
        }
    }

    public void restore(MinecraftClient client) {
        if (client.player != null && selectedByModule && restoreSlot >= 0)
            client.player.getInventory().setSelectedSlot(restoreSlot);
        selectedByModule = false;
        restoreSlot = -1;
    }
}
