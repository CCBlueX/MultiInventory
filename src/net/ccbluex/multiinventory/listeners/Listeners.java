/**
 * 
 */
package net.ccbluex.multiinventory.listeners;

import java.io.IOException;

import org.bukkit.World;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerChangedWorldEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;

import net.ccbluex.multiinventory.util.InventoryUtils;

/**
 * @author Izuna
 *
 */
public class Listeners implements Listener {
	
	@EventHandler(priority = EventPriority.LOWEST)
	/**
	 * This event is called when the player join.
	 * @param e
	 */
	public void onJoin(PlayerJoinEvent e) {
		Player p = e.getPlayer();
		//Load the inventory from the world.
		boolean result = InventoryUtils.loadInventory(p, p.getWorld());
		if(!result) {
			//Save the inventory from the world.
			try{
				InventoryUtils.saveInventory(p, p.getWorld());
			}catch(IOException e1) {
				p.sendMessage("Your inventory could not be saved. Please contact an admin.");
				e1.printStackTrace();
			}
		}
	}
	
	@EventHandler(priority = EventPriority.LOWEST)
	/**
	 * This event is called when the player quit.
	 * @param e
	 */
	public void onQuit(PlayerQuitEvent e) {
		Player p = e.getPlayer();
		//Save the inventory from the world.
		try{
			InventoryUtils.saveInventory(p, p.getWorld());
		}catch(IOException e1) {
			p.sendMessage("Your inventory could not be saved. Please contact an admin.");
			e1.printStackTrace();
		}
		//Clear the current Inventory.
		p.getInventory().clear();
	}
	
	@EventHandler(priority = EventPriority.LOWEST)
	/**
	 * This event is called when the player changes the world.
	 * @param e
	 */
	public void onWorld(PlayerChangedWorldEvent e) {
		Player p = e.getPlayer();
		World from = e.getFrom();
		World next = p.getWorld();
		if(!next.equals(from)) {
			//Save the inventory from the prev world.
			try{
				InventoryUtils.saveInventory(p, from);
			}catch(IOException e1) {
				p.sendMessage("Your inventory could not be saved. Please contact an admin.");
				e1.printStackTrace();
			}
			//Clear the current Inventory.
			InventoryUtils.clearInventory(p);
			//Load the inventory from the next world.
			boolean result = InventoryUtils.loadInventory(p, p.getWorld());
			if(!result) {
				try{
					InventoryUtils.saveInventory(p, p.getWorld());
				}catch (IOException e1) {
					p.sendMessage("Your inventory could not be saved. Please contact an admin.");
					e1.printStackTrace();
				}
			}
		}
	}
}