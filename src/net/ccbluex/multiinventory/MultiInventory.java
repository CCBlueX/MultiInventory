/**
 * 
 */
package net.ccbluex.multiinventory;

import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;

import net.ccbluex.multiinventory.commands.MultiInventoryCommand;
import net.ccbluex.multiinventory.config.Config;
import net.ccbluex.multiinventory.listeners.Listeners;

/**
 * @author Izuna
 *
 */
public class MultiInventory extends JavaPlugin {
	
	/**
	 * This storage is used for recall of other classes to the main class.
	 */
	public static MultiInventory multiInventory;
	public static String prefix = "§e[§7§lMulti§r§7Inventory§e]§r §c";
	
	public Config config;
	public MultiInventoryCommand multiInventoryCommand;
	public Listeners listeners;
	
	/**
	 * This method is called when the class/plugin is called.
	 */
	public MultiInventory() {
		multiInventory = this;
	}

	/** 
	 * This method is called when the plugin is enabled.
	 * @see org.bukkit.plugin.java.JavaPlugin#onEnable()
	 */
	@Override
	public void onEnable() {
		System.out.println("[MultiInventory] The plugin is started.");
		//Load the classes of the Config's.
		config = new Config();
		config.init();
		//Load the listeners
		listeners = new Listeners();
		Bukkit.getPluginManager().registerEvents(listeners, this);
		//Load the commands
		multiInventoryCommand = new MultiInventoryCommand();
		getCommand("multiinventory").setExecutor(multiInventoryCommand);
		System.out.println("[MultiInventory] The plugin has been started.");
		super.onEnable();
	}
	
	/**
	 * This method is called when the plugin is disabled.
	 * @see org.bukkit.plugin.java.JavaPlugin#onDisable()
	 */
	@Override
	public void onDisable() {
		System.out.println("[MultiInventory] The plugin is stopped.");
		saveConfig();
		System.out.println("[MultiInventory] The plugin has been stopped.");
		super.onDisable();
	}
}