package com.monsterhunter.enchants.api;

import org.bukkit.ChatColor;

public enum Rarity {
    
    // Definição das Raridades: (Cor, Nome, Peso/Chance)
    COMMON(ChatColor.GRAY, "Comum", 10),         // Cinza (Mais fácil de achar)
    UNCOMMON(ChatColor.GREEN, "Incomum", 6),     // Verde
    RARE(ChatColor.AQUA, "Raro", 4),             // Azul Claro
    EPIC(ChatColor.LIGHT_PURPLE, "Épico", 2),    // Roxo Claro
    LEGENDARY(ChatColor.GOLD, "Lendário", 1);    // Dourado (Muito difícil)

    private final ChatColor color;
    private final String name;
    private final int weight;

    // Construtor do Enum
    Rarity(ChatColor color, String name, int weight) {
        this.color = color;
        this.name = name;
        this.weight = weight;
    }

    // Retorna a cor (Ex: ChatColor.GOLD)
    public ChatColor getColor() { 
        return color; 
    }

    // Retorna o nome bonito (Ex: "Lendário")
    public String getName() { 
        return name; 
    }

    // Retorna o peso (usado para cálculos de probabilidade no futuro)
    public int getWeight() { 
        return weight; 
    }
}