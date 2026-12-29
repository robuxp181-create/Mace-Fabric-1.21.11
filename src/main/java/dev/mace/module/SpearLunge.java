package dev.mace.module;

import dev.mace.MaceClient;
import dev.mace.config.MaceConfig;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.Items;

/**
 * Finds and selects a spear. The player performs the normal use/charge/release
 * sequence; the module does not synthesize attacks or bypass server validation.
 */
public final class SpearLunge extends ClientModule {
    private int previousSlot = -1;
    private boolean selectedByModule;
    private long lastSelectionMs;

    public SpearLunge() { super("Spear Lunge"); }
    public void applyConfig(MaceConfig config) { setEnabled(config.spearLunge); }

    @Override public void tick(MinecraftClient client) {
        if (client.player == null || client.world == null || client.player.isUsingItem()) return;
        int spearSlot = -1;
        for (int i = 0; i < 9; i++) {
            if (client.player.getInventory().getStack(i).isOf(Items.SPEAR)) { spearSlot = i; break; }
        }
        if (spearSlot >= 0 && !selectedByModule
                && System.currentTimeMillis() - lastSelectionMs >= MaceClient.CONFIG.spearHelperDelayMs) {
            previousSlot = client.player.getInventory().getSelectedSlot();
            client.player.getInventory().setSelectedSlot(spearSlot);
            selectedByModule = true;
            lastSelectionMs = System.currentTimeMillis();
        }
    }

    public void restore(MinecraftClient client) {
        if (client.player != null && selectedByModule && previousSlot >= 0)
            client.player.getInventory().setSelectedSlot(previousSlot);
        selectedByModule = false;
        previousSlot = -1;
    }
}
