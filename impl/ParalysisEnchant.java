package com.monsterhunter.enchants.impl;

import com.monsterhunter.enchants.api.CustomEnchant;
import com.monsterhunter.enchants.api.Rarity;
import org.bukkit.Color;
import org.bukkit.Particle;
import org.bukkit.Sound;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

public class ParalysisEnchant extends CustomEnchant {

    public ParalysisEnchant() {
        super("paralysis", "Paralysis", Rarity.LEGENDARY, 2);
    }

    @Override
    public void onAttack(Player attacker, LivingEntity victim, int level, EntityDamageByEntityEvent event) {
        // Chance baixa: 5% a 10%
        if (Math.random() < (0.05 * level)) {
            // Trava o monstro (Slow altíssimo e Jump negativo)
            victim.addPotionEffect(new PotionEffect(PotionEffectType.SLOW, 40, 10)); // 2 segs
            victim.addPotionEffect(new PotionEffect(PotionEffectType.JUMP, 40, 200)); 
            
            // Efeito visual de raio amarelo
            victim.getWorld().spawnParticle(Particle.REDSTONE, victim.getEyeLocation(), 10, new Particle.DustOptions(Color.YELLOW, 1));
            victim.getWorld().playSound(victim.getLocation(), Sound.BLOCK_ANVIL_PLACE, 1f, 2f);
        }
    }
}