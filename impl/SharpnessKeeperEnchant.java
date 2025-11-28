package com.monsterhunter.enchants.impl;

import com.monsterhunter.enchants.api.CustomEnchant;
import com.monsterhunter.enchants.api.Rarity;
import org.bukkit.Sound;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.Damageable;

public class SharpnessKeeperEnchant extends CustomEnchant {

    public SharpnessKeeperEnchant() {
        super("sharpnesskeeper", "Sharpness Keeper", Rarity.EPIC, 3);
    }

    @Override
    public void onAttack(Player attacker, LivingEntity victim, int level, EntityDamageByEntityEvent event) {
        // 20% a 60% de chance de REPARAR a arma ao bater
        if (Math.random() < (0.2 * level)) {
            ItemStack item = attacker.getInventory().getItemInMainHand();
            if (item.getItemMeta() instanceof Damageable) {
                Damageable meta = (Damageable) item.getItemMeta();
                if (meta.hasDamage()) {
                    meta.setDamage(meta.getDamage() - 1); // Repara 1 ponto
                    item.setItemMeta(meta);
                    // Som de bigorna sutil
                    attacker.playSound(attacker.getLocation(), Sound.BLOCK_ANVIL_USE, 0.5f, 2f);
                }
            }
        }
    }
}