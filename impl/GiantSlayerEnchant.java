package com.monsterhunter.enchants.impl;

import com.monsterhunter.enchants.api.CustomEnchant;
import com.monsterhunter.enchants.api.Rarity;
import org.bukkit.attribute.Attribute;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class GiantSlayerEnchant extends CustomEnchant {

    public GiantSlayerEnchant() {
        super("giantslayer", "Giant Slayer", Rarity.RARE, 3);
    }

    @Override
    public void onAttack(Player attacker, LivingEntity victim, int level, EntityDamageByEntityEvent event) {
        double victimHp = victim.getAttribute(Attribute.GENERIC_MAX_HEALTH).getValue();
        double attackerHp = attacker.getAttribute(Attribute.GENERIC_MAX_HEALTH).getValue();

        // Se o alvo tem mais vida maxima que você (Bosses)
        if (victimHp > attackerHp) {
            // Aumenta dano baseado na diferença, limitado a um teto
            double bonus = Math.min((victimHp - attackerHp) * 0.05, 10.0) * (level * 0.5); 
            event.setDamage(event.getDamage() + bonus);
        }
    }
}