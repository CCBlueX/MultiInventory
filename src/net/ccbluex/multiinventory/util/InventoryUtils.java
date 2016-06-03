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
		
		ItemStack[] contents = inventory.getContents();
		ItemStack[] armorcontents = inventory.getArmorContents();
		for(int i = 0; i < contents.length; i++)
			contents[i] = configuration.getItemStack(load + ".contents." + i);
		
		for(int i = 0; i < armorcontents.length; i++)
			armorcontents[i] = configuration.getItemStack(load + ".armorContents." + i);
		inventory.setContents(contents);
		inventory.setArmorContents(armorcontents);
		
		p.setHealth(configuration.getDouble(load + ".health"));
		p.setFoodLevel(configuration.getInt(load + ".food"));
		p.setLevel(configuration.getInt(load + ".level"));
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
		
		configuration.set(save + ".health", p.getHealth());
		configuration.set(save + ".food", p.getFoodLevel());
		configuration.set(save + ".level", p.getLevel());
		configuration.set(save + ".exp", p.getExp());
		configuration.set(save + ".effects", p.getActivePotionEffects());
		configuration.save(file);
	}
}