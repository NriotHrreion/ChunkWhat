package net.nocpiun.chunkwhat.actions;

import net.nocpiun.chunkwhat.Utils;
import org.bukkit.Chunk;
import org.bukkit.entity.Player;

public enum ActionType {
    RANDOM_BLOCK("random_block", RandomBlockAction.class),
    TREASURE("treasure", TreasureAction.class),
    ANVIL("anvil", AnvilAction.class),
    LAVA("lava", LavaAction.class),
    RISE_UP("rise_up", RiseUpAction.class),
    TORCH("torch", TorchAction.class),
    VOID("void", VoidAction.class);

    private final String name;
    private Actionable instance;

    ActionType(String name, Class<? extends Actionable> actionClass) {
        this.name = name;
        try {
            instance = actionClass.getDeclaredConstructor().newInstance();
        } catch (ReflectiveOperationException e) {
            e.printStackTrace();
        }
    }

    public String getName() {
        return name;
    }

    public static ActionType executeRandomAction(Player player, Chunk chunk) {
        ActionType action = Utils.getRandomItemFromArray(ActionType.values());
        action.instance.action(player, chunk);
        return action;
    }
}
