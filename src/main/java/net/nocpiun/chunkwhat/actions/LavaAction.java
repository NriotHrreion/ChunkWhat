package net.nocpiun.chunkwhat.actions;

import net.nocpiun.chunkwhat.Utils;
import org.bukkit.Chunk;
import org.bukkit.Material;
import org.bukkit.entity.Player;

public class LavaAction implements Actionable {
    @Override
    public void action(Player player, Chunk chunk) {
        final int x = Utils.generateRandomInt(0, CHUNK_SIZE - 1);
        final int z = Utils.generateRandomInt(0, CHUNK_SIZE - 1);
        final int y = chunk.getChunkSnapshot().getHighestBlockYAt(x, z) + 1;

        chunk.getBlock(x, y, z).setType(Material.LAVA);
    }
}
