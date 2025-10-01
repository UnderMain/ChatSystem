package de.undermain.chat.listener;

import org.bukkit.entity.Player;

public class PlayerRank {
    private Player player;
    private String prefix;
    private int prio;

    public PlayerRank(Player player, String prefix, int prio) {
        this.player = player;
        this.prefix = prefix;
        this.prio = prio;
    }

    public Player getPlayer() {
        return player;
    }

    public String getPrefix() {
        return prefix;
    }

    public int getPrio() {
        return prio;
    }
}
