package com.plexescor.incognito;

import com.destroystokyo.paper.event.server.PaperServerListPingEvent;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;

public final class StealthListener implements Listener {

    private final IncognitoConfig config;

    public StealthListener(IncognitoConfig config) {
        this.config = config;
    }

    @EventHandler(priority = EventPriority.HIGHEST)
    public void onServerListPing(PaperServerListPingEvent event) {
        if (config.hidePlayerCountInServerList()) {
            event.setHidePlayers(false);
            event.setNumPlayers(0);
        }
        if (config.hidePlayerNamesInServerListHover()) {
            event.getListedPlayers().clear();
        }
    }

    @EventHandler(priority = EventPriority.HIGHEST)
    public void onPlayerJoin(PlayerJoinEvent event) {
        if (config.disableJoinMessages()) {
            event.joinMessage(null);
        }
        if (config.hideTabList()) {
            Player joining = event.getPlayer();
            for (Player other : Bukkit.getOnlinePlayers()) {
                if (!other.equals(joining)) {
                    joining.unlistPlayer(other);
                    other.unlistPlayer(joining);
                }
            }
        }
    }

    @EventHandler(priority = EventPriority.HIGHEST)
    public void onPlayerQuit(PlayerQuitEvent event) {
        if (config.disableLeaveMessages()) {
            event.quitMessage(null);
        }
    }

    public void syncTabListForAllOnline() {
        boolean hide = config.hideTabList();
        for (Player viewer : Bukkit.getOnlinePlayers()) {
            for (Player target : Bukkit.getOnlinePlayers()) {
                if (viewer.equals(target)) {
                    continue;
                }
                if (hide) {
                    viewer.unlistPlayer(target);
                } else {
                    viewer.listPlayer(target);
                }
            }
        }
    }
}
