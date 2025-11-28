package com.monsterhunter.enchants.impl;

import com.monsterhunter.enchants.Main;
import com.monsterhunter.enchants.api.CustomEnchant;
import com.monsterhunter.enchants.api.Rarity;
import org.bukkit.NamespacedKey;
import org.bukkit.Particle;
import org.bukkit.Sound;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.persistence.PersistentDataType;

public class BlastEnchant extends CustomEnchant {

    private final NamespacedKey KEY;

    public BlastEnchant() {
        super("blast", "Blastbight", Rarity.EPIC, 3);
        KEY = new NamespacedKey(Main.getInstance(), "blast_counter");
    }

    @Override
    public void onAttack(Player attacker, LivingEntity victim, int level, EntityDamageByEntityEvent event) {
        int limit = 10 - (level * 2); // Nvl 3 precisa de apenas 4 hits
        int current = victim.getPersistentDataContainer().getOrDefault(KEY, PersistentDataType.INTEGER, 0);
        
        current++;
        
        // Efeito visual de pólvora
        victim.getWorld().spawnParticle(Particle.SMOKE_LARGE, victim.getLocation().add(0, 1, 0), 5);

        if (current >= limit) {
            victim.getPersistentDataContainer().set(KEY, PersistentDataType.INTEGER, 0);
            victim.getWorld().spawnParticle(Particle.EXPLOSION_HUGE, victim.getLocation(), 1);
            victim.getWorld().playSound(victim.getLocation(), Sound.ENTITY_GENERIC_EXPLODE, 1f, 1f);
            
            double blastDamage = 8.0 + (level * 4); // Dano fixo explosivo
            victim.damage(blastDamage);
            attacker.sendMessage("§c§lKABOOM!");
        } else {
            victim.getPersistentDataContainer().set(KEY, PersistentDataType.INTEGER, current);
        }
    }
}