package dev.mace.module;

import dev.mace.MaceClient;
import dev.mace.config.MaceConfig;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.Item;
import net.minecraft.item.Items;

public final class SpearLunge extends ClientModule {

    private static final Item[] SPEARS = {
        Items.NETHERITE_SPEAR,
        Items.DIAMOND_SPEAR,
        Items.GOLDEN_SPEAR,
        Items.IRON_SPEAR,
        Items.COPPER_SPEAR,
        Items.STONE_SPEAR,
        Items.WOODEN_SPEAR
    };

    private int previousSlot = -1;
    private boolean selectedByModule = false;
    private long lastSelectionMs = 0L;

    public SpearLunge() {
        super("Spear Lunge");
    }

    public void applyConfig(MaceConfig config) {
        setEnabled(config.spearLunge);
    }

    @Override
    public void tick(MinecraftClient client) {

        if (!enabled()) return;

        if (client.player == null || client.world == null) {
            return;
        }

        if (client.player.isUsingItem()) {
            return;
        }

        int spearSlot = findBestSpearSlot(client);

        if (spearSlot < 0 || selectedByModule) {
            return;
        }

        long now = System.currentTimeMillis();

        if (now - lastSelectionMs <
            MaceClient.CONFIG.spearHelperDelayMs) {
            return;
        }

        previousSlot =
            client.player.getInventory().getSelectedSlot();

        client.player.getInventory().setSelectedSlot(spearSlot);

        selectedByModule = true;
        lastSelectionMs = now;
    }

    private int findBestSpearSlot(MinecraftClient client) {

        for (Item spear : SPEARS) {

            for (int slot = 0; slot < 9; slot++) {

                if (client.player.getInventory()
                    .getStack(slot).isOf(spear)) {

                    return slot;
                }
            }
        }

        return -1;
    }

    public void restore(MinecraftClient client) {

        if (client.player != null &&
            selectedByModule &&
            previousSlot >= 0) {

            client.player.getInventory()
                .setSelectedSlot(previousSlot);
        }

        selectedByModule = false;
        previousSlot = -1;
    }
}
