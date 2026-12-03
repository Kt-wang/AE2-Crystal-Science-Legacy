/*
 * AE2 Crystal Science - AE2CSEnchantments (1.12.2)
 * Ported from 1.21.1 source
 *
 * In 1.21.1, enchantments are data-driven via BootstrapContext.
 * In 1.12.2, enchantments are registered via a RegistryEvent.
 */
package ae2csl.init;

import ae2csl.Tags;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnumEnchantmentType;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.Item;
import net.minecraft.item.ItemHoe;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSword;
import net.minecraft.item.ItemTool;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public final class AE2CSEnchantments {

    /**
     * Ender Link - hidden marker enchantment for tool wireless linking.
     * Obtainable only as an enchanted book (crystal aggregator recipe), then applied
     * to a tool with an anvil; the tool then becomes linkable to a Wireless Access Point.
     */
    public static final Enchantment ENDER_LINK;

    static {
        ENDER_LINK = new Enchantment(Enchantment.Rarity.COMMON, EnumEnchantmentType.ALL,
                new EntityEquipmentSlot[] { EntityEquipmentSlot.MAINHAND }) {
            @Override
            public int getMinEnchantability(int level) { return 1; }
            @Override
            public int getMaxEnchantability(int level) { return 1; }
            @Override
            public int getMaxLevel() { return 1; }
            @Override
            public boolean isTreasureEnchantment() { return true; }
            // Applies to tools only, so the book cannot be wasted on armor or a bow at the anvil.
            @Override
            public boolean canApply(ItemStack stack) { return isTool(stack); }
            // Also gate the loot/fishing path (getEnchantmentDatas checks this method). Enchanted
            // books themselves stay reachable through isAllowedOnBooks().
            @Override
            public boolean canApplyAtEnchantingTable(ItemStack stack) { return isTool(stack); }
        };
        ENDER_LINK.setRegistryName(Tags.MOD_ID, "ender_link");
        ENDER_LINK.setName("ae2csl.ender_link");
    }

    @SubscribeEvent
    public static void registerEnchantments(RegistryEvent.Register<Enchantment> event) {
        event.getRegistry().register(ENDER_LINK);
    }

    /**
     * Tools that may receive Ender Link. In 1.12.2 only pickaxe/axe/shovel extend ItemTool;
     * swords and hoes extend Item directly, so they need their own checks.
     */
    public static boolean isTool(ItemStack stack) {
        return !stack.isEmpty() && isTool(stack.getItem());
    }

    public static boolean isTool(Item item) {
        return item instanceof ItemTool || item instanceof ItemSword || item instanceof ItemHoe;
    }

    private AE2CSEnchantments() {}
}
