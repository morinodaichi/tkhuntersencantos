package com.monsterhunter.enchants.commands;

import com.monsterhunter.enchants.Main;
import com.monsterhunter.enchants.api.CustomEnchant;
import org.bukkit.ChatColor;
import org.bukkit.NamespacedKey;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class GiveEnchantCommand implements CommandExecutor, TabCompleter {

    private final Main plugin;

    public GiveEnchantCommand(Main plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage("§cApenas jogadores podem usar este comando.");
            return true;
        }

        Player player = (Player) sender;

        // Permissão (opcional, mas bom ter)
        if (!player.hasPermission("mhenchant.admin")) {
            player.sendMessage("§cVocê não tem permissão para usar feitiços proibidos.");
            return true;
        }

        // Valida argumentos: /mhenchant <id> <nivel>
        if (args.length < 1) {
            player.sendMessage("§cUso correto: /mhenchant <id> [nível]");
            return true;
        }

        String enchantId = args[0].toLowerCase();
        int level = 1;

        if (args.length >= 2) {
            try {
                level = Integer.parseInt(args[1]);
            } catch (NumberFormatException e) {
                player.sendMessage("§cNível inválido. Use um número.");
                return true;
            }
        }

        // Busca o encantamento no Manager
        CustomEnchant enchant = plugin.getManager().getEnchant(enchantId);
        if (enchant == null) {
            player.sendMessage("§cEncantamento '" + enchantId + "' não encontrado.");
            return true;
        }

        // Verifica o item na mão
        ItemStack item = player.getInventory().getItemInMainHand();
        if (item == null || item.getType().isAir()) {
            player.sendMessage("§cSegure um item para encantar!");
            return true;
        }

        applyEnchant(item, enchant, level);
        player.sendMessage("§aSucesso! Aplicado " + enchant.getDisplayName() + " " + level + "§a ao item.");

        return true;
    }

    // Método mágico que aplica o NBT e arruma a Lore visualmente
    private void applyEnchant(ItemStack item, CustomEnchant enchant, int level) {
        ItemMeta meta = item.getItemMeta();
        NamespacedKey key = new NamespacedKey(plugin, "mh_" + enchant.getId());

        // 1. Aplica a tag técnica (PDC)
        meta.getPersistentDataContainer().set(key, PersistentDataType.INTEGER, level);

        // 2. Atualiza a Lore (Texto visual)
        List<String> lore = meta.hasLore() ? meta.getLore() : new ArrayList<>();
        
        // Remove linha antiga desse encantamento se existir (para não duplicar)
        lore.removeIf(line -> line.contains(enchant.getDisplayName()));

        // Adiciona a nova linha
        lore.add(enchant.getDisplayName() + " " + toRoman(level));
        
        meta.setLore(lore);
        item.setItemMeta(meta);
    }

    // Utilitário para números romanos
    private String toRoman(int n) {
        return switch (n) {
            case 1 -> "I";
            case 2 -> "II";
            case 3 -> "III";
            case 4 -> "IV";
            case 5 -> "V";
            default -> String.valueOf(n);
        };
    }

    // Tab Completer (Sugestões ao digitar)
    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String alias, String[] args) {
        if (args.length == 1) {
            // Sugere os IDs dos encantamentos registrados
            return plugin.getManager().getAllEnchants().stream()
                    .map(CustomEnchant::getId)
                    .collect(Collectors.toList());
        }
        if (args.length == 2) {
            // Sugere níveis
            return List.of("1", "2", "3", "4", "5");
        }
        return null;
    }
}