package com.robotgolem;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.entity.EntityRenderers;

public class RobotGolemClient implements ClientModInitializer {
    public static final ModelLayerLocation LAYER =
            new ModelLayerLocation(RobotGolemMod.id("robot_golem"), "main");

    @Override
    public void onInitializeClient() {
        ModelLayerRegistry.registerModelLayer(LAYER, RobotGolemModel::createLayer);
        EntityRenderers.register(RobotGolemMod.ROBOT_GOLEM, RobotGolemRenderer::new);
    }
}
