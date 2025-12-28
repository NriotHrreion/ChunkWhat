package net.nocpiun.chunkwhat.actions;

import org.bukkit.Chunk;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;

public class AnvilAction implements Actionable {
    @Override
    public void action(Player player, Chunk chunk) {
        final int y = chunk.getWorld().getMaxHeight() - 1;

        for(int x = 0; x < CHUNK_SIZE; x++) {
            for(int z = 0; z < CHUNK_SIZE; z++) {
                Block block = chunk.getBlock(x, y, z);
                block.setType(Material.ANVIL, true);
            }
        }
    }
}
