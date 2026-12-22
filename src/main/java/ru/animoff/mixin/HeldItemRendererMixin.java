package ru.animoff.mixin;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.item.HeldItemRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Arm;
import net.minecraft.util.Hand;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.animoff.Config;

@Mixin(HeldItemRenderer.class)
public abstract class HeldItemRendererMixin {
    @Shadow @Final private MinecraftClient client;
    @Shadow private ItemStack mainHand;
    @Shadow private ItemStack offHand;
    @Shadow private float equipProgressMainHand;
    @Shadow private float lastEquipProgressMainHand;
    @Shadow private float equipProgressOffHand;
    @Shadow private float lastEquipProgressOffHand;

    // Хотбар: новый предмет сразу в руке, без опускания и подъёма.
    @Inject(method = "updateHeldItems", at = @At("TAIL"))
    private void animoff$instantSwitch(CallbackInfo ci) {
        ClientPlayerEntity player = client.player;
        if (Config.hotbar && player != null && !player.isRiding()) {
            mainHand = player.getMainHandStack();
            offHand = player.getOffHandStack();
            equipProgressMainHand = lastEquipProgressMainHand = 1.0F;
            equipProgressOffHand = lastEquipProgressOffHand = 1.0F;
        }
    }

    @Inject(method = "resetEquipProgress", at = @At("HEAD"), cancellable = true)
    private void animoff$noDip(Hand hand, CallbackInfo ci) {
        if (Config.hotbar) {
            ci.cancel();
        }
    }

    // Качание руки = разница между взглядом и "отстающим" углом. Делаем её нулевой.
    @Inject(method = "renderItem(FLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;Lnet/minecraft/client/network/ClientPlayerEntity;I)V",
            at = @At("HEAD"))
    private void animoff$noSway(float tickProgress, MatrixStack matrices, OrderedRenderCommandQueue queue,
                                ClientPlayerEntity player, int light, CallbackInfo ci) {
        if (Config.sway) {
            player.renderPitch = player.lastRenderPitch = player.getPitch(tickProgress);
            player.renderYaw = player.lastRenderYaw = player.getYaw(tickProgress);
        }
    }

    @Inject(method = "applyEatOrDrinkTransformation", at = @At("HEAD"), cancellable = true)
    private void animoff$noEating(MatrixStack matrices, float tickProgress, Arm arm, ItemStack stack,
                                  PlayerEntity player, CallbackInfo ci) {
        if (Config.eating) {
            ci.cancel();
        }
    }
}
