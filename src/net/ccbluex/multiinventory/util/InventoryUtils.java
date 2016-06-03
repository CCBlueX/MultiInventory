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
		ItemStack[] contents = inventory.getContents();
		ItemStack[] armorcontents = inventory.getArmorContents();
		for(int i = 0; i < contents.length; i++)
			contents[i] = configuration.getItemStack(world.getUID().toString() + ".contents." + i);
		
		for(int i = 0; i < armorcontents.length; i++)
			armorcontents[i] = configuration.getItemStack(world.getUID().toString() + ".armorContents." + i);
		inventory.setContents(contents);
		inventory.setArmorContents(armorcontents);
		
		p.setHealth(configuration.getDouble(world.getUID().toString() + ".health"));
		p.setFoodLevel(configuration.getInt(world.getUID().toString() + ".food"));
		p.setLevel(configuration.getInt(world.getUID().toString() + ".level"));
		p.setExp(Float.parseFloat(configuration.getString(world.getUID().toString() + ".exp")));
		for(PotionEffect effect : p.getActivePotionEffects())
			p.removePotionEffect(effect.getType());
		
		for(PotionEffect effect : (List<PotionEffect>)configuration.getList(world.getUID().toString() + ".effects"))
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
		ItemStack[] contents = inventory.getContents();
		ItemStack[] armorcontents = inventory.getArmorContents();
		for(int i = 0; i < contents.length; i++) {
			ItemStack itemstack = contents[i];
			configuration.set(world.getUID().toString() + ".contents." + i, itemstack);
		}
		
		for(int i = 0; i < armorcontents.length; i++) {
			ItemStack itemstack = armorcontents[i];
			configuration.set(world.getUID().toString() + ".armorcontents." + i, itemstack);
		}
		
		configuration.set(world.getUID().toString() + ".health", p.getHealth());
		configuration.set(world.getUID().toString() + ".food", p.getFoodLevel());
		configuration.set(world.getUID().toString() + ".level", p.getLevel());
		configuration.set(world.getUID().toString() + ".exp", p.getExp());
		configuration.set(world.getUID().toString() + ".effects", p.getActivePotionEffects());
		configuration.save(file);
	}
}