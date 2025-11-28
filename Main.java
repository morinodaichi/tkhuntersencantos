package com.monsterhunter.enchants;

import com.monsterhunter.enchants.commands.GiveEnchantCommand;
import com.monsterhunter.enchants.impl.*; // <-- Isso puxa todos os seus encantamentos da pasta impl
import org.bukkit.plugin.java.JavaPlugin;

public class Main extends JavaPlugin {

    private static Main instance;
    private EnchantManager manager;

    @Override
    public void onEnable() {
        // 1. Instância Singleton
        instance = this;

        // 2. Configurações básicas
        saveDefaultConfig();

        // 3. Inicializa o "Cérebro"
        manager = new EnchantManager(this);
        
        // 4. Registra os Eventos
        getServer().getPluginManager().registerEvents(manager, this);

        // 5. Registra o comando (Ainda vamos criar o arquivo GiveEnchantCommand)
        if (getCommand("mhenchant") != null) {
            getCommand("mhenchant").setExecutor(new GiveEnchantCommand(this));
        }

        // =======================================================================
        // ÁREA DE REGISTRO: GRUPO 1 (ARMAS MELEE)
        // =======================================================================
        
        // Ailments (Status)
        manager.register(new BlastEnchant());
        manager.register(new VenomEnchant());
        manager.register(new ParalysisEnchant());
        manager.register(new FrostbiteEnchant());
        manager.register(new ThunderstrikeEnchant());

        // Combat Tech (Condicional)
        manager.register(new BackstabEnchant());
        manager.register(new AerialAceEnchant());
        manager.register(new FirstStrikeEnchant());
        manager.register(new ExecutionerEnchant());
        manager.register(new GiantSlayerEnchant());

        // Utility (Sobrevivência/Especial)
        manager.register(new VampirismEnchant());
        manager.register(new WhirlwindEnchant());
        manager.register(new ArmorPierceEnchant());
        manager.register(new DisarmEnchant());
        manager.register(new SharpnessKeeperEnchant());

        // =======================================================================

        getLogger().info("⚔️ [MH Enchants] Caçada iniciada! 15 Encantamentos de Combate carregados.");
    }

    @Override
    public void onDisable() {
        getLogger().info("⚔️ [MH Enchants] Plugin desligado.");
    }

    public static Main getInstance() {
        return instance;
    }

    public EnchantManager getManager() {
        return manager;
    }
}