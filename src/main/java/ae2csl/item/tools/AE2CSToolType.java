/*
 * AE2 Crystal Science - AE2CSToolType Enum
 * Ported from 1.21.1 source
 *
 * Defines tool material tiers for AE2CS crystal tools.
 * Replaces Ae2csToolMaterials with source-accurate tier definitions.
 */
package ae2csl.item.tools;

import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraftforge.common.util.EnumHelper;

public enum AE2CSToolType {

    // 1.12.2 has no netherite tier, so the upstream (1.16) netherite values are mapped explicitly
    // instead of borrowing a vanilla ToolMaterial:
    //   durability 2031 -> meteor keeps ~90% (guide), resonating is 2x meteor (guide)
    //   mining speed 9  -> matches netherite, resonating keeps gold speed 12
    //   harvest level   -> meteor/ender stay 3 (= diamond, the highest level vanilla 1.12.2 requires);
    //                      resonating is set to 10 so it outranks every tiered block other mods gate
    //                      (netherite-like tools sit at 4, cobalt/ardite-style gating rarely goes past 5)
    //   attack damage stays at the diamond value (the guide only promises mining level, speed and
    //   durability); enchantability is tuned per tier instead: resonating 50 > ender 30 = meteor 30
    METEOR("meteor", 1827, 9.0F, 3.0F, 3, 30),
    ENDER("ender", 1561, 8.0F, 3.0F, 3, 30),
    RESONATING("resonating", 3654, 12.0F, 3.0F, 10, 50);

    private final String name;
    private final Item.ToolMaterial toolMaterial;

    AE2CSToolType(String name, int maxUses, float efficiency, float attackDamage, int harvestLevel, int enchantability) {
        this.name = name;
        this.toolMaterial = EnumHelper.addToolMaterial(
                "ae2csl_" + name,
                harvestLevel,
                maxUses,
                efficiency,
                attackDamage,
                enchantability
        );
    }

    public String getName() {
        return name;
    }

    public Item.ToolMaterial getToolMaterial() {
        return toolMaterial;
    }

    /**
     * Get the repair item stack for this tool type.
     * Actual crystal item reference is wired via the init system.
     */
    public ItemStack getRepairItemStack() {
        // Wired by RegistryHandler.init() once the purified crystals are registered.
        return toolMaterial.getRepairItemStack();
    }
}
