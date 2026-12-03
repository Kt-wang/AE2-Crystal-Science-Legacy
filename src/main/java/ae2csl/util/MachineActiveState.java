/*
 * AE2 Crystal Science - MachineActiveState
 */
package ae2csl.util;

import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.state.IBlockState;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

/**
 * 机器启停时把 running 状态写进方块状态（ACTIVE 属性决定模型/贴图切换）。
 *
 * <p>写方块状态本身有风险：Cleanroom 的 {@code TileEntity#shouldRefresh} 默认实现对非原版 TE
 * 返回 {@code oldState != newState}（见 {@code AENetworkedTileBase#shouldRefresh} 的注释），
 * 状态一变就会把 TE 移除。所以机器 TE 必须继承 {@code AENetworkedTileBase}（已覆写回原版语义）。
 */
public final class MachineActiveState {

    private MachineActiveState() {
    }

    public static void write(World world, BlockPos pos, TileEntity self, PropertyBool property, boolean active) {
        if (world == null || world.isRemote || self == null || self.isInvalid()) return;
        IBlockState state = world.getBlockState(pos);
        if (!state.getProperties().containsKey(property)) return;
        IBlockState target = state.withProperty(property, active);
        if (target == state) return;
        world.setBlockState(pos, target, 3);
    }
}
