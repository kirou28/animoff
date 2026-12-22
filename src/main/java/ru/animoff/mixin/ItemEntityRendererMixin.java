package ru.animoff.mixin;

import net.minecraft.client.render.entity.ItemEntityRenderer;
import net.minecraft.client.render.entity.state.ItemEntityRenderState;
import net.minecraft.entity.ItemEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.animoff.Config;

@Mixin(ItemEntityRenderer.class)
public abstract class ItemEntityRendererMixin {
    // Вращение и покачивание считаются от age: замораживаем его.
    @Inject(method = "updateRenderState(Lnet/minecraft/entity/ItemEntity;Lnet/minecraft/client/render/entity/state/ItemEntityRenderState;F)V",
            at = @At("TAIL"))
    private void animoff$freeze(ItemEntity entity, ItemEntityRenderState state, float tickProgress, CallbackInfo ci) {
        if (Config.items) {
            state.age = 0.0F;
        }
    }
}
