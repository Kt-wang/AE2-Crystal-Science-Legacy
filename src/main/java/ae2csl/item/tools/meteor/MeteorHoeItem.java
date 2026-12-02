package ae2csl.item.tools.meteor;

import ae2csl.item.tools.AE2CSToolType;
import net.minecraft.item.ItemHoe;

// Meteor tools are base-performance only: no ME network linking (see ae2guide/pure_crystal_tools.md).
public class MeteorHoeItem extends ItemHoe {
    public MeteorHoeItem() {
        super(AE2CSToolType.METEOR.getToolMaterial());
        setTranslationKey("meteor_hoe");
    }
}
