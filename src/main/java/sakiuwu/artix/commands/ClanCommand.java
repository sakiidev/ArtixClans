package sakiuwu.artix.commands;

import sakiuwu.artix.ArtixClans;
import sakiuwu.artix.models.Clan;
import sakiuwu.artix.utils.ColorSelector;
import org.bukkit.Bukkit;
import org.bukkit.command.*;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import java.util.*;
import java.util.stream.Collectors;

public class ClanCommand implements CommandExecutor, TabCompleter {
    private final ArtixClans plugin;
    
    public ClanCommand(ArtixClans plugin) { this.plugin = plugin; }
    
    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage("§cApenas jogadores podem usar este comando!");
            return true;
        }
        Player player = (Player) sender;
        Plugin tab = Bukkit.getPluginManager().getPlugin("TAB");
        if (tab == null) {
            player.sendMessage("§c❌ O plugin TAB não está instalado!");
            return true;
        }
        if (args.length == 0) {
            sendHelp(player);
            return true;
        }
        switch (args[0].toLowerCase()) {
            case "create":
                if (args.length < 3) { player.sendMessage("§cUse: /clan create <nome> <tag> (max 6 caracteres)"); return true; }
                if (args[2].length() > 6) { player.sendMessage("§cA tag deve ter no máximo 6 caracteres!"); return true; }
                cmdCreate(player, args[1], args[2]); break;
            case "cortag":
                cmdColorTag(player, args); break;
            case "invite":
                if (args.length < 2) { player.sendMessage("§cUse: /clan invite <jogador>"); return true; }
                cmdInvite(player, args[1]); break;
            case "apagar":
                cmdDelete(player); break;
            case "promover":
                if (args.length < 2) { player.sendMessage("§cUse: /clan promover <jogador>"); return true; }
                cmdPromote(player, args[1]); break;
            case "transferir":
                if (args.length < 2) { player.sendMessage("§cUse: /clan transferir <jogador>"); return true; }
                cmdTransfer(player, args[1]); break;
            case "expulsar":
                if (args.length < 2) { player.sendMessage("§cUse: /clan expulsar <jogador>"); return true; }
                cmdKick(player, args[1]); break;
            case "cargo":
                if (args.length < 4 || !args[1].equals("criar")) { player.sendMessage("§cUse: /clan cargo criar <nome> <perm1,perm2>"); return true; }
                cmdCargoCreate(player, args[2], args[3]); break;
            case "sair":
                cmdSair(player); break;
            case "aceitar":
                if (args.length < 2) { player.sendMessage("§cUse: /clan aceitar <clan>"); return true; }
                cmdAceitar(player, args[1]); break;
            case "forcar":
                plugin.getTabExecutor().setPlayerTag(player);
                player.sendMessage("§a✅ Tag atualizada!"); break;
            default:
                sendHelp(player); break;
        }
        return true;
    }
    
    private void cmdCreate(Player p, String nome, String tag) {
        tag = tag.toUpperCase();
        if (plugin.getClanManager().isInClan(p.getUniqueId())) { p.sendMessage("§cVocê já está em um clan!"); return; }
        if (plugin.getClanManager().createClan(nome, tag, p)) {
            p.sendMessage("§a✅ Clan §f" + nome + " §acriado com sucesso!");
            p.sendMessage("§aSua tag: " + plugin.getClanManager().getPlayerClan(p.getUniqueId()).getDisplayTag());
            plugin.getTabExecutor().setPlayerTag(p);
        } else { p.sendMessage("§c❌ Nome já utilizado!"); }
    }
    
    private void cmdColorTag(Player p, String[] args) {
        Clan clan = plugin.getClanManager().getPlayerClan(p.getUniqueId());
        if (clan == null) { p.sendMessage("§cVocê não está em um clan!"); return; }
        if (!clan.isLeader(p.getUniqueId())) { p.sendMessage("§cApenas o líder pode mudar a cor da tag!"); return; }
        if (args.length == 1) {
            ColorSelector.openSelector(p, plugin);
        } else {
            String corNome = String.join(" ", Arrays.copyOfRange(args, 1, args.length));
            ColorSelector.selectColor(p, corNome, plugin);
        }
    }
    
    private void cmdInvite(Player p, String targetName) {
        Clan clan = plugin.getClanManager().getPlayerClan(p.getUniqueId());
        if (clan == null) { p.sendMessage("§cVocê não está em um clan!"); return; }
        if (!clan.hasPermission(p.getUniqueId(), "convidar") && !clan.isLeader(p.getUniqueId())) { p.sendMessage("§cVocê não tem permissão!"); return; }
        Player target = Bukkit.getPlayer(targetName);
        if (target == null) { p.sendMessage("§cJogador não encontrado!"); return; }
        if (plugin.getClanManager().isInClan(target.getUniqueId())) { p.sendMessage("§cJogador já está em um clan!"); return; }
        p.sendMessage("§a📨 Convite enviado para §f" + target.getName());
        target.sendMessage("§a📨 Você foi convidado para §f" + clan.getName() + " §a[" + clan.getTag() + "]");
        target.sendMessage("§aUse §f/clan aceitar " + clan.getName() + " §apara entrar!");
    }
    
    private void cmdAceitar(Player p, String clanName) {
        if (plugin.getClanManager().isInClan(p.getUniqueId())) { p.sendMessage("§cVocê já está em um clan!"); return; }
        Clan clan = plugin.getClanManager().getClan(clanName);
        if (clan == null) { p.sendMessage("§cClan não encontrado!"); return; }
        plugin.getClanManager().addPlayerToClan(p.getUniqueId(), clan, "Membro");
        p.sendMessage("§a✅ Você entrou no clan §f" + clan.getName() + " §a[" + clan.getTag() + "]");
        plugin.getTabExecutor().setPlayerTag(p);
        for (Player member : clan.getOnlineMembers()) {
            if (!member.equals(p)) { member.sendMessage("§a✅ " + p.getName() + " entrou no clan!"); }
        }
    }
    
    private void cmdSair(Player p) {
        Clan clan = plugin.getClanManager().getPlayerClan(p.getUniqueId());
        if (clan == null) { p.sendMessage("§cVocê não está em um clan!"); return; }
        if (clan.isLeader(p.getUniqueId())) { p.sendMessage("§cO líder não pode sair! Use /clan apagar ou /clan transferir"); return; }
        plugin.getClanManager().removePlayerFromClan(p.getUniqueId());
        p.sendMessage("§c👋 Você saiu do clan!");
        plugin.getTabExecutor().removePlayerTag(p);
        for (Player member : clan.getOnlineMembers()) {
            member.sendMessage("§c" + p.getName() + " saiu do clan.");
        }
    }
    
    private void cmdDelete(Player p) {
        Clan clan = plugin.getClanManager().getPlayerClan(p.getUniqueId());
        if (clan == null) { p.sendMessage("§cVocê não está em um clan!"); return; }
        if (!clan.isLeader(p.getUniqueId())) { p.sendMessage("§cApenas o líder pode fazer isso!"); return; }
        for (Player member : clan.getOnlineMembers()) {
            member.sendMessage("§c❌ O clan foi deletado!");
            plugin.getTabExecutor().removePlayerTag(member);
        }
        plugin.getClanManager().deleteClan(clan.getName());
        p.sendMessage("§c🗑️ Clan deletado com sucesso!");
        plugin.getTabExecutor().updateAllTags();
    }
    
    private void cmdPromote(Player p, String targetName) {
        Clan clan = plugin.getClanManager().getPlayerClan(p.getUniqueId());
        if (clan == null) { p.sendMessage("§cVocê não está em um clan!"); return; }
        if (!clan.isLeader(p.getUniqueId())) { p.sendMessage("§cApenas o líder pode fazer isso!"); return; }
        Player target = Bukkit.getPlayer(targetName);
        if (target == null) { p.sendMessage("§cJogador não encontrado!"); return; }
        if (!clan.isMember(target.getUniqueId())) { p.sendMessage("§cJogador não está no clan!"); return; }
        p.sendMessage("§a⭐ Jogador promovido para Capitão!");
        target.sendMessage("§a⭐ Você foi promovido para Capitão!");
    }
    
    private void cmdTransfer(Player p, String targetName) {
        Clan clan = plugin.getClanManager().getPlayerClan(p.getUniqueId());
        if (clan == null) { p.sendMessage("§cVocê não está em um clan!"); return; }
        if (!clan.isLeader(p.getUniqueId())) { p.sendMessage("§cApenas o líder pode fazer isso!"); return; }
        Player target = Bukkit.getPlayer(targetName);
        if (target == null) { p.sendMessage("§cJogador não encontrado!"); return; }
        if (!clan.isMember(target.getUniqueId())) { p.sendMessage("§cJogador não está no clan!"); return; }
        clan.setLeader(target.getUniqueId());
        plugin.getClanManager().saveClan(clan);
        p.sendMessage("§a👑 Liderança transferida para §f" + target.getName());
        target.sendMessage("§a👑 Você agora é o líder do clan!");
        plugin.getTabExecutor().updateAllTags();
    }
    
    private void cmdKick(Player p, String targetName) {
        Clan clan = plugin.getClanManager().getPlayerClan(p.getUniqueId());
        if (clan == null) { p.sendMessage("§cVocê não está em um clan!"); return; }
        if (!clan.hasPermission(p.getUniqueId(), "expulsar") && !clan.isLeader(p.getUniqueId())) { p.sendMessage("§cVocê não tem permissão!"); return; }
        Player target = Bukkit.getPlayer(targetName);
        if (target == null) { p.sendMessage("§cJogador não encontrado!"); return; }
        if (!clan.isMember(target.getUniqueId())) { p.sendMessage("§cJogador não está no clan!"); return; }
        if (clan.isLeader(target.getUniqueId())) { p.sendMessage("§cNão pode expulsar o líder!"); return; }
        plugin.getClanManager().removePlayerFromClan(target.getUniqueId());
        p.sendMessage("§c👢 Jogador expulso do clan!");
        target.sendMessage("§c👢 Você foi expulso do clan!");
        plugin.getTabExecutor().removePlayerTag(target);
    }
    
    private void cmdCargoCreate(Player p, String nome, String permsStr) {
        Clan clan = plugin.getClanManager().getPlayerClan(p.getUniqueId());
        if (clan == null) { p.sendMessage("§cVocê não está em um clan!"); return; }
        if (!clan.isLeader(p.getUniqueId())) { p.sendMessage("§cApenas o líder pode fazer isso!"); return; }
        List<String> perms = Arrays.asList(permsStr.split(","));
        clan.createCargo(nome, "&7", perms);
        plugin.getClanManager().saveClan(clan);
        p.sendMessage("§a✅ Cargo §f" + nome + " §acriado com sucesso!");
    }
    
    private void sendHelp(Player p) {
        p.sendMessage("§3§m+-------------------§3[ §bArtixClans §3]§m-------------------+");
        p.sendMessage("§b/clan create <nome> <tag> §7- Criar clan (tag max 6)");
        p.sendMessage("§b/clan cortag §7- Menu de cores");
        p.sendMessage("§b/clan invite <jogador> §7- Convidar");
        p.sendMessage("§b/clan aceitar <clan> §7- Aceitar convite");
        p.sendMessage("§b/clan sair §7- Sair do clan");
        p.sendMessage("§b/clan apagar §7- Deletar clan (líder)");
        p.sendMessage("§b/clan promover <jogador> §7- Promover");
        p.sendMessage("§b/clan transferir <jogador> §7- Transferir liderança");
        p.sendMessage("§b/clan expulsar <jogador> §7- Expulsar");
        p.sendMessage("§b/clan cargo criar <nome> <perms> §7- Criar cargo");
        p.sendMessage("§b/clan forcar §7- Forçar atualização da tag");
        p.sendMessage("§3§m------------------------------------------------+");
    }
    
    @Override
    public List<String> onTabComplete(CommandSender sender, Command cmd, String alias, String[] args) {
        if (!(sender instanceof Player)) return null;
        if (args.length == 1) {
            return Arrays.asList("create", "cortag", "invite", "aceitar", "sair", "apagar", 
                               "promover", "transferir", "expulsar", "cargo", "forcar")
                    .stream().filter(s -> s.startsWith(args[0].toLowerCase())).collect(Collectors.toList());
        }
        if (args.length == 2) {
            if (args[0].equalsIgnoreCase("cortag")) {
                return new ArrayList<>(ColorSelector.getCores().keySet())
                        .stream().filter(s -> s.toLowerCase().startsWith(args[1].toLowerCase())).collect(Collectors.toList());
            }
            if (args[0].equalsIgnoreCase("invite") || args[0].equalsIgnoreCase("promover") || 
                args[0].equalsIgnoreCase("transferir") || args[0].equalsIgnoreCase("expulsar")) {
                return Bukkit.getOnlinePlayers().stream()
                        .map(Player::getName)
                        .filter(name -> name.toLowerCase().startsWith(args[1].toLowerCase()))
                        .collect(Collectors.toList());
            }
        }
        return null;
    }
}
