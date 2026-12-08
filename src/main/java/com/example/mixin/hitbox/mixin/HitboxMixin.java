package com.hitbox.mixin;

import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.Box;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Entity.class)
public class HitboxMixin {
    @Inject(method = "getBoundingBox", at = @At("RETURN"), cancellable = true)
    private void onGetBoundingBox(CallbackInfoReturnable<Box> cir) {
        Entity entity = (Entity) (Object) this;
        if (entity instanceof LivingEntity && entity != MinecraftClient.getInstance().player) {
            MinecraftClient mc = MinecraftClient.getInstance();
            if (mc.player != null && mc.crosshairTarget != null && mc.crosshairTarget.getType() == net.minecraft.util.hit.HitResult.Type.ENTITY) {
                if (((net.minecraft.util.hit.EntityHitResult)mc.crosshairTarget).getEntity() == entity) {
                    cir.setReturnValue(cir.getReturnValue().expand(0.5D));
                }
            }
        }
    }
              }
