package com.weaponforge;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;

/** First UI prototype: custom workshop layout, tabs and a live held-item preview. */
public final class WeaponForgeScreen extends Screen {
    private static final int BG = 0xF20B0918;
    private static final int PANEL = 0xFF171329;
    private static final int PANEL_DARK = 0xFF090812;
    private static final int PURPLE = 0xFF8A35FF;
    private static final int PURPLE_DARK = 0xFF4A1A91;
    private static final int WHITE = 0xFFF4EEFF;
    private static final int MUTED = 0xFFB7A5D8;
    private int tab = 0;
    private int selectedEffect = 0;
    private int accent = 0xFFB22CFF;

    public WeaponForgeScreen() { super(Text.literal("Мастерская оружия")); }

    @Override
    protected void init() {
        int left = width / 2 - 350;
        int top = height / 2 - 190;
        addDrawableChild(ButtonWidget.builder(Text.literal("×"), b -> close())
                .dimensions(left + 670, top + 8, 28, 26).build());
        String[] tabs = {"✧  Зачарования", "✣  Дополнения", "◉  Покраска", "⚙  Настройки"};
        for (int i = 0; i < tabs.length; i++) {
            final int index = i;
            addDrawableChild(ButtonWidget.builder(Text.literal(tabs[i]), b -> { tab = index; clearAndInit(); })
                    .dimensions(left + 14, top + 68 + i * 42, 124, 32).build());
        }
        String[] effects = {"🔥  Заговор огня", "ϟ  Электричество", "❄  Лёд", "☠  Яд"};
        for (int i = 0; i < effects.length; i++) {
            final int index = i;
            addDrawableChild(ButtonWidget.builder(Text.literal(effects[i] + (selectedEffect == i ? "  ✓" : "  +")), b -> {
                selectedEffect = index; clearAndInit();
            }).dimensions(left + 440, top + 112 + i * 43, 205, 34).build());
        }
        int[] colors = {0xFFE53945, 0xFFFF9E27, 0xFFFFE34D, 0xFF42D65B, 0xFF24C8E8, 0xFF3159E8, 0xFF9C32FF, 0xFFF5F2FF};
        for (int i = 0; i < colors.length; i++) {
            final int color = colors[i];
            addDrawableChild(ButtonWidget.builder(Text.literal(" "), b -> accent = color)
                    .dimensions(left + 345 + i * 27, top + 322, 22, 18).build());
        }
        addDrawableChild(ButtonWidget.builder(Text.literal("✓  Сохранить"), b -> close())
                .dimensions(left + 560, top + 315, 120, 38).build());
    }

    @Override
    public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        renderBackground(ctx, mouseX, mouseY, delta);
        int x = width / 2 - 350, y = height / 2 - 190;
        int w = 700, h = 380;
        ctx.fill(x - 3, y - 3, x + w + 3, y + h + 3, 0xFF05040A);
        ctx.fill(x, y, x + w, y + h, BG);
        border(ctx, x, y, w, h, PURPLE, 2);
        ctx.fill(x + 1, y + 1, x + w - 1, y + 48, 0xFF100B20);
        ctx.fill(x + 1, y + 47, x + w - 1, y + 49, PURPLE_DARK);
        ctx.drawText(textRenderer, Text.literal("⚒  Мастерская оружия"), x + 18, y + 12, WHITE, true);
        ctx.drawText(textRenderer, Text.literal("Создай свой уникальный меч!"), x + 145, y + 28, MUTED, false);

        panel(ctx, x + 10, y + 58, 132, 250);
        panel(ctx, x + 150, y + 58, 235, 250);
        panel(ctx, x + 393, y + 58, 297, 250);
        panel(ctx, x + 10, y + 315, 175, 54);
        panel(ctx, x + 192, y + 315, 164, 54);
        panel(ctx, x + 363, y + 315, 185, 54);

        ctx.drawText(textRenderer, Text.literal("ПРЕДПРОСМОТР"), x + 163, y + 67, MUTED, false);
        ctx.fill(x + 160, y + 88, x + 375, y + 288, PANEL_DARK);
        border(ctx, x + 160, y + 88, 215, 200, PURPLE_DARK, 1);
        ItemStack held = client.player == null ? ItemStack.EMPTY : client.player.getMainHandStack();
        if (!held.isEmpty()) ctx.drawItem(held, x + 245, y + 166);
        else {
            ctx.drawText(textRenderer, Text.literal("Положи меч в руку"), x + 208, y + 176, MUTED, false);
            ctx.drawText(textRenderer, Text.literal("для предпросмотра"), x + 213, y + 190, MUTED, false);
        }
        ctx.drawText(textRenderer, Text.literal("Доступно: " + tabTitle()), x + 405, y + 67, WHITE, true);
        String[] descriptions = {"Покрывает меч пламенем", "Добавляет молнии", "Замораживает врагов", "Отравляет врагов"};
        for (int i = 0; i < descriptions.length; i++)
            ctx.drawText(textRenderer, Text.literal(descriptions[i]), x + 408, y + 128 + i * 43, MUTED, false);
        ctx.drawText(textRenderer, Text.literal("ИНВЕНТАРЬ"), x + 18, y + 322, MUTED, false);
        ctx.drawText(textRenderer, Text.literal("Итоговый меч"), x + 202, y + 323, WHITE, true);
        ctx.drawText(textRenderer, Text.literal("Цвет клинка"), x + 373, y + 323, WHITE, true);
        ctx.fill(x + 373, y + 346, x + 535, y + 350, accent);
        super.render(ctx, mouseX, mouseY, delta);
    }

    private String tabTitle() {
        return switch (tab) { case 1 -> "Дополнения"; case 2 -> "Покраска"; case 3 -> "Настройки"; default -> "Зачарования"; };
    }
    private void panel(DrawContext c, int x, int y, int w, int h) {
        c.fill(x, y, x + w, y + h, PANEL); border(c, x, y, w, h, 0xFF34245A, 1);
    }
    private void border(DrawContext c, int x, int y, int w, int h, int color, int t) {
        c.fill(x, y, x + w, y + t, color); c.fill(x, y + h - t, x + w, y + h, color);
        c.fill(x, y, x + t, y + h, color); c.fill(x + w - t, y, x + w, y + h, color);
    }
    @Override public boolean shouldPause() { return false; }
}
