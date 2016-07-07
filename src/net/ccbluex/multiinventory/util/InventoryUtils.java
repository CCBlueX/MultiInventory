/**
 * 
 */
package net.ccbluex.multiinventory.util;

import java.io.File;
import java.io.IOException;
import java.util.List;

import org.bukkit.World;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;
import org.bukkit.potion.PotionEffect;

import net.ccbluex.multiinventory.MultiInventory;

/**
 * @author Izuna
 *
 */
public class InventoryUtils {
	
	/**
	 * Using this method, the inventory can be loaded from a player.
	 * @param p
	 * @param world
	 */
	@SuppressWarnings("unchecked")
	public static boolean loadInventory(Player p, World world) {
		File file = new File("plugins/MultiInventory/users/", p.getUniqueId().toString());
		if(!file.exists())
			return false;
		
		YamlConfiguration configuration = YamlConfiguration.loadConfiguration(file);
		PlayerInventory inventory = p.getInventory();
		String load = world.getUID().toString();
		for(String group : MultiInventory.multiInventory.getConfig().getKeys(true)) {
			if(group.startsWith("groups.")) {
				for(String string : MultiInventory.multiInventory.getConfig().getStringList(group)) {
					if(string.equalsIgnoreCase(world.getName()))
						load = group.replace("groups.", "");
				}
			}
		}
		
		if(!configuration.contains(load))
			return false;
		
		ItemStack[] contents = inventory.getContents();
		ItemStack[] armorcontents = inventory.getArmorContents();
		for(int i = 0; i < contents.length; i++)
			contents[i] = configuration.getItemStack(load + ".contents." + i);
		
		for(int i = 0; i < armorcontents.length; i++)
			armorcontents[i] = configuration.getItemStack(load + ".armorContents." + i);
		inventory.setContents(contents);
		inventory.setArmorContents(armorcontents);
		
		Inventory enderchest = p.getEnderChest();
		ItemStack[] contents2 = enderchest.getContents();
		for(int i = 0; i < contents2.length; i++)
			contents2[i] = configuration.getItemStack(load + ".enderchest.contents." + i);
		enderchest.setContents(contents2);
		
		if(configuration.contains(load + ".health"))
			p.setHealth(configuration.getDouble(load + ".health"));
		
		if(configuration.contains(load + ".food"))
			p.setFoodLevel(configuration.getInt(load + ".food"));
		
		if(configuration.contains(load + ".level"))
			p.setLevel(configuration.getInt(load + ".level"));
		
		if(configuration.contains(load + ".exp"))
			p.setExp(Float.parseFloat(configuration.getString(load + ".exp")));
		
		for(PotionEffect effect : p.getActivePotionEffects())
			p.removePotionEffect(effect.getType());
		
		for(PotionEffect effect : (List<PotionEffect>)configuration.getList(load + ".effects"))
			p.addPotionEffect(effect);
		
		return true;
	}
	
	/**
	 * Using this method, the inventory can be stored by a player.
	 * @param p
	 * @param world
	 * @throws IOException
	 */
	public static void saveInventory(Player p, World world) throws IOException {
		File file = new File("plugins/MultiInventory/users/", p.getUniqueId().toString());
		YamlConfiguration configuration = YamlConfiguration.loadConfiguration(file);
		PlayerInventory inventory = p.getInventory();
		String save = world.getUID().toString();
		for(String group : MultiInventory.multiInventory.getConfig().getKeys(true)) {
			if(group.startsWith("groups.")) {
				for(String string : MultiInventory.multiInventory.getConfig().getStringList(group)) {
					if(string.equalsIgnoreCase(world.getName()))
						save = group.replace("groups.", "");
				}
			}
		}
		
		ItemStack[] contents = inventory.getContents();
		ItemStack[] armorcontents = inventory.getArmorContents();
		for(int i = 0; i < contents.length; i++) {
			ItemStack itemstack = contents[i];
			configuration.set(save + ".contents." + i, itemstack);
		}
		
		for(int i = 0; i < armorcontents.length; i++) {
			ItemStack itemstack = armorcontents[i];
			configuration.set(save + ".armorcontents." + i, itemstack);
		}
		
		Inventory enderchest = p.getEnderChest();
		ItemStack[] contents2 = enderchest.getContents();
		for(int i = 0; i < contents2.length; i++) {
			ItemStack itemstack = contents2[i];
			configuration.set(save + ".enderchest.contents." + i, itemstack);
		}
		
		configuration.set(save + ".health", p.getHealth());
		configuration.set(save + ".food", p.getFoodLevel());
		configuration.set(save + ".level", p.getLevel());
		configuration.set(save + ".exp", p.getExp());
		configuration.set(save + ".effects", p.getActivePotionEffects());
		configuration.save(file);
	}
	
	public static void clearInventory(Player p) {
		p.getInventory().clear();
		p.setHealth(20D);
		p.setFoodLevel(20);
		p.setLevel(0);
		p.setExp(0F);
		p.getEnderChest().clear();
		for(PotionEffect effect : p.getActivePotionEffects())
			p.removePotionEffect(effect.getType());
	}
}