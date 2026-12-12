package com.robotgolem;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.Identifier;

public class RobotGolemRenderer
        extends MobRenderer<RobotGolemEntity, RobotGolemRenderState, RobotGolemModel> {
    private static final Identifier TEXTURE = RobotGolemMod.id("textures/entity/robot_golem.png");

    public RobotGolemRenderer(EntityRendererProvider.Context context) {
        super(context, new RobotGolemModel(context.bakeLayer(RobotGolemClient.LAYER)), 0.4F);
    }

    @Override
    public RobotGolemRenderState createRenderState() {
        return new RobotGolemRenderState();
    }

    @Override
    public void extractRenderState(RobotGolemEntity entity, RobotGolemRenderState state, float partialTick) {
        super.extractRenderState(entity, state, partialTick);
        state.attackTicks = entity.getAttackAnimationTick();
    }

    @Override
    public Identifier getTextureLocation(RobotGolemRenderState state) {
        return TEXTURE;
    }
}
