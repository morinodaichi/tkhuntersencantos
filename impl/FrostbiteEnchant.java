package com.monsterhunter.enchants.impl;

import com.monsterhunter.enchants.api.CustomEnchant;
import com.monsterhunter.enchants.api.Rarity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

public class FrostbiteEnchant extends CustomEnchant {

    public FrostbiteEnchant() {
        super("frostbite", "Frostbite", Rarity.UNCOMMON, 3);
    }

    @Override
    public void onAttack(Player attacker, LivingEntity victim, int level, EntityDamageByEntityEvent event) {
        // Aplica lentidão e efeito de congelamento (1.17+)
        int duration = 60 * level; // 3 segs por nivel
        victim.addPotionEffect(new PotionEffect(PotionEffectType.SLOW, duration, 1));
        victim.setFreezeTicks(duration); // Efeito visual de gelo na tela
    }
}