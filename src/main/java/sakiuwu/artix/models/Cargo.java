package sakiuwu.artix.models;

import java.util.*;

public class Cargo {
    private String name;
    private String prefix;
    private List<String> permissions;
    
    public Cargo(String name, String prefix) {
        this.name = name;
        this.prefix = prefix;
        this.permissions = new ArrayList<>();
    }
    
    public String getName() { return name; }
    public String getPrefix() { return prefix; }
    public List<String> getPermissions() { return permissions; }
    
    public void addPermission(String permission) {
        if (!permissions.contains(permission)) {
            permissions.add(permission);
        }
    }
    
    public void addPermissions(List<String> perms) {
        for (String perm : perms) {
            addPermission(perm);
        }
    }
    
    public boolean hasPermission(String permission) {
        return permissions.contains(permission);
    }
}
