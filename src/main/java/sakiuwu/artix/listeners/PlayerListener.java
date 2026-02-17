package sakiuwu.artix.listeners;

import sakiuwu.artix.ArtixClans;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;

public class PlayerListener implements Listener {
    private final ArtixClans plugin;
    public PlayerListener(ArtixClans plugin) { this.plugin = plugin; }
    
    @EventHandler
    public void onJoin(PlayerJoinEvent event) {
        Player player = event.getPlayer();
        Bukkit.getScheduler().runTaskLater(plugin, () -> {
            plugin.getTabExecutor().setPlayerTag(player);
        }, 20L);
    }
}
