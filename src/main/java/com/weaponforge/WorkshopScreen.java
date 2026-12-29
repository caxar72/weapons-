package com.weaponforge;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public final class WorkshopScreen extends Screen {
    private static final int PURPLE = 0xFF9B5CFF;
    private static final int PANEL = 0xE8171422;
    private static final int PANEL_LIGHT = 0xFF292238;
    private int selectedTab = 0;

    public WorkshopScreen() {
        super(Component.literal("Weapon Forge"));
    }

    @Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float delta) {
        this.renderBackground(g, mouseX, mouseY, delta);
        int w = Math.min(760, width - 32);
        int h = Math.min(440, height - 32);
        int x = (width - w) / 2;
        int y = (height - h) / 2;

        g.fill(x - 2, y - 2, x + w + 2, y + h + 2, 0xFF6D3BB0);
        g.fill(x, y, x + w, y + h, 0xFF100D18);
        g.fill(x, y, x + w, y + 48, 0xFF1D1729);
        g.drawString(font, "WEAPON FORGE", x + 20, y + 17, 0xFFE9DFFF, false);
        g.drawString(font, "CUSTOM WEAPON WORKSHOP", x + 160, y + 19, 0xFFAA91C8, false);

        int leftX = x + 16;
        int leftY = y + 64;
        String[] tabs = {"Зачарования", "Дополнения", "Покраска", "Настройки"};
        for (int i = 0; i < tabs.length; i++) {
            int ty = leftY + i * 42;
            g.fill(leftX, ty, leftX + 142, ty + 34, selectedTab == i ? 0xFF49306B : PANEL_LIGHT);
            g.drawString(font, tabs[i], leftX + 10, ty + 12, selectedTab == i ? 0xFFFFFFFF : 0xFFBDB2CB, false);
        }

        int previewX = x + 174;
        int previewY = y + 64;
        int previewW = w - 348;
        int previewH = h - 126;
        g.fill(previewX, previewY, previewX + previewW, previewY + previewH, 0xFF050509);
        g.fill(previewX + 1, previewY + 1, previewX + previewW - 1, previewY + previewH - 1, 0xFF11101A);
        g.drawCenteredString(font, "ПРЕДПРОСМОТР ОРУЖИЯ", previewX + previewW / 2, previewY + 16, 0xFFB99BEA);
        g.drawCenteredString(font, "Возьми предмет в основную руку", previewX + previewW / 2, previewY + previewH / 2, 0xFF8C8498);
        g.drawCenteredString(font, "3D-превью будет добавлено следующим этапом", previewX + previewW / 2, previewY + previewH / 2 + 16, 0xFF6E6678);

        int rightX = previewX + previewW + 12;
        int rightW = x + w - 16 - rightX;
        g.fill(rightX, previewY, rightX + rightW, previewY + previewH, PANEL);
        g.drawString(font, "ЭФФЕКТЫ", rightX + 10, previewY + 12, PURPLE, false);
        String[] effects = {"Огонь", "Молния", "Лёд", "Яд"};
        for (int i = 0; i < effects.length; i++) {
            int ey = previewY + 42 + i * 34;
            g.fill(rightX + 8, ey, rightX + rightW - 8, ey + 27, PANEL_LIGHT);
            g.drawString(font, effects[i], rightX + 16, ey + 9, 0xFFE5DDF0, false);
        }

        g.fill(x + 16, y + h - 48, x + w - 16, y + h - 16, 0xFF211A2D);
        g.drawString(font, "Выбери вкладку и настрой внешний вид оружия", x + 28, y + h - 36, 0xFFBBAECC, false);
        g.drawString(font, "ESC — закрыть", x + w - 112, y + h - 36, 0xFF8C829A, false);
        super.render(g, mouseX, mouseY, delta);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        int w = Math.min(760, width - 32);
        int h = Math.min(440, height - 32);
        int x = (width - w) / 2;
        int y = (height - h) / 2;
        int leftX = x + 16;
        int leftY = y + 64;
        for (int i = 0; i < 4; i++) {
            int ty = leftY + i * 42;
            if (mouseX >= leftX && mouseX <= leftX + 142 && mouseY >= ty && mouseY <= ty + 34) {
                selectedTab = i;
                return true;
            }
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
