package ru.animoff;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.CyclingButtonWidget;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.Text;

import java.util.function.Consumer;

/** Только стандартные кнопки игры: без своих текстур и без работы каждый тик. */
public final class ConfigScreen extends Screen {
    private static final int WIDTH = 260;
    private int top;
    private int row;

    public ConfigScreen() {
        super(Text.translatable("animoff.title"));
    }

    @Override
    protected void init() {
        top = Math.max(24, height / 2 - 100);
        row = 0;
        // На кнопках "ВКЛ" означает, что анимация в игре есть.
        toggle("animoff.items", !Config.items, v -> Config.items = !v);
        toggle("animoff.pickup", !Config.pickup, v -> Config.pickup = !v);
        toggle("animoff.hotbar", !Config.hotbar, v -> Config.hotbar = !v);
        toggle("animoff.sway", !Config.sway, v -> Config.sway = !v);
        toggle("animoff.eating", !Config.eating, v -> Config.eating = !v);
        toggle("animoff.mobs", !Config.mobs, v -> Config.mobs = !v);

        int left = width / 2 - WIDTH / 2;
        int y = top + row * 22 + 4;
        addDrawableChild(ButtonWidget.builder(Text.translatable("animoff.all_off"), b -> {
            Config.setAll(true);
            clearAndInit();
        }).dimensions(left, y, WIDTH / 2 - 2, 20).build());
        addDrawableChild(ButtonWidget.builder(Text.translatable("animoff.all_on"), b -> {
            Config.setAll(false);
            clearAndInit();
        }).dimensions(width / 2 + 2, y, WIDTH / 2 - 2, 20).build());
        addDrawableChild(ButtonWidget.builder(ScreenTexts.DONE, b -> close())
                .dimensions(left, y + 24, WIDTH, 20).build());
    }

    private void toggle(String key, boolean value, Consumer<Boolean> setter) {
        addDrawableChild(CyclingButtonWidget.onOffBuilder(value).build(
                width / 2 - WIDTH / 2, top + row++ * 22, WIDTH, 20,
                Text.translatable(key), (button, v) -> setter.accept(v)));
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        super.render(context, mouseX, mouseY, delta);
        context.drawCenteredTextWithShadow(textRenderer, title, width / 2, top - 16, 0xFFFFFFFF);
    }

    @Override
    public void removed() {
        Config.save();
    }
}
