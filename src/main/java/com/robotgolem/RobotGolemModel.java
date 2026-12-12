package com.robotgolem;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;

public class RobotGolemModel extends EntityModel<RobotGolemRenderState> {
    private final ModelPart head, rightArm, leftArm, rightLeg, leftLeg;

    public RobotGolemModel(ModelPart root) {
        super(root);
        this.head = root.getChild("head");
        this.rightArm = root.getChild("right_arm");
        this.leftArm = root.getChild("left_arm");
        this.rightLeg = root.getChild("right_leg");
        this.leftLeg = root.getChild("left_leg");
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        root.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-3.5F, -5F, -3F, 7F, 5F, 6F)
                .texOffs(40, 0).addBox(-0.5F, -7F, -0.5F, 1F, 2F, 1F),
                PartPose.offset(0F, 13F, 0F));
        root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(0, 12).addBox(-4F, -6F, -2.5F, 8F, 6F, 5F),
                PartPose.offset(0F, 19F, 0F));
        root.addOrReplaceChild("right_arm", CubeListBuilder.create()
                .texOffs(28, 0).addBox(-1F, -1F, -1.5F, 2F, 8F, 3F),
                PartPose.offset(-5F, 14F, 0F));
        root.addOrReplaceChild("left_arm", CubeListBuilder.create()
                .texOffs(28, 0).addBox(-1F, -1F, -1.5F, 2F, 8F, 3F),
                PartPose.offset(5F, 14F, 0F));
        root.addOrReplaceChild("right_leg", CubeListBuilder.create()
                .texOffs(28, 12).addBox(-1.5F, 0F, -1.5F, 3F, 5F, 3F),
                PartPose.offset(-2F, 19F, 0F));
        root.addOrReplaceChild("left_leg", CubeListBuilder.create()
                .texOffs(28, 12).addBox(-1.5F, 0F, -1.5F, 3F, 5F, 3F),
                PartPose.offset(2F, 19F, 0F));
        return LayerDefinition.create(mesh, 64, 64);
    }

    @Override
    public void setupAnim(RobotGolemRenderState state) {
        super.setupAnim(state);
        head.yRot = state.yRot * Mth.DEG_TO_RAD;
        head.xRot = state.xRot * Mth.DEG_TO_RAD;
        float swing = Mth.cos(state.walkAnimationPos * 0.6662F) * state.walkAnimationSpeed;
        rightLeg.xRot = swing * 1.4F;
        leftLeg.xRot = -swing * 1.4F;
        if (state.attackTicks > 0) {
            float a = -2.2F * state.attackTicks / 10.0F;
            rightArm.xRot = a;
            leftArm.xRot = a;
        } else {
            rightArm.xRot = -swing;
            leftArm.xRot = swing;
        }
    }
}
