package com.monsterhunter.enchants.impl;

import com.monsterhunter.enchants.api.CustomEnchant;
import com.monsterhunter.enchants.api.Rarity;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.inventory.ItemStack;

public class DisarmEnchant extends CustomEnchant {

    public DisarmEnchant() {
        super("disarm", "Disarm", Rarity.LEGENDARY, 1);
    }

    @Override
    public void onAttack(Player attacker, LivingEntity victim, int level, EntityDamageByEntityEvent event) {
        if (Math.random() < 0.03) { // 3% de chance (muito raro pra não ser irritante)
            ItemStack held = victim.getEquipment().getItemInMainHand();
            
            if (held != null && held.getType() != Material.AIR) {
                victim.getWorld().dropItemNaturally(victim.getLocation(), held);
                victim.getEquipment().setItemInMainHand(null);
                
                victim.getWorld().playSound(victim.getLocation(), Sound.ITEM_SHIELD_BREAK, 1f, 1f);
                attacker.sendMessage("§eVocê desarmou o inimigo!");
            }
        }
    }
}