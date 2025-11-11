package cn.flowerinsnow.airviewer.mixin;

import cn.flowerinsnow.airviewer.AirViewer;
import net.minecraft.block.BarrierBlock;
import net.minecraft.block.BlockRenderType;
import net.minecraft.block.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BarrierBlock.class)
public class MixinBarrierBlock {
	@Inject(
			method = "getRenderType",
			at = @At("RETURN"),
			cancellable = true
	)
	private void modelRenderType(BlockState state, CallbackInfoReturnable<BlockRenderType> cir) {
		if (AirViewer.showBarriersEnable) {
			cir.setReturnValue(BlockRenderType.MODEL);
		}
	}
}