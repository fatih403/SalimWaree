
package com.salimware.gui;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

public class ClickGuiScreen extends Screen {

    public ClickGuiScreen() {
        super(Text.literal("SalimWare"));
    }

    @Override
    public void render(
            DrawContext context,
            int mouseX,
            int mouseY,
            float delta
    ) {
        this.renderBackground(context, mouseX, mouseY, delta);

        int centerX = this.width / 2;
        int centerY = this.height / 2;

        int left = centerX - 120;
        int top = centerY - 90;

        context.fill(
                left,
                top,
                left + 240,
                top + 180,
                0xEE171321
        );

        context.fill(
                left,
                top,
                left + 240,
                top + 24,
                0xFF9B59FF
        );

        context.drawTextWithShadow(
                this.textRenderer,
                "SalimWare",
                left + 10,
                top + 8,
                0xFFFFFFFF
        );

        context.drawTextWithShadow(
                this.textRenderer,
                "Astolfo Client",
                left + 10,
                top + 40,
                0xFFCC99FF
        );

        context.drawTextWithShadow(
                this.textRenderer,
                "Movement",
                left + 10,
                top + 65,
                0xFFFFFFFF
        );

        context.drawTextWithShadow(
                this.textRenderer,
                "Render",
                left + 10,
                top + 85,
                0xFFFFFFFF
        );

        context.drawTextWithShadow(
                this.textRenderer,
                "Press ESC to close",
                left + 10,
                top + 155,
                0xFFAAAAAA
        );

        super.render(context, mouseX, mouseY, delta);
    }
}
