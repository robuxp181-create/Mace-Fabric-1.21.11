package dev.mace.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import net.fabricmc.loader.api.FabricLoader;

public final class MaceConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("mace.json");

    public boolean autoMaceSwap = true;
    public boolean spearLunge = true;
    public boolean targetAssist = false;
    public int maceSwapDelayMs = 100;
    public int spearHelperDelayMs = 200;
    public double targetRange = 5.0;
    public String guiKey = "RIGHT_SHIFT";
    public List<String> friends = new ArrayList<>();

    public static MaceConfig load() {
        try {
            if (Files.exists(FILE)) {
                MaceConfig loaded = GSON.fromJson(Files.readString(FILE), MaceConfig.class);
                if (loaded != null) {
                    if (loaded.friends == null) loaded.friends = new ArrayList<>();
                    return loaded;
                }
            }
        } catch (Exception ignored) { }
        MaceConfig config = new MaceConfig();
        config.save();
        return config;
    }

    public void save() {
        try {
            Files.createDirectories(FILE.getParent());
            Files.writeString(FILE, GSON.toJson(this));
        } catch (IOException e) {
            System.err.println("[Mace] Could not save config: " + e.getMessage());
        }
    }
}
