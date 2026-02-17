package sakiuwu.artix.utils;

import sakiuwu.artix.ArtixClans;
import sakiuwu.artix.models.Clan;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;

public class TabCommandExecutor {
    private final ArtixClans plugin;
    
    public TabCommandExecutor(ArtixClans plugin) { this.plugin = plugin; }
    
    public void setPlayerTag(Player player) {
        if (player == null) return;
        Clan clan = plugin.getClanManager().getPlayerClan(player.getUniqueId());
        if (clan != null) {
            String tag = clan.getFormattedTag();
            String coloredTag = ChatColor.translateAlternateColorCodes('&', tag);
            String suffix = " " + tag;
            String command = "tab player " + player.getName() + " tabsuffix " + suffix;
            Bukkit.dispatchCommand(Bukkit.getConsoleSender(), command);
            try {
                player.setDisplayName(player.getName() + " " + coloredTag);
                player.setPlayerListName(player.getName() + " " + coloredTag);
            } catch (Exception e) {}
        } else {
            String command = "tab player " + player.getName() + " tabsuffix &f";
            Bukkit.dispatchCommand(Bukkit.getConsoleSender(), command);
            try {
                player.setDisplayName(player.getName());
                player.setPlayerListName(player.getName());
            } catch (Exception e) {}
        }
    }
    
    public void removePlayerTag(Player player) {
        if (player == null) return;
        String command = "tab player " + player.getName() + " tabsuffix &f";
        Bukkit.dispatchCommand(Bukkit.getConsoleSender(), command);
        try {
            player.setDisplayName(player.getName());
            player.setPlayerListName(player.getName());
        } catch (Exception e) {}
    }
    
    public void updateAllTags() {
        for (Player player : Bukkit.getOnlinePlayers()) {
            setPlayerTag(player);
        }
    }
    
    public void updateWithDelay(Player player, long delay) {
        new BukkitRunnable() {
            @Override
            public void run() { setPlayerTag(player); }
        }.runTaskLater(plugin, delay);
    }
}
