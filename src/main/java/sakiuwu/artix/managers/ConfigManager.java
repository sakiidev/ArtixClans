package sakiuwu.artix.managers;

import sakiuwu.artix.ArtixClans;
import org.bukkit.ChatColor;
import org.bukkit.configuration.file.FileConfiguration;

public class ConfigManager {
    private final ArtixClans plugin;
    private FileConfiguration config;
    
    public ConfigManager(ArtixClans plugin) {
        this.plugin = plugin;
        this.config = plugin.getConfig();
    }
    
    public String getMessage(String path) {
        String message = config.getString("messages." + path, "&cMensagem não encontrada: " + path);
        return ChatColor.translateAlternateColorCodes('&', message);
    }
    
    public String getPrefix() {
        return ChatColor.translateAlternateColorCodes('&', config.getString("messages.prefix", "&8[&bArtixClans&8] &r"));
    }
    
    public void reload() {
        plugin.reloadConfig();
        this.config = plugin.getConfig();
    }
}
