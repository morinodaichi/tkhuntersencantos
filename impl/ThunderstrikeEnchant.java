package com.monsterhunter.enchants.impl;

import com.monsterhunter.enchants.api.CustomEnchant;
import com.monsterhunter.enchants.api.Rarity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class ThunderstrikeEnchant extends CustomEnchant {

    public ThunderstrikeEnchant() {
        super("thunderstrike", "Thunderstrike", Rarity.RARE, 2);
    }

    @Override
    public void onAttack(Player attacker, LivingEntity victim, int level, EntityDamageByEntityEvent event) {
        if (Math.random() < (0.15 * level)) { // 15% a 30% chance
            victim.getWorld().strikeLightning(victim.getLocation());
        }
    }
}