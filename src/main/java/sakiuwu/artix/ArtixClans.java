package sakiuwu.artix;

import org.bukkit.plugin.java.JavaPlugin;
import sakiuwu.artix.commands.ClanCommand;
import sakiuwu.artix.managers.ClanManager;
import sakiuwu.artix.managers.ConfigManager;
import sakiuwu.artix.listeners.PlayerListener;
import sakiuwu.artix.listeners.MenuListener;
import sakiuwu.artix.menu.MenuManager;
import sakiuwu.artix.utils.TabCommandExecutor;

public class ArtixClans extends JavaPlugin {
    private static ArtixClans instance;
    private ClanManager clanManager;
    private ConfigManager configManager;
    private MenuManager menuManager;
    private TabCommandExecutor tabExecutor;
    
    @Override
    public void onEnable() {
        instance = this;
        System.out.println("\u001B[34m[ArtixClans] Feito com \uD83D\uDD39 pela ArtixDevelopments\u001B[0m");
        saveDefaultConfig();
        this.configManager = new ConfigManager(this);
        this.clanManager = new ClanManager(this);
        this.menuManager = new MenuManager(this);
        this.tabExecutor = new TabCommandExecutor(this);
        getCommand("clan").setExecutor(new ClanCommand(this));
        getCommand("clan").setTabCompleter(new ClanCommand(this));
        getServer().getPluginManager().registerEvents(new PlayerListener(this), this);
        getServer().getPluginManager().registerEvents(new MenuListener(this), this);
        if (getServer().getPluginManager().getPlugin("TAB") != null) {
            getServer().getScheduler().runTaskLater(this, () -> {
                tabExecutor.updateAllTags();
            }, 60L);
        }
    }
    
    @Override
    public void onDisable() {
        if (clanManager != null) {
            clanManager.saveAll();
        }
    }
    
    public static ArtixClans getInstance() { return instance; }
    public ClanManager getClanManager() { return clanManager; }
    public ConfigManager getConfigManager() { return configManager; }
    public MenuManager getMenuManager() { return menuManager; }
    public TabCommandExecutor getTabExecutor() { return tabExecutor; }
}
