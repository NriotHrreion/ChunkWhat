package net.nocpiun.chunkwhat;

import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.logging.Logger;

public final class Main extends JavaPlugin {
    private final Logger logger = getLogger();

    @Override
    public void onEnable() {
        Bukkit.getPluginManager().registerEvents(new EventHandlers(this), this);

        logger.info("ChunkWhat is ready.");
    }

    @Override
    public void onDisable() {
        logger.info("ChunkWhat is stopped.");
    }
}
