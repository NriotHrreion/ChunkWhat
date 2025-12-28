package net.nocpiun.chunkwhat.actions;

import org.bukkit.Chunk;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

public class VoidAction implements Actionable {
    @Override
    public void action(Player player, Chunk chunk) {
        final int minHeight = chunk.getWorld().getMinHeight();
        final int maxHeight = chunk.getWorld().getMaxHeight();

        for(int x = 0; x < CHUNK_SIZE; x++) {
            for(int z = 0; z < CHUNK_SIZE; z++) {
                for(int y = minHeight; y < maxHeight; y++) {
                    chunk.getBlock(x, y, z).setType(Material.AIR);
                }
            }
        }

        player.addPotionEffect(new PotionEffect(PotionEffectType.SLOW_FALLING, 200, 3, false, false, true));
    }
}
