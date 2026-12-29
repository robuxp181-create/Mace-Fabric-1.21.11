package dev.mace.gui;

import dev.mace.MaceClient;
import dev.mace.module.AutoMaceSwap;
import dev.mace.module.SpearLunge;
import java.util.Locale;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.text.Text;

public final class MaceScreen extends Screen {
    private String selected = "none";
    private TextFieldWidget friendInput;
    private TextFieldWidget friendSearch;
    private TextFieldWidget guiKeyInput;
    private TextFieldWidget delayInput;
    private TextFieldWidget rangeInput;

    private int panelX, panelY;
    private int panelW = 330, panelH = 230;

    public MaceScreen() {
        super(Text.literal("MACE CLIENT"));
    }

    @Override
    protected void init() {
        panelX = (width - panelW) / 2;
        panelY = (height - panelH) / 2;

        int x = panelX + 16;
        int y = panelY + 55;

        addDrawableChild(ButtonWidget.builder(
            moduleLabel("Auto Mace Swap"),
            b -> {
                MaceClient.CONFIG.autoMaceSwap =
                    !MaceClient.CONFIG.autoMaceSwap;

                ((AutoMaceSwap) MaceClient.MODULES.get("Auto Mace Swap"))
                    .setEnabled(MaceClient.CONFIG.autoMaceSwap);

                MaceClient.CONFIG.save();
                clearAndInit();
            }
        ).dimensions(x, y, 190, 20).build());

        addDrawableChild(ButtonWidget.builder(
            moduleLabel("Spear Lunge"),
            b -> {
                MaceClient.CONFIG.spearLunge =
                    !MaceClient.CONFIG.spearLunge;

                ((SpearLunge) MaceClient.MODULES.get("Spear Lunge"))
                    .setEnabled(MaceClient.CONFIG.spearLunge);

                MaceClient.CONFIG.save();
                clearAndInit();
            }
        ).dimensions(x, y + 28, 190, 20).build());

        if (selected.equals("friends")) {
            friendInput = new TextFieldWidget(
                textRenderer, x, y + 6, 180, 20,
                Text.literal("Friend username")
            );
            friendInput.setPlaceholder(
                Text.literal("Minecraft username")
            );
            addDrawableChild(friendInput);

            addDrawableChild(ButtonWidget.builder(
                Text.literal("Add"),
                b -> addFriend()
            ).dimensions(x + 190, y + 6, 60, 20).build());

            friendSearch = new TextFieldWidget(
                textRenderer, x, y + 34, 250, 20,
                Text.literal("Search friends")
            );
            friendSearch.setPlaceholder(
                Text.literal("Search saved friends")
            );
            addDrawableChild(friendSearch);

            int row = y + 62;
            String query = "";

            for (String friend : MaceClient.CONFIG.friends) {
                if (!friend.toLowerCase(Locale.ROOT).contains(query)) {
                    continue;
                }

                final String name = friend;

                addDrawableChild(ButtonWidget.builder(
                    Text.literal("Remove " + name),
                    b -> {
                        MaceClient.CONFIG.friends.remove(name);
                        MaceClient.CONFIG.save();
                        clearAndInit();
                    }
                ).dimensions(x, row, 250, 18).build());

                row += 21;

                if (row > panelY + panelH - 28) {
                    break;
                }
            }

        } else if (selected.equals("mace") ||
                   selected.equals("spear")) {

            int value = selected.equals("mace")
                ? MaceClient.CONFIG.maceSwapDelayMs
                : MaceClient.CONFIG.spearHelperDelayMs;

            delayInput = new TextFieldWidget(
                textRenderer, x, y + 10, 100, 20,
                Text.literal("Delay ms")
            );
            delayInput.setText(Integer.toString(value));
            addDrawableChild(delayInput);

            addDrawableChild(ButtonWidget.builder(
                Text.literal("Save delay"),
                b -> saveDelay()
            ).dimensions(x + 110, y + 10, 90, 20).build());

            rangeInput = new TextFieldWidget(
                textRenderer, x, y + 40, 100, 20,
                Text.literal("Range blocks")
            );
            rangeInput.setText(
                Double.toString(MaceClient.CONFIG.targetRange)
            );
            addDrawableChild(rangeInput);

            addDrawableChild(ButtonWidget.builder(
                Text.literal("Save range"),
                b -> saveRange()
            ).dimensions(x + 110, y + 40, 90, 20).build());

        } else if (selected.equals("keybind")) {

            guiKeyInput = new TextFieldWidget(
                textRenderer, x, y + 12, 170, 20,
                Text.literal("GUI key name")
            );
            guiKeyInput.setText(MaceClient.CONFIG.guiKey);
            addDrawableChild(guiKeyInput);

            addDrawableChild(ButtonWidget.builder(
                Text.literal("Save key name"),
                b -> {
                    MaceClient.CONFIG.guiKey =
                        guiKeyInput.getText()
                            .trim()
                            .toUpperCase(Locale.ROOT);

                    MaceClient.CONFIG.save();
                }
            ).dimensions(x + 180, y + 12, 100, 20).build());

            addDrawableChild(ButtonWidget.builder(
                Text.literal("Use Controls menu"),
                b -> close()
            ).dimensions(x, y + 42, 150, 20).build());
        }

        addDrawableChild(ButtonWidget.builder(
            Text.literal("Friends"),
            b -> {
                selected = "friends";
                clearAndInit();
            }
        ).dimensions(x, panelY + panelH - 38, 75, 20).build());

        addDrawableChild(ButtonWidget.builder(
            Text.literal("GUI Keybind"),
            b -> {
                selected = "keybind";
                clearAndInit();
            }
        ).dimensions(x + 82, panelY + panelH - 38, 95, 20).build());

        addDrawableChild(ButtonWidget.builder(
            Text.literal("Close"),
            b -> close()
        ).dimensions(panelX + panelW - 72,
                     panelY + panelH - 38, 56, 20).build());
    }

