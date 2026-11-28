package com.raimu.itemspin.mixin;

import com.raimu.itemspin.SpinController;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.item.HeldItemRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemDisplayContext;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.RotationAxis;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(HeldItemRenderer.class)
public abstract class HeldItemRendererMixin {
    @Inject(
            method = "renderItem(Lnet/minecraft/entity/LivingEntity;Lnet/minecraft/item/ItemStack;Lnet/minecraft/item/ItemDisplayContext;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;I)V",
            at = @At("HEAD")
    )
    private void itemspin$rotateHeldItem(
            LivingEntity entity,
            ItemStack stack,
            ItemDisplayContext renderMode,
            MatrixStack matrices,
            VertexConsumerProvider vertexConsumers,
            int light,
            CallbackInfo ci
    ) {
        if (stack.isEmpty()) return;
        if (renderMode != ItemDisplayContext.FIRST_PERSON_RIGHT_HAND
                && renderMode != ItemDisplayContext.FIRST_PERSON_LEFT_HAND) return;

        matrices.push();
        float angle = SpinController.getAngle();
        if (angle != 0.0f) {
            // Tumble the held item around two axes, matching the supplied reference motion.
            matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(angle * 0.72f));
            matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(angle));
        }
    }

    @Inject(
            method = "renderItem(Lnet/minecraft/entity/LivingEntity;Lnet/minecraft/item/ItemStack;Lnet/minecraft/item/ItemDisplayContext;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;I)V",
            at = @At("RETURN")
    )
    private void itemspin$restoreMatrix(
            LivingEntity entity,
            ItemStack stack,
            ItemDisplayContext renderMode,
            MatrixStack matrices,
            VertexConsumerProvider vertexConsumers,
            int light,
            CallbackInfo ci
    ) {
        if (stack.isEmpty()) return;
        if (renderMode != ItemDisplayContext.FIRST_PERSON_RIGHT_HAND
                && renderMode != ItemDisplayContext.FIRST_PERSON_LEFT_HAND) return;
        matrices.pop();
    }
}
