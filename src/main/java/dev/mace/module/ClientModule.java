package dev.mace.module;

import net.minecraft.client.MinecraftClient;

public abstract class ClientModule {
    private final String name;
    private boolean enabled;
    protected ClientModule(String name) { this.name = name; }
    public String name() { return name; }
    public boolean enabled() { return enabled; }
    public void setEnabled(boolean value) { enabled = value; }
    public abstract void tick(MinecraftClient client);
}
