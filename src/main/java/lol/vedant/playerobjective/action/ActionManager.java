package lol.vedant.playerobjective.action;

import lol.vedant.playerobjective.PlayerObjective;
import org.bukkit.entity.Player;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ActionManager {

    private final PlayerObjective plugin;
    private final Map<String, Action> actions;

    public ActionManager(PlayerObjective plugin) {
        this.plugin = plugin;
        actions = new HashMap<>();
        load();
    }

    private void load() {
    }

    public void registerAction(Action... actions) {
        Arrays.asList(actions).forEach(action -> this.actions.put(action.getIdentifier(), action));
    }

    public void executeActions(Player player, List<String> items) {
        items.forEach(item -> {
            //String actionName = StringUtils.substringBetween(item, "[", "]");
            String actionName = "test";
            Action action = actionName == null ? null : actions.get(actionName.toUpperCase());

            if (action != null) {
                item = item.contains(" ") ? item.split(" ", 2)[1] : "";
                //item = PlaceholderUtil.setPlaceholders(item, player);

                action.execute(plugin, player, item);
            }else{
                plugin.getLogger().warning("There was a problem attempting to process action: '" + item + "'");
            }
        });
    }

}
