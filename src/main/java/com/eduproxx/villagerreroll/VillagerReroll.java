package com.eduproxx.villagerreroll;

import net.md_5.bungee.api.ChatMessageType;
import net.md_5.bungee.api.chat.TextComponent;
import org.bukkit.ChatColor;
import org.bukkit.Particle;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.entity.Villager;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.plugin.java.JavaPlugin;

public class VillagerReroll extends JavaPlugin implements Listener {

    @Override
    public void onEnable() {
        getServer().getPluginManager().registerEvents(this, this);
        getLogger().info("VillagerReroll 1.0 activado correctamente.");
    }

    @EventHandler
    public void onVillagerInteract(PlayerInteractEntityEvent event) {
        if (!(event.getRightClicked() instanceof Villager villager)) return;

        Player player = event.getPlayer();
        if (!player.isSneaking()) return;

        Villager.Profession prof = villager.getProfession();
        if (prof == Villager.Profession.NONE || prof == Villager.Profession.NITWIT) {
            return;
        }

        event.setCancelled(true);

        // Genera ofertas nuevas manteniendo intacta su profesión, nivel y XP
        villager.resetOffers();

        // Feedback visual y sonoro
        villager.getWorld().playSound(villager.getLocation(), Sound.ENTITY_VILLAGER_WORK_LIBRARIAN, 1.0f, 1.2f);
        villager.getWorld().spawnParticle(
                Particle.HAPPY_VILLAGER,
                villager.getLocation().add(0, 1.2, 0),
                12, 0.35, 0.35, 0.35, 0.05
        );
        player.spigot().sendMessage(ChatMessageType.ACTION_BAR,
                new TextComponent(ChatColor.GREEN + "¡Tradeos actualizados! (" + prof.name() + " - Nivel " + villager.getVillagerLevel() + ")"));
    }
}
