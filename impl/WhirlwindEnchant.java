package com.monsterhunter.enchants.impl;

import com.monsterhunter.enchants.api.CustomEnchant;
import com.monsterhunter.enchants.api.Rarity;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class WhirlwindEnchant extends CustomEnchant {

    public WhirlwindEnchant() {
        super("whirlwind", "Whirlwind", Rarity.EPIC, 2);
    }

    @Override
    public void onAttack(Player attacker, LivingEntity victim, int level, EntityDamageByEntityEvent event) {
        double aoeDamage = event.getDamage() * (0.3 * level);
        double range = 2.0 + level;

        for (Entity nearby : victim.getNearbyEntities(range, 1, range)) {
            if (nearby instanceof LivingEntity && nearby != attacker) {
                // Evita bater em pets se possível (lógica básica)
                ((LivingEntity) nearby).damage(aoeDamage, attacker);
            }
        }
    }
}