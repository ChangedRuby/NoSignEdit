package org.nosignedit.noSignEdit.mixin;

import net.minecraft.block.AbstractSignBlock;
import net.minecraft.block.entity.SignBlockEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.DyeItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AbstractSignBlock.class)
public class AbstractSignBlockMixin {

    @Inject(method = "openEditScreen", at = @At("HEAD"), cancellable = true)
    private void openEditScreen(PlayerEntity player, SignBlockEntity sign, boolean front, CallbackInfo ci) {
        ItemStack mainHandStack = player.getMainHandStack();
        ItemStack offHandStack = player.getOffHandStack();

        if (isSignModifier(mainHandStack) || isSignModifier(offHandStack) || (mainHandStack.isEmpty() && offHandStack.isEmpty())) {
            return;
        }

        ci.cancel();
    }

    @Unique
    private boolean isSignModifier(ItemStack stack) {
        return stack.getItem() instanceof DyeItem || stack.isOf(Items.GLOW_INK_SAC) || stack.isOf(Items.HONEYCOMB);
    }
}
