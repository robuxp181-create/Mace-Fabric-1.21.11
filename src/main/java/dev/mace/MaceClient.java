package dev.mace;

import dev.mace.config.MaceConfig;
import dev.mace.gui.MaceScreen;
import dev.mace.module.AutoMaceSwap;
import dev.mace.module.ModuleManager;
import dev.mace.module.SpearLunge;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public final class MaceClient implements ClientModInitializer {
    public static final ModuleManager MODULES = new ModuleManager();
    public static final MaceConfig CONFIG = MaceConfig.load();
    private static KeyBinding openGui;

    @Override
    public void onInitializeClient() {
        AutoMaceSwap mace = new AutoMaceSwap();
        SpearLunge spear = new SpearLunge();
        MODULES.register(mace);
        MODULES.register(spear);
        mace.applyConfig(CONFIG);
        spear.applyConfig(CONFIG);

        openGui = KeyBindingHelper.registerKeyBinding(new KeyBinding(
            "key.mace.open_gui", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_RIGHT_SHIFT,
            KeyBinding.Category.MISC
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openGui.wasPressed()) {
                if (client.currentScreen == null) client.setScreen(new MaceScreen());
                else if (client.currentScreen instanceof MaceScreen) client.setScreen(null);
            }
            MODULES.tick(client);
        });
    }
}
