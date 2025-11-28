package com.monsterhunter.enchants.impl;

import com.monsterhunter.enchants.api.CustomEnchant;
import com.monsterhunter.enchants.api.Rarity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class AerialAceEnchant extends CustomEnchant {

    public AerialAceEnchant() {
        super("aerialace", "Aerial Ace", Rarity.UNCOMMON, 5);
    }

    @Override
    public void onAttack(Player attacker, LivingEntity victim, int level, EntityDamageByEntityEvent event) {
        // Se o jogador está caindo (Critico)
        if (attacker.getFallDistance() > 0 && !attacker.isOnGround()) {
            double bonus = level * 1.5; // Dano flat extra
            event.setDamage(event.getDamage() + bonus);
        }
    }
}