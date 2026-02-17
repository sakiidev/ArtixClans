package sakiuwu.artix.listeners;

import sakiuwu.artix.ArtixClans;
import sakiuwu.artix.models.Clan;
import sakiuwu.artix.utils.ColorSelector;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;

public class MenuListener implements Listener {
    private final ArtixClans plugin;
    public MenuListener(ArtixClans plugin) { this.plugin = plugin; }
    
    @EventHandler
    public void onClick(InventoryClickEvent event) {
        if (!(event.getWhoClicked() instanceof Player)) return;
        if (!event.getView().getTitle().equals("§8Selecionar Cor")) return;
        event.setCancelled(true);
        if (event.getCurrentItem() == null) return;
        Player player = (Player) event.getWhoClicked();
        String itemName = event.getCurrentItem().getItemMeta().getDisplayName();
        String corNome = org.bukkit.ChatColor.stripColor(itemName);
        Clan clan = plugin.getClanManager().getPlayerClan(player.getUniqueId());
        if (clan != null && clan.isLeader(player.getUniqueId())) {
            String corCodigo = ColorSelector.getCores().get(corNome);
            if (corCodigo != null) {
                if (corCodigo.contains("TAG")) {
                    corCodigo = corCodigo.replace("TAG", clan.getTag());
                }
                clan.setTagColor(corCodigo);
                plugin.getClanManager().updateTagColor(clan, corCodigo);
                player.sendMessage("§aCor alterada para: " + corNome);
                plugin.getTabExecutor().updateAllTags();
            }
        }
        player.closeInventory();
    }
}
