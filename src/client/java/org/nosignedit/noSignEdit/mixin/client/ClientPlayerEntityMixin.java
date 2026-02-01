package org.nosignedit.noSignEdit.mixin.client;

import net.minecraft.block.entity.SignBlockEntity;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.item.DyeItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPlayerEntity.class)
public class ClientPlayerEntityMixin {

    @Inject(method = "openEditSignScreen", at = @At("HEAD"), cancellable = true)
    private void onOpenEditScreen(SignBlockEntity sign, boolean front, CallbackInfo ci) {
        ClientPlayerEntity player = (ClientPlayerEntity) (Object) this;
        ItemStack mainHand = player.getMainHandStack();
        ItemStack offHand = player.getOffHandStack();

        if (isSignModifier(mainHand) || isSignModifier(offHand) || (mainHand.isEmpty() && offHand.isEmpty())) {
            return;
        }

        ci.cancel();
    }

    @Unique
    private boolean isSignModifier(ItemStack stack) {
        return stack.getItem() instanceof DyeItem || stack.isOf(Items.GLOW_INK_SAC) || stack.isOf(Items.HONEYCOMB);
    }
}
