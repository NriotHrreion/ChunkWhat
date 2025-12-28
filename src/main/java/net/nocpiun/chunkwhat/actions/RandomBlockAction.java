package net.nocpiun.chunkwhat.actions;

import net.nocpiun.chunkwhat.Utils;
import org.bukkit.Chunk;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;

public class RandomBlockAction implements Actionable {
    @Override
    public void action(Player player, Chunk chunk) {
        final int minHeight = chunk.getWorld().getMinHeight();
        final int maxHeight = chunk.getWorld().getMaxHeight();

        Material randomMaterial = Utils.getRandomItemFromArray(Material.values());
        while(!randomMaterial.isOccluding()) {
            randomMaterial = Utils.getRandomItemFromArray(Material.values());
        }

        for(int x = 0; x < CHUNK_SIZE; x++) {
            for(int z = 0; z < CHUNK_SIZE; z++) {
                for(int y = minHeight; y < maxHeight; y++) {
                    Block block = chunk.getBlock(x, y, z);
                    Material type = block.getType();
                    if(type == Material.AIR || type == Material.BEDROCK || type == randomMaterial) continue;

                    block.setType(randomMaterial);
                }
            }
        }
    }
}
