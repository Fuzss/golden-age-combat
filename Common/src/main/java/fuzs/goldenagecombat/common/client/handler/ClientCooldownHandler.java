package fuzs.goldenagecombat.common.client.handler;

import fuzs.goldenagecombat.common.GoldenAgeCombat;
import fuzs.goldenagecombat.common.config.CommonConfig;
import fuzs.goldenagecombat.common.config.ServerConfig;
import fuzs.puzzleslib.common.api.client.core.v2.context.HudLayersContext;
import net.minecraft.client.AttackIndicatorStatus;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Options;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.OptionsList;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.screens.options.VideoSettingsScreen;
import net.minecraft.network.chat.Component;

public class ClientCooldownHandler {
    private static final Component ATTACK_INDICATOR_TOOLTIP = Component.literal(String.format(
            "Attack Indicator has been disabled by %s mod.",
            GoldenAgeCombat.MOD_NAME));

    public static HudLayersContext.Layer replaceAttackIndicatorLayer(HudLayersContext.Layer layer) {
        return new HudLayersContext.Layer() {
            @Override
            public void extractRenderState(GuiGraphicsExtractor guiGraphics) {
                if (!GoldenAgeCombat.CONFIG.get(CommonConfig.class).removeAttackCooldown) {
                    layer.extractRenderState(guiGraphics);
                    return;
                }

                Options options = Minecraft.getInstance().options;
                AttackIndicatorStatus attackIndicator = options.attackIndicator().get();
                options.attackIndicator().set(AttackIndicatorStatus.OFF);
                try {
                    layer.extractRenderState(guiGraphics);
                } finally {
                    // reset to old value; don't just leave this disabled as it'll change the vanilla setting permanently in options.txt, which no mod should do imo
                    options.attackIndicator().set(attackIndicator);
                }
            }

            @Override
            public void update(DeltaTracker deltaTracker) {
                layer.update(deltaTracker);
            }
        };
    }

    public static void onAfterInit(VideoSettingsScreen screen, int screenWidth, int screenHeight) {
        if (!GoldenAgeCombat.CONFIG.getHolder(ServerConfig.class).isAvailable() || !GoldenAgeCombat.CONFIG.get(
                CommonConfig.class).removeAttackCooldown) {
            return;
        }
        // disables the attack indicator option button in the video settings screen
        screen.children()
                .stream()
                .filter(OptionsList.class::isInstance)
                .findAny()
                .map(OptionsList.class::cast)
                .map((OptionsList optionsList) -> {
                    return optionsList.findOption(screen.minecraft.options.attackIndicator());
                })
                .ifPresent((AbstractWidget widget) -> {
                    widget.active = false;
                    widget.setTooltip(Tooltip.create(ATTACK_INDICATOR_TOOLTIP));
                });
    }
}
