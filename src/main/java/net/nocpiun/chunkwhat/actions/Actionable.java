package net.nocpiun.chunkwhat.actions;

import org.bukkit.Chunk;
import org.bukkit.entity.Player;

import java.util.function.BiConsumer;

public interface Actionable {
    int MAX_HEIGHT_LIMIT = 320;
    int MIN_HEIGHT_LIMIT = -64;
    int CHUNK_SIZE = 16;

    void action(Player player, Chunk chunk);
}
