package net.nocpiun.chunkwhat.actions;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;
import org.bukkit.Chunk;
import org.bukkit.ChunkSnapshot;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.block.Chest;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.List;

public class TreasureAction implements Actionable {
    private static final int chestX = 7;
    private static final int chestZ = 7;

    @Override
    public void action(Player player, Chunk chunk) {
        ChunkSnapshot snapshot = chunk.getChunkSnapshot();
        final int maxHeight = chunk.getWorld().getMaxHeight();

        int chestY = snapshot.getHighestBlockYAt(chestX, chestZ) + 1;
        if(chestY >= maxHeight) {
            chestY = maxHeight;
        }

        Block block = chunk.getBlock(chestX, chestY, chestZ);
        block.setType(Material.CHEST);

        Chest chestState = (Chest) block.getState();
        Inventory inventory = chestState.getBlockInventory();
        inventory.addItem(new ItemStack(Material.BEDROCK, 11));
        inventory.addItem(createBaguetteStack(45));
        inventory.addItem(new ItemStack(Material.COPPER_GOLEM_STATUE, 14));
        inventory.setItem(26, createInvisibleLabel("Who sees this text is gay."));
    }

    private ItemStack createBaguetteStack(int amount) {
        ItemStack stack = new ItemStack(Material.BREAD, amount);
        ItemMeta meta = stack.getItemMeta();
        meta.customName(Component.text("法棍面包", NamedTextColor.YELLOW, TextDecoration.BOLD));
        meta.lore(List.of(Component.text("史上最硬的法棍")));
        meta.addEnchant(Enchantment.KNOCKBACK, 20, true);
        stack.setItemMeta(meta);
        return stack;
    }

    private ItemStack createInvisibleLabel(String label) {
        ItemStack stack = new ItemStack(Material.LIGHT_GRAY_STAINED_GLASS_PANE);
        ItemMeta meta = stack.getItemMeta();
        meta.lore(List.of(Component.text(label)));
        stack.setItemMeta(meta);
        return stack;
    }
}
