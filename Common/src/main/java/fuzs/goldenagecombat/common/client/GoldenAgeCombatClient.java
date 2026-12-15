package fuzs.goldenagecombat.common.client;

import fuzs.goldenagecombat.common.client.handler.ClientCooldownHandler;
import fuzs.puzzleslib.common.api.client.core.v1.ClientModConstructor;
import fuzs.puzzleslib.common.api.client.core.v2.context.HudLayersContext;
import fuzs.puzzleslib.common.api.client.event.v1.gui.ScreenEvents;
import net.minecraft.client.gui.screens.options.VideoSettingsScreen;

public class GoldenAgeCombatClient implements ClientModConstructor {

    @Override
    public void onConstructMod() {
        registerEventHandlers();
    }

    private static void registerEventHandlers() {
        ScreenEvents.afterInit(VideoSettingsScreen.class).register(ClientCooldownHandler::onAfterInit);
    }

    @Override
    public void onRegisterHudLayers(HudLayersContext context) {
        context.replaceHudLayer(HudLayersContext.CROSSHAIR, ClientCooldownHandler::replaceAttackIndicatorLayer);
        context.replaceHudLayer(HudLayersContext.HOTBAR, ClientCooldownHandler::replaceAttackIndicatorLayer);
    }
}
