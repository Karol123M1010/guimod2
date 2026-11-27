package pl.guimod;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

import org.lwjgl.glfw.GLFW;

public class GuiMod implements ClientModInitializer {

    private static KeyBinding openGuiKey;

    @Override
    public void onInitializeClient() {

        openGuiKey = KeyBindingHelper.registerKeyBinding(
                new KeyBinding(
                        "key.guimod.open",
                        GLFW.GLFW_KEY_G,
                        KeyBinding.Category.create(Identifier.of("guimod", "main"))
                )
        );

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openGuiKey.wasPressed()) {
                client.setScreen(new GuiModScreen());
            }
        });
    }

    public static class GuiModScreen extends Screen {

        protected GuiModScreen() {
            super(Text.literal("GuiMod"));
        }

        @Override
        protected void init() {

            int centerX = this.width / 2;
            int centerY = this.height / 2;

            this.addDrawableChild(
                    ButtonWidget.builder(
                            Text.literal("Kliknij mnie"),
                            button -> {
                                MinecraftClient client =
                                        MinecraftClient.getInstance();

                                if (client.player != null) {
                                    client.player.sendMessage(
                                            Text.literal("Witaj w GuiMod!"),
                                            false
                                    );
                                }
                            }
                    ).dimensions(
                            centerX - 100,
                            centerY - 30,
                            200,
                            20
                    ).build()
            );

            this.addDrawableChild(
                    ButtonWidget.builder(
                            Text.literal("Zamknij"),
                            button -> this.close()
                    ).dimensions(
                            centerX - 100,
                            centerY + 10,
                            200,
                            20
                    ).build()
            );
        }

        @Override
        public void render(
                DrawContext context,
                int mouseX,
                int mouseY,
                float delta
        ) {
            context.drawCenteredTextWithShadow(
                    this.textRenderer,
                    this.title,
                    this.width / 2,
                    this.height / 2 - 70,
                    0xFFFFFF
            );

            super.render(context, mouseX, mouseY, delta);
        }

        @Override
        public boolean shouldPause() {
            return false;
        }
    }
}
