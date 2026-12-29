package dev.mace.module;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import net.minecraft.client.MinecraftClient;

public final class ModuleManager {
    private final Map<String, ClientModule> modules = new LinkedHashMap<>();
    public void register(ClientModule module) { modules.put(module.name(), module); }
    public ClientModule get(String name) { return modules.get(name); }
    public Collection<ClientModule> all() { return modules.values(); }
    public void tick(MinecraftClient client) {
        for (ClientModule module : modules.values()) if (module.enabled()) module.tick(client);
    }
}
