package ae2csl.item.tools.meteor;

import ae2csl.item.tools.AE2CSToolType;
import net.minecraft.item.ItemAxe;

// Meteor tools are base-performance only: no ME network linking (see ae2guide/pure_crystal_tools.md).
public class MeteorAxeItem extends ItemAxe {
    public MeteorAxeItem() {
        super(AE2CSToolType.METEOR.getToolMaterial(), AE2CSToolType.METEOR.getToolMaterial().getAttackDamage() + 6.0F, -3.0F);
        setTranslationKey("meteor_axe");
    }
}