    private Text moduleLabel(String name) {
        boolean on = name.equals("Auto Mace Swap")
            ? MaceClient.CONFIG.autoMaceSwap
            : MaceClient.CONFIG.spearLunge;

        return Text.literal(
            (on ? "[ON] " : "[OFF] ") +
            name +
            "  (right-click row for settings)"
        );
    }

    private void addFriend() {
        if (friendInput == null) {
            return;
        }

        String name = friendInput.getText().trim();

        if (name.matches("[A-Za-z0-9_]{3,16}") &&
            MaceClient.CONFIG.friends.stream()
                .noneMatch(f -> f.equalsIgnoreCase(name))) {

            MaceClient.CONFIG.friends.add(name);
            MaceClient.CONFIG.save();
            clearAndInit();
        }
    }

    private void saveDelay() {
        try {
            int value = Math.max(
                0,
                Math.min(
                    5000,
                    Integer.parseInt(delayInput.getText().trim())
                )
            );

            if (selected.equals("mace")) {
                MaceClient.CONFIG.maceSwapDelayMs = value;
            } else {
                MaceClient.CONFIG.spearHelperDelayMs = value;
            }

            MaceClient.CONFIG.save();

        } catch (NumberFormatException ignored) {
        }
    }

    private void saveRange() {
        try {
            double value = Math.max(
                2,
                Math.min(
                    8,
                    Double.parseDouble(rangeInput.getText().trim())
                )
            );

            MaceClient.CONFIG.targetRange = value;
            MaceClient.CONFIG.save();

        } catch (NumberFormatException ignored) {
        }
    }

    // Minecraft 1.21.11 mouse-click method
    @Override
    public boolean mouseClicked(Click click, boolean doubled) {
        double mouseX = click.x();
        double mouseY = click.y();
        int button = click.button();

        if (button == 1) {
            int x = panelX + 16;
            int y = panelY + 55;

            if (mouseX >= x &&
                mouseX <= x + 190 &&
                mouseY >= y &&
                mouseY <= y + 48) {

                selected = mouseY < y + 24
                    ? "mace"
                    : "spear";

                clearAndInit();
                return true;
            }
        }

        return super.mouseClicked(click, doubled);
    }

    @Override
    public void render(
        DrawContext context,
        int mouseX,
        int mouseY,
        float delta
    ) {
        renderBackground(context, mouseX, mouseY, delta);

        context.fill(
            panelX, panelY,
            panelX + panelW, panelY + panelH,
            0xF0090710
        );

        context.fill(
            panelX, panelY,
            panelX + panelW, panelY + 3,
            0xFF9B45E8
        );

        context.drawText(
            textRenderer,
            "MACE CLIENT",
            panelX + 16,
            panelY + 16,
            0xFFD7A3FF,
            true
        );

        context.drawText(
            textRenderer,
            "1.21.11  |  " + selected.toUpperCase(Locale.ROOT),
            panelX + 16,
            panelY + 36,
            0xFFAA88C8,
            false
        );

        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
