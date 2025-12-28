package net.nocpiun.chunkwhat.actions;

import org.bukkit.Chunk;
import org.bukkit.ChunkSnapshot;
import org.bukkit.Material;
import org.bukkit.entity.Player;

public class RiseUpAction implements Actionable {
    private static final int CLONE_HEIGHT = 20;

    @Override
    public void action(Player player, Chunk chunk) {
        ChunkSnapshot snapshot = chunk.getChunkSnapshot();

        // Get minimum and maximum highest block
        int startY = MAX_HEIGHT_LIMIT;
        int endY = MIN_HEIGHT_LIMIT;
        for(int x = 0; x < CHUNK_SIZE; x++) {
            for(int z = 0; z < CHUNK_SIZE; z++) {
                int highest = snapshot.getHighestBlockYAt(x, z);
                if(highest < startY) {
                    startY = highest;
                }
                if(highest > endY) {
                    endY = highest;
                }
            }
        }

        final int d = CLONE_HEIGHT - (endY - startY);
        for(int x = 0; x < CHUNK_SIZE; x++) {
            for(int z = 0; z < CHUNK_SIZE; z++) {
                for(int y = endY; y > endY - CLONE_HEIGHT; y--) {
                    Material type = chunk.getBlock(x, y, z).getType();
                    chunk.getBlock(x, y + d, z).setType(type);
                }
            }
        }
    }
}
