package com.monsterhunter.enchants;

import com.monsterhunter.enchants.api.CustomEnchant;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityShootBowEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class EnchantManager implements Listener {

    private final Main plugin;
    // Aqui guardamos todos os encantamentos registrados (Ex: "blast" -> BlastEnchant)
    private final Map<String, CustomEnchant> enchants = new HashMap<>();

    public EnchantManager(Main plugin) {
        this.plugin = plugin;
    }

    // Registra um novo encantamento no sistema
    public void register(CustomEnchant enchant) {
        enchants.put(enchant.getId(), enchant);
    }

    // Pega um encantamento pelo ID (usado no comando /mhenchant)
    public CustomEnchant getEnchant(String id) {
        return enchants.get(id.toLowerCase());
    }

    // Retorna todos os encantamentos (para listas ou tab completion)
    public Collection<CustomEnchant> getAllEnchants() {
        return enchants.values();
    }

    // =========================================================================
    // EVENTO DE COMBATE (ESPADAS / MACHADOS)
    // =========================================================================
    @EventHandler
    public void onHit(EntityDamageByEntityEvent event) {
        // Só nos importamos se quem bateu for um Player
        if (!(event.getDamager() instanceof Player)) return;
        // Só nos importamos se quem apanhou for uma entidade viva (Monstro/Player)
        if (!(event.getEntity() instanceof LivingEntity)) return;

        Player player = (Player) event.getDamager();
        ItemStack item = player.getInventory().getItemInMainHand();

        // Verifica se o item tem meta
        if (item == null || item.getItemMeta() == null) return;

        // VERIFICAÇÃO INTELIGENTE:
        // Em vez de rodar 50 ifs, rodamos apenas os encantamentos que o item TEM.
        PersistentDataContainer container = item.getItemMeta().getPersistentDataContainer();

        for (CustomEnchant enchant : enchants.values()) {
            NamespacedKey key = new NamespacedKey(plugin, "mh_" + enchant.getId());

            // Se o item tem a tag desse encantamento específico
            if (container.has(key, PersistentDataType.INTEGER)) {
                int level = container.get(key, PersistentDataType.INTEGER);
                
                // Chama a lógica do encantamento
                enchant.onAttack(player, (LivingEntity) event.getEntity(), level, event);
            }
        }
    }

    // =========================================================================
    // EVENTO DE MINERAÇÃO (PICARETAS / PÁS / ENXADAS)
    // =========================================================================
    @EventHandler
    public void onBreak(BlockBreakEvent event) {
        if (event.isCancelled()) return;

        Player player = event.getPlayer();
        ItemStack item = player.getInventory().getItemInMainHand();

        if (item == null || item.getItemMeta() == null) return;

        PersistentDataContainer container = item.getItemMeta().getPersistentDataContainer();

        for (CustomEnchant enchant : enchants.values()) {
            NamespacedKey key = new NamespacedKey(plugin, "mh_" + enchant.getId());

            if (container.has(key, PersistentDataType.INTEGER)) {
                int level = container.get(key, PersistentDataType.INTEGER);
                
                // Chama a lógica de mineração
                enchant.onBlockBreak(player, level, event);
            }
        }
    }

    // =========================================================================
    // EVENTO DE ARQUEARIA (ARCOS / BESTAS)
    // =========================================================================
    @EventHandler
    public void onShoot(EntityShootBowEvent event) {
        if (event.isCancelled()) return;
        if (!(event.getEntity() instanceof Player)) return;

        Player player = (Player) event.getEntity();
        ItemStack bow = event.getBow();

        if (bow == null || bow.getItemMeta() == null) return;

        PersistentDataContainer container = bow.getItemMeta().getPersistentDataContainer();

        for (CustomEnchant enchant : enchants.values()) {
            NamespacedKey key = new NamespacedKey(plugin, "mh_" + enchant.getId());

            if (container.has(key, PersistentDataType.INTEGER)) {
                int level = container.get(key, PersistentDataType.INTEGER);
                
                // Chama a lógica de tiro
                enchant.onShoot(player, level, event);
            }
        }
    }
}