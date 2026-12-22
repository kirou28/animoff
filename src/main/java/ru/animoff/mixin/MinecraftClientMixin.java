package ru.animoff.mixin;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.animoff.ConfigScreen;

/** Клавиша O открывает меню (Fabric API не нужен). */
@Mixin(MinecraftClient.class)
public abstract class MinecraftClientMixin {
    @Shadow public Screen currentScreen;

    @Inject(method = "tick", at = @At("TAIL"))
    private void animoff$openMenu(CallbackInfo ci) {
        MinecraftClient client = (MinecraftClient) (Object) this;
        if (currentScreen == null && client.player != null
                && InputUtil.isKeyPressed(client.getWindow(), GLFW.GLFW_KEY_O)) {
            client.setScreen(new ConfigScreen());
        }
    }
}
