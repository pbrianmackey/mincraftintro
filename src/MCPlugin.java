package me.msws.MCPlugin;

import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.Material;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.java.JavaPlugin;

public class MCPlugin extends JavaPlugin implements Listener {
    @Override
    public void onEnable() {
        System.out.println("hello world!");
        // Register this class to listen for events
        getServer().getPluginManager().registerEvents(this, this);
    }
    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent event) {
        // Give the joining player a diamond
        event.getPlayer().getInventory().addItem(new ItemStack(Material.DIAMOND, 1));
        event.getPlayer().sendMessage("You received a diamond for joining!");
    }
    @Override
    public void onDisable() {
        System.out.println("Goodbye!");
    }
    @Override
    public void onLoad() {
    }
}
