package ae2csl.item.tools.meteor;

import ae2csl.item.tools.AE2CSToolType;
import net.minecraft.item.ItemAxe;

// Meteor tools are base-performance only: no ME network linking (see ae2guide/pure_crystal_tools.md).
public class MeteorAxeItem extends ItemAxe {
    public MeteorAxeItem() {
        // ItemAxe's damage/speed arguments are the final attribute values, not bonuses.
        super(AE2CSToolType.METEOR.getToolMaterial(), 9.0F, -3.0F);
        setTranslationKey("meteor_axe");
    }
}
