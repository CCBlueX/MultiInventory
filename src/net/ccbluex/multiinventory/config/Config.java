/**
 * 
 */
package net.ccbluex.multiinventory.config;

import org.bukkit.configuration.file.FileConfiguration;

import net.ccbluex.multiinventory.MultiInventory;

/**
 * @author Izuna
 *
 */
public class Config {
	
	public void init() {
		FileConfiguration configuration = MultiInventory.multiInventory.getConfig();
		configuration.options().copyDefaults(true);
		MultiInventory.multiInventory.saveConfig();
	}
}