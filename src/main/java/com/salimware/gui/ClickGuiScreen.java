
package com.salimware.gui;

import com.salimware.SalimWareClient;
import com.salimware.module.Module;
import com.salimware.module.ModuleKeybind;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

import java.util.List;

public class ClickGuiScreen extends Screen {

    private Module selectedModule;

    public ClickGuiScreen() {
        super(Text.literal("SalimWare"));
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        int centerX = width / 2;
        int centerY = height / 2;

        int left = centerX - 155;
        int top = centerY - 115;

        context.fill(0, 0, width, height, 0x99000000);
        context.fill(left, top, left + 310, top + 230, 0xEE171321);
        context.fill(left, top, left + 310, top + 27, 0xFF9B59FF);

        context.drawTextWithShadow(
                textRenderer, "SalimWare",
                left + 10, top + 9, 0xFFFFFFFF
        );

        context.drawTextWithShadow(
                textRenderer, "ASTOLFO CLIENT",
                left + 12, top + 38, 0xFFCC99FF
        );

        List<Module> modules =
                SalimWareClient.moduleRegistry.getModuleManager().getModules();

        int y = top + 58;

        for (Module module : modules) {
            int color = module.isEnabled()
                    ? 0xFFFFA6E7
                    : 0xFFCCCCCC;

            context.drawTextWithShadow(
                    textRenderer,
                    module.getName() + (module.isEnabled() ? " [ON]" : " [OFF]"),
                    left + 12, y, color
            );

            String bindText = selectedModule == module
                    ? "Press key..."
                    : "Bind: " + ModuleKeybind.getBindName(module);

            context.fill(
                    left + 195, y - 3,
                    left + 295, y + 11,
                    0xFF392744
            );

            context.drawTextWithShadow(
                    textRenderer,
                    bindText,
                    left + 200, y,
                    0xFFFFFFFF
            );

            y += 19;

            if (y > top + 195) {
                break;
            }
        }

        context.drawTextWithShadow(
                textRenderer,
                "Click module to toggle | ESC to close",
                left + 12, top + 213, 0xFFAAAAAA
        );

        if (ModuleKeybind.isBinding()) {
            context.fill(
                    centerX - 90, centerY - 15,
                    centerX + 90, centerY + 15,
                    0xFF392744
            );

            context.drawCenteredTextWithShadow(
                    textRenderer,
                    "Press a key... (ESC cancels)",
                    centerX, centerY - 4,
                    0xFFFFFFFF
            );
        }

        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean mouseClicked(
            double mouseX, double mouseY, int button) {

        int left = width / 2 - 155;
        int top = height / 2 - 115;

        List<Module> modules =
                SalimWareClient.moduleRegistry.getModuleManager().getModules();

        int y = top + 58;

        for (Module module : modules) {
            if (mouseY >= y - 3 && mouseY <= y + 12) {

                if (mouseX >= left + 195 && mouseX <= left + 300) {
                    selectedModule = module;
                    ModuleKeybind.startBinding(module);
                    return true;
                }

                if (mouseX >= left + 5 && mouseX <= left + 185) {
                    module.toggle();
                    return true;
                }
            }

            y += 19;

            if (y > top + 195) {
                break;
            }
        }

        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public void tick() {
        if (selectedModule != null && !ModuleKeybind.isBinding()) {
            selectedModule = null;
        }
        super.tick();
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
