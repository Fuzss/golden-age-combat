package fuzs.goldenagecombat.common;

import fuzs.goldenagecombat.common.config.ClientConfig;
import fuzs.goldenagecombat.common.config.CommonConfig;
import fuzs.goldenagecombat.common.config.ServerConfig;
import fuzs.goldenagecombat.common.handler.ClassicCombatHandler;
import fuzs.goldenagecombat.common.handler.ItemComponentsHandler;
import fuzs.goldenagecombat.common.handler.ModifyEnchantmentsHandler;
import fuzs.puzzleslib.common.api.config.v3.ConfigHolder;
import fuzs.puzzleslib.common.api.core.v1.ModConstructor;
import fuzs.puzzleslib.common.api.core.v1.context.ItemComponentsContext;
import fuzs.puzzleslib.common.api.event.v1.entity.ProjectileImpactCallback;
import fuzs.puzzleslib.common.api.event.v1.entity.living.LivingKnockBackCallback;
import fuzs.puzzleslib.common.api.event.v1.entity.living.UseItemEvents;
import fuzs.puzzleslib.common.api.event.v1.level.PlaySoundEvents;
import fuzs.puzzleslib.common.api.event.v1.server.ModifyEnchantmentsCallback;
import net.minecraft.resources.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class GoldenAgeCombat implements ModConstructor {
    public static final String MOD_ID = "goldenagecombat";
    public static final String MOD_NAME = "Golden Age Combat";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_NAME);

    public static final ConfigHolder CONFIG = ConfigHolder.builder(MOD_ID)
            .client(ClientConfig.class)
            .common(CommonConfig.class)
            .server(ServerConfig.class);

    @Override
    public void onConstructMod() {
        registerEventHandlers();
    }

    private static void registerEventHandlers() {
        PlaySoundEvents.AT_POSITION.register(ClassicCombatHandler::onPlaySoundAtPosition);
        UseItemEvents.FINISH.register(ClassicCombatHandler::onUseItemFinish);
        LivingKnockBackCallback.EVENT.register(ClassicCombatHandler::onLivingKnockBack);
        ProjectileImpactCallback.EVENT.register(ClassicCombatHandler::onProjectileImpact);
        ModifyEnchantmentsCallback.EVENT.register(ModifyEnchantmentsHandler::onModifyEnchantment);
    }

    @Override
    public void onRegisterItemComponentPatches(ItemComponentsContext context) {
        ItemComponentsHandler.onRegisterItemComponentPatches(context);
    }

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }
}
