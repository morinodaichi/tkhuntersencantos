package com.monsterhunter.enchants.impl;

import com.monsterhunter.enchants.api.CustomEnchant;
import com.monsterhunter.enchants.api.Rarity;
import org.bukkit.Sound;
import org.bukkit.attribute.Attribute;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class VampirismEnchant extends CustomEnchant {

    public VampirismEnchant() {
        super("vampirism", "Vampirism", Rarity.LEGENDARY, 3);
    }

    @Override
    public void onAttack(Player attacker, LivingEntity victim, int level, EntityDamageByEntityEvent event) {
        if (Math.random() < 0.20) { // 20% chance
            double heal = event.getFinalDamage() * (0.15 * level);
            double maxHp = attacker.getAttribute(Attribute.GENERIC_MAX_HEALTH).getValue();
            attacker.setHealth(Math.min(attacker.getHealth() + heal, maxHp));
            attacker.playSound(attacker.getLocation(), Sound.ENTITY_WITCH_DRINK, 1f, 1f);
        }
    }
}