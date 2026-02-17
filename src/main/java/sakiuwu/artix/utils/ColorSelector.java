package sakiuwu.artix.utils;

import sakiuwu.artix.ArtixClans;
import sakiuwu.artix.models.Clan;
import net.md_5.bungee.api.chat.ClickEvent;
import net.md_5.bungee.api.chat.ComponentBuilder;
import net.md_5.bungee.api.chat.HoverEvent;
import net.md_5.bungee.api.chat.TextComponent;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import java.util.LinkedHashMap;
import java.util.Map;

public class ColorSelector {
    private static final Map<String, String> CORES = new LinkedHashMap<>();
    
    static {
        CORES.put("Preto", "&0");
        CORES.put("Azul Escuro", "&1");
        CORES.put("Verde Escuro", "&2");
        CORES.put("Azul Turquesa", "&3");
        CORES.put("Vermelho Escuro", "&4");
        CORES.put("Roxo", "&5");
        CORES.put("Dourado", "&6");
        CORES.put("Cinza", "&7");
        CORES.put("Cinza Escuro", "&8");
        CORES.put("Azul", "&9");
        CORES.put("Verde", "&a");
        CORES.put("Aqua", "&b");
        CORES.put("Vermelho", "&c");
        CORES.put("Roxo Claro", "&d");
        CORES.put("Amarelo", "&e");
        CORES.put("Branco", "&f");
        CORES.put("Brasil", "&a[&eTAG&a]");
        CORES.put("Artix", "&b[&3TAG&b]");
        CORES.put("Cruzeiro", "&9[&fTAG&9]");
    }
    
    public static void openSelector(Player player, ArtixClans plugin) {
        Clan clan = plugin.getClanManager().getPlayerClan(player.getUniqueId());
        if (clan == null) { 
            player.sendMessage("§cVocê não está em um clan!"); 
            return; 
        }
        if (!clan.isLeader(player.getUniqueId())) { 
            player.sendMessage("§cApenas o líder pode mudar a cor da tag!"); 
            return; 
        }
        
        player.sendMessage("§aSuas cores de clan: ");
        
        StringBuilder mensagem = new StringBuilder();
        int count = 0;
        
        for (Map.Entry<String, String> cor : CORES.entrySet()) {
            String nomeCor = cor.getKey();
            String corCodigo = cor.getValue();
            
            String nomeColorido;
            if (nomeCor.equals("Brasil")) {
                nomeColorido = "§aBra§esil";
            } else if (nomeCor.equals("Artix")) {
                nomeColorido = "§bAr§3tix";
            } else if (nomeCor.equals("Cruzeiro")) {
                nomeColorido = "§9Cru§fzeiro";
            } else {
                nomeColorido = ChatColor.translateAlternateColorCodes('&', corCodigo + nomeCor);
            }
            
            mensagem.append(nomeColorido);
            count++;
            
            if (count < CORES.size()) {
                mensagem.append("§7, ");
            }
        }
        
        player.sendMessage(mensagem.toString());
        player.sendMessage("§7Clique em uma cor no chat acima para selecionar.");
    }
    
    public static void selectColor(Player player, String nomeCor, ArtixClans plugin) {
        Clan clan = plugin.getClanManager().getPlayerClan(player.getUniqueId());
        if (clan == null) { 
            player.sendMessage("§cVocê não está em um clan!"); 
            return; 
        }
        if (!clan.isLeader(player.getUniqueId())) { 
            player.sendMessage("§cApenas o líder pode mudar a cor da tag!"); 
            return; 
        }
        
        String codigoEncontrado = null;
        for (Map.Entry<String, String> entry : CORES.entrySet()) {
            if (entry.getKey().equalsIgnoreCase(nomeCor)) {
                codigoEncontrado = entry.getValue();
                break;
            }
        }
        
        if (codigoEncontrado == null) { 
            player.sendMessage("§cCor não encontrada!"); 
            return; 
        }
        
        String tag = clan.getTag();
        if (codigoEncontrado.contains("TAG")) {
            codigoEncontrado = codigoEncontrado.replace("TAG", tag);
        }
        
        clan.setTagColor(codigoEncontrado);
        plugin.getClanManager().updateTagColor(clan, codigoEncontrado);
        player.sendMessage("§aCor alterada com sucesso! Sua tag: " + clan.getDisplayTag());
        plugin.getTabExecutor().updateAllTags();
    }
    
    public static Map<String, String> getCores() { return CORES; }
}
