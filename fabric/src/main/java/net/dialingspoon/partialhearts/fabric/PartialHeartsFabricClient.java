package net.dialingspoon.partialhearts.fabric;

import net.dialingspoon.partialhearts.PartialHearts;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.resource.ResourceManagerHelper;
import net.minecraft.server.packs.PackType;

public final class PartialHeartsFabricClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ResourceManagerHelper.get(PackType.CLIENT_RESOURCES).registerReloadListener(new ResourceReloadListener());
        ModKeys.register();

        PartialHearts.init();
    }

}
