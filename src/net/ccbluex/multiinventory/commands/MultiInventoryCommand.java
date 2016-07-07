/**
 * 
 */
package net.ccbluex.multiinventory.commands;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;

import net.ccbluex.multiinventory.MultiInventory;

/**
 * @author Izuna
 *
 */
public class MultiInventoryCommand implements CommandExecutor {
	
	private String[] commands = new String[] {
			"/reload"
	};

	/* (non-Javadoc)
	 * @see org.bukkit.command.CommandExecutor#onCommand(org.bukkit.command.CommandSender, org.bukkit.command.Command, java.lang.String, java.lang.String[])
	 */
	@Override
	public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
		if(sender.hasPermission("multiinventory.admin")) {
			if(args.length > 0 && args[0].equalsIgnoreCase("reload")) {
				sender.sendMessage(MultiInventory.prefix + "The plugin is reloaded.");
				MultiInventory.multiInventory.reloadConfig();
				sender.sendMessage(MultiInventory.prefix + "The plugin has been reloaded.");
				return true;
			}
			
			sender.sendMessage(MultiInventory.prefix);
			for(String string : commands)
				sender.sendMessage("§7> " + string);
		}else
			sender.sendMessage(MultiInventory.prefix + "You have no permissions for this Command.");
		return true;
	}
}