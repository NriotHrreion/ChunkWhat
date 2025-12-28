package net.nocpiun.chunkwhat;

import net.nocpiun.chunkwhat.actions.ActionType;
import org.bukkit.Chunk;
import org.bukkit.Location;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;

import java.util.logging.Logger;

public class EventHandlers implements Listener {
    private final Main plugin;
    private final Logger logger;

    private final NamespacedKey exploredKey;

    public EventHandlers(Main plugin) {
        this.plugin = plugin;
        logger = plugin.getLogger();

        exploredKey = new NamespacedKey(plugin, "is_chunk_explored");
    }

    @EventHandler
    public void onPlayerMove(PlayerMoveEvent event) {
        Location from = event.getFrom();
        Location to = event.getTo();

        if(from.getBlockX() >> 4 == to.getBlockX() >> 4 && from.getBlockZ() >> 4 == to.getBlockZ() >> 4) return;
        onChunkExplored(event.getPlayer(), to.getChunk());
    }

    public void onChunkExplored(Player player, Chunk chunk) {
        PersistentDataContainer pdc = chunk.getPersistentDataContainer();
        if(pdc.has(exploredKey) && Boolean.TRUE.equals(pdc.get(exploredKey, PersistentDataType.BOOLEAN))) return;
        pdc.set(exploredKey, PersistentDataType.BOOLEAN, true);

        ActionType action = ActionType.executeRandomAction(player, chunk);
        if(action == null) return;

        logger.info("Action "+ action.getName() +" is executed successfully.");
    }
}
