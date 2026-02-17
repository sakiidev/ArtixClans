package sakiuwu.artix.managers;

import sakiuwu.artix.ArtixClans;
import sakiuwu.artix.models.Clan;
import com.google.gson.*;
import org.bukkit.entity.Player;
import java.io.*;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class ClanManager {
    private final ArtixClans plugin;
    private final Map<String, Clan> clans;
    private final Map<UUID, String> playerClans;
    private final File dataFolder;
    private final Gson gson;
    
    public ClanManager(ArtixClans plugin) {
        this.plugin = plugin;
        this.clans = new ConcurrentHashMap<>();
        this.playerClans = new ConcurrentHashMap<>();
        this.dataFolder = new File(plugin.getDataFolder(), "clans");
        this.gson = new Gson();
        if (!dataFolder.exists()) { dataFolder.mkdirs(); }
        loadAll();
    }
    
    public void loadAll() {
        File[] files = dataFolder.listFiles((dir, name) -> name.endsWith(".json"));
        if (files == null) return;
        for (File file : files) {
            try (FileReader reader = new FileReader(file)) {
                JsonObject json = new JsonParser().parse(reader).getAsJsonObject();
                String name = json.get("name").getAsString();
                String tag = json.get("tag").getAsString().toUpperCase();
                String tagColor = json.get("tagColor").getAsString();
                UUID leader = UUID.fromString(json.get("leader").getAsString());
                Clan clan = new Clan(name, tag, leader);
                clan.setTagColor(tagColor);
                JsonObject members = json.getAsJsonObject("members");
                for (Map.Entry<String, JsonElement> entry : members.entrySet()) {
                    UUID uuid = UUID.fromString(entry.getKey());
                    String cargo = entry.getValue().getAsString();
                    clan.getMembers().put(uuid, cargo);
                    playerClans.put(uuid, name);
                }
                clans.put(name.toLowerCase(), clan);
            } catch (Exception e) {}
        }
    }
    
    public void saveAll() {
        for (Clan clan : clans.values()) {
            saveClan(clan);
        }
    }
    
    public void saveClan(Clan clan) {
        try {
            JsonObject json = new JsonObject();
            json.addProperty("name", clan.getName());
            json.addProperty("tag", clan.getTag().toUpperCase());
            json.addProperty("tagColor", clan.getTagColor());
            json.addProperty("leader", clan.getLeader().toString());
            JsonObject members = new JsonObject();
            for (Map.Entry<UUID, String> entry : clan.getMembers().entrySet()) {
                members.addProperty(entry.getKey().toString(), entry.getValue());
            }
            json.add("members", members);
            File file = new File(dataFolder, clan.getName().toLowerCase() + ".json");
            try (FileWriter writer = new FileWriter(file)) {
                writer.write(gson.toJson(json));
            }
        } catch (IOException e) {}
    }
    
    public boolean createClan(String name, String tag, Player leader) {
        if (clans.containsKey(name.toLowerCase())) { return false; }
        if (playerClans.containsKey(leader.getUniqueId())) { return false; }
        tag = tag.toUpperCase();
        Clan clan = new Clan(name, tag, leader.getUniqueId());
        clans.put(name.toLowerCase(), clan);
        playerClans.put(leader.getUniqueId(), name);
        saveClan(clan);
        return true;
    }
    
    public boolean deleteClan(String name) {
        Clan clan = clans.get(name.toLowerCase());
        if (clan == null) return false;
        for (UUID member : clan.getMembers().keySet()) {
            playerClans.remove(member);
        }
        clans.remove(name.toLowerCase());
        File file = new File(dataFolder, name.toLowerCase() + ".json");
        if (file.exists()) { file.delete(); }
        return true;
    }
    
    public Clan getClan(String name) { return clans.get(name.toLowerCase()); }
    public Clan getPlayerClan(UUID playerId) {
        String clanName = playerClans.get(playerId);
        if (clanName == null) return null;
        return clans.get(clanName.toLowerCase());
    }
    public boolean isInClan(UUID playerId) { return playerClans.containsKey(playerId); }
    
    public void addPlayerToClan(UUID playerId, Clan clan, String cargo) {
        clan.addMember(playerId, cargo);
        playerClans.put(playerId, clan.getName());
        saveClan(clan);
    }
    
    public void removePlayerFromClan(UUID playerId) {
        Clan clan = getPlayerClan(playerId);
        if (clan != null) {
            clan.removeMember(playerId);
            playerClans.remove(playerId);
            saveClan(clan);
        }
    }
    
    public void updateTagColor(Clan clan, String color) {
        clan.setTagColor(color);
        saveClan(clan);
    }
    
    public Collection<Clan> getAllClans() { return clans.values(); }
}
