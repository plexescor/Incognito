package com.plexescor.incognito;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.TextReplacementConfig;
import org.bukkit.Material;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.potion.PotionEffectType;

import java.util.EnumSet;
import java.util.Set;

public final class DeathMessageListener implements Listener {

    private static final Set<Material> MOB_HEADS = EnumSet.of(
        Material.SKELETON_SKULL,
        Material.WITHER_SKELETON_SKULL,
        Material.ZOMBIE_HEAD,
        Material.CREEPER_HEAD,
        Material.PIGLIN_HEAD,
        Material.DRAGON_HEAD
    );

    private final IncognitoConfig config;

    public DeathMessageListener(IncognitoConfig config) {
        this.config = config;
    }

    @EventHandler(priority = EventPriority.HIGHEST)
    public void onPlayerDeath(PlayerDeathEvent event) {
        Component original = event.deathMessage();
        if (original == null) {
            return;
        }

        Player victim = event.getPlayer();
        Player killer = resolveKiller(victim, event);
        if (killer != null && killer.equals(victim)) {
            killer = null;
        }

        boolean victimMasked = config.anonymizeDeathMessageIfVictimMasked() && isMasked(victim);
        boolean killerMasked = config.suppressDeathMessageIfKillerMasked() && killer != null && isMasked(killer);

        if (victimMasked) {
            if (killer == null) {
                // Mob or environment death: keep vanilla message, replace victim's name with "Someone"
                event.deathMessage(original.replaceText(TextReplacementConfig.builder()
                    .matchLiteral(victim.getName())
                    .replacement("Someone")
                    .build()));
            } else if (killerMasked) {
                // Both victim and killer are masked
                event.deathMessage(Component.text("Someone was slain"));
            } else {
                // Victim masked, killer unmasked
                event.deathMessage(Component.text("Someone was killed by ").append(killer.name()));
            }
            return;
        }

        if (killerMasked) {
            // Victim unmasked, killer masked
            event.deathMessage(victim.name().append(Component.text(" was slain")));
        }
    }

    private Player resolveKiller(Player victim, PlayerDeathEvent event) {
        if (victim.getKiller() != null) {
            return victim.getKiller();
        }
        Entity causing = event.getDamageSource().getCausingEntity();
        return (causing instanceof Player p) ? p : null;
    }

    private boolean isMasked(Player player) {
        if (player.isInvisible() || player.hasPotionEffect(PotionEffectType.INVISIBILITY)) {
            return true;
        }
        ItemStack helmet = player.getInventory().getHelmet();
        return helmet != null && MOB_HEADS.contains(helmet.getType());
    }
}
