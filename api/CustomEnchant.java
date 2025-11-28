package com.monsterhunter.enchants.api;

import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityShootBowEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.entity.Player;
import org.bukkit.entity.LivingEntity;

public abstract class CustomEnchant {

    private final String id;
    private final String name;
    private final Rarity rarity;
    private final int maxLevel;

    // Construtor: Todo encantamento precisa definir isso ao ser criado
    public CustomEnchant(String id, String name, Rarity rarity, int maxLevel) {
        this.id = id;
        this.name = name;
        this.rarity = rarity;
        this.maxLevel = maxLevel;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public Rarity getRarity() { return rarity; }
    public int getMaxLevel() { return maxLevel; }

    // Retorna o nome formatado com a cor da raridade (Ex: "§6Geobreaker")
    public String getDisplayName() {
        return rarity.getColor() + name;
    }

    // =========================================================================
    // MÉTODOS "GANCHO" (HOOKS)
    // Os encantamentos sobrescrevem apenas o que precisam.
    // =========================================================================

    // Acionado quando bate em alguém (Espadas/Machados)
    public void onAttack(Player attacker, LivingEntity victim, int level, EntityDamageByEntityEvent event) {}

    // Acionado quando quebra bloco (Picaretas/Pás/Machados/Enxadas)
    public void onBlockBreak(Player player, int level, BlockBreakEvent event) {}

    // Acionado quando atira flecha (Arcos/Bestas)
    public void onShoot(Player shooter, int level, EntityShootBowEvent event) {}

    // Acionado quando clica com botão direito (Botão de pânico/Magias)
    public void onInteract(Player player, int level, PlayerInteractEvent event) {}
    
    // Acionado a cada X segundos para armaduras (Efeitos passivos)
    public void onArmorTick(Player player, int level) {}
}