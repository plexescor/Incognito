package com.plexescor.incognito;

import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.plugin.java.JavaPlugin;

public final class IncognitoConfig {

    private final JavaPlugin plugin;

    private volatile boolean hidePlayerCountInServerList = true;
    private volatile boolean hidePlayerNamesInServerListHover = true;
    private volatile boolean hideTabList = true;
    private volatile boolean disableJoinMessages = true;
    private volatile boolean disableLeaveMessages = true;
    private volatile boolean hidePlayerListFromConsoleLogging = true;
    private volatile boolean blockListCommands = true;
    private volatile boolean suppressDeathMessageIfKillerMasked = true;
    private volatile boolean anonymizeDeathMessageIfVictimMasked = true;

    public IncognitoConfig(JavaPlugin plugin) {
        this.plugin = plugin;
    }

    public void reload() {
        plugin.saveDefaultConfig();
        plugin.reloadConfig();
        FileConfiguration cfg = plugin.getConfig();

        hidePlayerCountInServerList = cfg.getBoolean("hide-player-count-in-server-list", true);
        hidePlayerNamesInServerListHover = cfg.getBoolean("hide-player-names-in-server-list-hover", true);
        hideTabList = cfg.getBoolean("hide-tab-list", true);
        disableJoinMessages = cfg.getBoolean("disable-join-messages", true);
        disableLeaveMessages = cfg.getBoolean("disable-leave-messages", true);
        hidePlayerListFromConsoleLogging = cfg.getBoolean("hide-player-list-from-console-logging", true);
        blockListCommands = cfg.getBoolean("block-list-commands", true);
        suppressDeathMessageIfKillerMasked = cfg.getBoolean("suppress-death-message-if-killer-invisible-or-disguised", true);
        anonymizeDeathMessageIfVictimMasked = cfg.getBoolean("anonymize-death-message-if-victim-invisible-or-disguised", true);
    }

    public boolean hidePlayerCountInServerList() {
        return hidePlayerCountInServerList;
    }

    public boolean hidePlayerNamesInServerListHover() {
        return hidePlayerNamesInServerListHover;
    }

    public boolean hideTabList() {
        return hideTabList;
    }

    public boolean disableJoinMessages() {
        return disableJoinMessages;
    }

    public boolean disableLeaveMessages() {
        return disableLeaveMessages;
    }

    public boolean hidePlayerListFromConsoleLogging() {
        return hidePlayerListFromConsoleLogging;
    }

    public boolean blockListCommands() {
        return blockListCommands;
    }

    public boolean suppressDeathMessageIfKillerMasked() {
        return suppressDeathMessageIfKillerMasked;
    }

    public boolean anonymizeDeathMessageIfVictimMasked() {
        return anonymizeDeathMessageIfVictimMasked;
    }
}
