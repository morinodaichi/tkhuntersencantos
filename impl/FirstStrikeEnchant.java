package com.monsterhunter.enchants.impl;

import com.monsterhunter.enchants.api.CustomEnchant;
import com.monsterhunter.enchants.api.Rarity;
import org.bukkit.attribute.Attribute;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class FirstStrikeEnchant extends CustomEnchant {

    public FirstStrikeEnchant() {
        super("firststrike", "First Strike", Rarity.UNCOMMON, 1);
    }

    @Override
    public void onAttack(Player attacker, LivingEntity victim, int level, EntityDamageByEntityEvent event) {
        double maxHp = victim.getAttribute(Attribute.GENERIC_MAX_HEALTH).getValue();
        // Se o monstro está com vida cheia
        if (victim.getHealth() >= maxHp) {
            event.setDamage(event.getDamage() * 1.5); // +50% dano
        }
    }
}