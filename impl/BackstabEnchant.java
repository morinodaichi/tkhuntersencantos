package com.monsterhunter.enchants.impl;

import com.monsterhunter.enchants.api.CustomEnchant;
import com.monsterhunter.enchants.api.Rarity;
import org.bukkit.Particle;
import org.bukkit.Sound;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class BackstabEnchant extends CustomEnchant {

    public BackstabEnchant() {
        super("backstab", "Backstab", Rarity.RARE, 3);
    }

    @Override
    public void onAttack(Player attacker, LivingEntity victim, int level, EntityDamageByEntityEvent event) {
        // Cálculo vetorial: Se os dois olham pra mesma direção, é ataque nas costas
        if (attacker.getLocation().getDirection().dot(victim.getLocation().getDirection()) > 0) {
            double bonus = event.getDamage() * (0.2 * level); // +20% a +60% dano
            event.setDamage(event.getDamage() + bonus);
            
            attacker.getWorld().playSound(victim.getLocation(), Sound.ENTITY_PLAYER_ATTACK_CRIT, 1f, 0.5f);
            attacker.getWorld().spawnParticle(Particle.CRIT, victim.getLocation().add(0,1,0), 10);
        }
    }
}