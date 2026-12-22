package ru.animoff.mixin;

import net.minecraft.client.render.entity.LivingEntityRenderer;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.animoff.Config;

@Mixin(LivingEntityRenderer.class)
public abstract class LivingEntityRendererMixin {
    // Замораживаем ходьбу и "дыхание" мобов. Игроков не трогаем.
    @Inject(method = "updateRenderState(Lnet/minecraft/entity/LivingEntity;Lnet/minecraft/client/render/entity/state/LivingEntityRenderState;F)V",
            at = @At("TAIL"))
    private void animoff$freeze(LivingEntity entity, LivingEntityRenderState state, float tickProgress, CallbackInfo ci) {
        if (Config.mobs && !(entity instanceof PlayerEntity)) {
            state.limbSwingAnimationProgress = 0.0F;
            state.limbSwingAmplitude = 0.0F;
            state.age = 0.0F;
        }
    }
}
