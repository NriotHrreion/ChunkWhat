package net.nocpiun.chunkwhat.actions;

import org.bukkit.Chunk;
import org.bukkit.ChunkSnapshot;
import org.bukkit.Material;
import org.bukkit.entity.Player;

public class TorchAction implements Actionable {
    @Override
    public void action(Player player, Chunk chunk) {
        ChunkSnapshot snapshot = chunk.getChunkSnapshot();

        for(int x = 0; x < CHUNK_SIZE; x++) {
            for(int z = 0; z < CHUNK_SIZE; z++) {
                int y = snapshot.getHighestBlockYAt(x, z) + 1;
                chunk.getBlock(x, y ,z).setType(Material.TORCH);
            }
        }
    }
}
