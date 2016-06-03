/**
 * 
 */
package net.ccbluex.multiinventory.config;

import java.util.ArrayList;
import java.util.List;

import org.bukkit.configuration.file.FileConfiguration;

import net.ccbluex.multiinventory.MultiInventory;

/**
 * @author Izuna
 *
 */
public class Config {
	
	public void init() {
		FileConfiguration configuration = MultiInventory.multiInventory.getConfig();
		configuration.addDefault("groups", "");
		List<String> defaults = new ArrayList<>();
		defaults.add("world");
		defaults.add("world_the_end");
		defaults.add("world_nether");
		configuration.addDefault("groups.default", defaults);
		configuration.options().copyDefaults(true);
		MultiInventory.multiInventory.saveConfig();
	}
}