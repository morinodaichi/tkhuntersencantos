package com.monsterhunter.enchants.impl;

import com.monsterhunter.enchants.api.CustomEnchant;
import com.monsterhunter.enchants.api.Rarity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

public class VenomEnchant extends CustomEnchant {

    public VenomEnchant() {
        super("venom", "Venom", Rarity.RARE, 3);
    }

    @Override
    public void onAttack(Player attacker, LivingEntity victim, int level, EntityDamageByEntityEvent event) {
        // Chance: 25% fixo
        if (Math.random() < 0.25) {
            // Poison II por 4 a 8 segundos
            int duration = 80 + (level * 40);
            victim.addPotionEffect(new PotionEffect(PotionEffectType.POISON, duration, 1));
        }
    }
}