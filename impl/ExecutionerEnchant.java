package com.monsterhunter.enchants.impl;

import com.monsterhunter.enchants.api.CustomEnchant;
import com.monsterhunter.enchants.api.Rarity;
import org.bukkit.attribute.Attribute;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class ExecutionerEnchant extends CustomEnchant {

    public ExecutionerEnchant() {
        super("executioner", "Executioner", Rarity.RARE, 3);
    }

    @Override
    public void onAttack(Player attacker, LivingEntity victim, int level, EntityDamageByEntityEvent event) {
        double maxHp = victim.getAttribute(Attribute.GENERIC_MAX_HEALTH).getValue();
        // Se o monstro tem menos de 20% de vida
        if (victim.getHealth() < (maxHp * 0.2)) {
            double bonus = event.getDamage() * (0.25 * level); // Muito dano extra pra matar logo
            event.setDamage(event.getDamage() + bonus);
        }
    }
}