package sakiuwu.artix.menu;

import sakiuwu.artix.ArtixClans;
import sakiuwu.artix.utils.ColorSelector;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import java.util.Arrays;

public class MenuManager {
    private final ArtixClans plugin;
    
    public MenuManager(ArtixClans plugin) { 
        this.plugin = plugin; 
    }
    
    public void openColorSelector(Player player) {
        Inventory inv = Bukkit.createInventory(null, 18, "§8Selecionar Cor");
        int slot = 0;
        for (String corNome : ColorSelector.getCores().keySet()) {
            ItemStack item = getWoolItem(corNome);
            inv.setItem(slot, item);
            slot++;
        }
        player.openInventory(inv);
    }
    
    private ItemStack getWoolItem(String corNome) {
        ItemStack item;
        try {
            // Para versões 1.13+
            item = new ItemStack(Material.valueOf("LEGACY_WOOL"), 1);
        } catch (IllegalArgumentException e) {
            try {
                // Para versões 1.12-
                item = new ItemStack(Material.valueOf("WOOL"), 1);
            } catch (IllegalArgumentException ex) {
                // Fallback para qualquer versão
                item = new ItemStack(Material.STONE, 1);
            }
        }
        
        item.setDurability((short) getWoolData(corNome));
        ItemMeta meta = item.getItemMeta();
        meta.setDisplayName("§f" + corNome);
        meta.setLore(Arrays.asList("§7Clique para selecionar"));
        item.setItemMeta(meta);
        return item;
    }
    
    private int getWoolData(String corNome) {
        switch (corNome) {
            case "Preto": return 15;
            case "Azul Escuro": return 11;
            case "Verde Escuro": return 13;
            case "Azul Turquesa": return 9;
            case "Vermelho Escuro": return 14;
            case "Roxo": return 10;
            case "Dourado": return 1;
            case "Cinza": return 8;
            case "Cinza Escuro": return 7;
            case "Azul": return 3;
            case "Verde": return 5;
            case "Aqua": return 3;
            case "Vermelho": return 14;
            case "Roxo Claro": return 2;
            case "Amarelo": return 4;
            case "Branco": return 0;
            default: return 0;
        }
    }
}
