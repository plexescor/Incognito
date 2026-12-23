package com.plexescor.incognito;

import com.destroystokyo.paper.event.server.AsyncTabCompleteEvent;
import net.kyori.adventure.text.Component;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import org.bukkit.event.server.ServerCommandEvent;

import java.util.Set;

public final class CommandBlocker implements Listener {

    private static final Set<String> LIST_COMMANDS = Set.of(
        "list", "minecraft:list", "bukkit:list", "paper:list", "elist", "online"
    );

    private final IncognitoConfig config;

    public CommandBlocker(IncognitoConfig config) {
        this.config = config;
    }

    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onPlayerCommand(PlayerCommandPreprocessEvent event) {
        if (!config.blockListCommands()) {
            return;
        }
        if (LIST_COMMANDS.contains(extractBaseCommand(event.getMessage()))) {
            event.setCancelled(true);
            sendEmptyList(event.getPlayer());
        }
    }

    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onServerCommand(ServerCommandEvent event) {
        if (!config.blockListCommands()) {
            return;
        }
        if (LIST_COMMANDS.contains(extractBaseCommand(event.getCommand()))) {
            event.setCancelled(true);
            sendEmptyList(event.getSender());
        }
    }

    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onTabComplete(AsyncTabCompleteEvent event) {
        if (!config.blockListCommands()) {
            return;
        }
        event.completions().removeIf(completion ->
            Bukkit.getPlayerExact(completion.suggestion()) != null
        );
    }

    private String extractBaseCommand(String raw) {
        String trimmed = raw.startsWith("/") ? raw.substring(1) : raw;
        int space = trimmed.indexOf(' ');
        String base = (space == -1 ? trimmed : trimmed.substring(0, space));
        return base.toLowerCase();
    }

    private void sendEmptyList(CommandSender sender) {
        sender.sendMessage(Component.text(
            "There are 0 of a max of " + Bukkit.getMaxPlayers() + " players online:"
        ));
    }
}
