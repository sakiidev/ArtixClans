package sakiuwu.artix.models;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import java.util.*;

public class Clan {
    private String name;
    private String tag;
    private String tagColor;
    private UUID leader;
    private Map<UUID, String> members;
    private Map<String, Cargo> cargos;
    private long creationDate;
    
    public Clan(String name, String tag, UUID leader) {
        this.name = name;
        if (tag.length() > 6) { tag = tag.substring(0, 6); }
        this.tag = tag.toUpperCase();
        this.tagColor = "&7";
        this.leader = leader;
        this.members = new HashMap<>();
        this.cargos = new HashMap<>();
        this.creationDate = System.currentTimeMillis();
        members.put(leader, "Líder");
        createDefaultCargos();
    }
    
    private void createDefaultCargos() {
        Cargo lider = new Cargo("Líder", "&4&l");
        lider.addPermission("*");
        cargos.put("Líder", lider);
        Cargo membro = new Cargo("Membro", "&7");
        membro.addPermission("entrar");
        cargos.put("Membro", membro);
    }
    
    public String getName() { return name; }
    public String getTag() { return tag; }
    public String getTagColor() { return tagColor; }
    public void setTagColor(String color) { this.tagColor = color; }
    public UUID getLeader() { return leader; }
    public void setLeader(UUID leader) { this.leader = leader; }
    public Map<UUID, String> getMembers() { return members; }
    public Map<String, Cargo> getCargos() { return cargos; }
    
    public String getFormattedTag() {
        if (tagColor.contains("TAG")) {
            return processGradient(tagColor, tag);
        } else if (tagColor.contains("[")) {
            return tagColor;
        } else {
            return tagColor + "[" + tag + "]";
        }
    }
    
    private String processGradient(String gradient, String tag) {
        String[] parts = gradient.split("TAG");
        if (parts.length == 2) {
            String left = parts[0];
            String right = parts[1];
            int meio = tag.length() / 2;
            String primeiraMetade = tag.substring(0, meio);
            String segundaMetade = tag.substring(meio);
            return left + primeiraMetade + right + segundaMetade;
        }
        return gradient.replace("TAG", tag);
    }
    
    public String getDisplayTag() {
        return ChatColor.translateAlternateColorCodes('&', getFormattedTag());
    }
    
    public boolean isLeader(UUID playerId) { return leader.equals(playerId); }
    public boolean isMember(UUID playerId) { return members.containsKey(playerId); }
    public void addMember(UUID playerId, String cargo) { members.put(playerId, cargo); }
    public void removeMember(UUID playerId) { members.remove(playerId); }
    public String getPlayerCargo(UUID playerId) { return members.get(playerId); }
    
    public boolean hasPermission(UUID playerId, String permission) {
        String cargoName = members.get(playerId);
        if (cargoName == null) return false;
        Cargo cargo = cargos.get(cargoName);
        return cargo != null && (cargo.hasPermission("*") || cargo.hasPermission(permission));
    }
    
    public void createCargo(String name, String prefix, List<String> permissions) {
        Cargo cargo = new Cargo(name, prefix);
        cargo.addPermissions(permissions);
        cargos.put(name, cargo);
    }
    
    public int getOnlineCount() {
        return (int) members.keySet().stream()
                .map(Bukkit::getPlayer)
                .filter(p -> p != null && p.isOnline())
                .count();
    }
    
    public List<Player> getOnlineMembers() {
        List<Player> online = new ArrayList<>();
        for (UUID uuid : members.keySet()) {
            Player player = Bukkit.getPlayer(uuid);
            if (player != null && player.isOnline()) {
                online.add(player);
            }
        }
        return online;
    }
}
