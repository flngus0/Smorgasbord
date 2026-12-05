package flingus.smorgasbord.client.model.entity;

import flingus.smorgasbord.Smorgasbord;
import flingus.smorgasbord.client.render.state.CombatDummyRenderState;
import net.minecraft.client.animation.KeyframeAnimation;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

public class CombatDummyModel extends HumanoidModel<CombatDummyRenderState> {
    public static final ModelLayerLocation LAYER = new ModelLayerLocation(Smorgasbord.id("combat_dummy"), "main");

    private final ModelPart dummyRoot;
    private final ModelPart stand;

    private final KeyframeAnimation hit1;
    private final KeyframeAnimation hit2;
    private final KeyframeAnimation hit3;
    private final KeyframeAnimation crit1;
    private final KeyframeAnimation crit2;

    public CombatDummyModel(ModelPart root) {
        super(root);

        this.dummyRoot = root;
        this.stand = root.getChild("stand");

        this.hit1 = CombatDummyAnimations.hit1.bake(this.dummyRoot);
        this.hit2 = CombatDummyAnimations.hit2.bake(this.dummyRoot);
        this.hit3 = CombatDummyAnimations.hit3.bake(this.dummyRoot);
        this.crit1 = CombatDummyAnimations.crit1.bake(this.dummyRoot);
        this.crit2 = CombatDummyAnimations.crit2.bake(this.dummyRoot);
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        partdefinition.addOrReplaceChild("right_arm", CubeListBuilder.create()
                        .texOffs(40, 16)
                        .addBox(-3.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)),
                PartPose.offset(-5.0F, 2.0F, 0.0F));

        partdefinition.addOrReplaceChild("left_arm", CubeListBuilder.create()
                        .texOffs(32, 48)
                        .addBox(-1.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)),
                PartPose.offset(5.0F, 2.0F, 0.0F));

        partdefinition.addOrReplaceChild("body", CubeListBuilder.create()
                        .texOffs(16, 16)
                        .addBox(-4.0F, 0.0F, -2.0F, 8.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)),
                PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition head = partdefinition.addOrReplaceChild("head", CubeListBuilder.create()
                        .texOffs(0, 0)
                        .addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)),
                PartPose.offset(0.0F, 0.0F, 0.0F));
        head.addOrReplaceChild("hat", CubeListBuilder.create(), PartPose.ZERO);

        partdefinition.addOrReplaceChild("left_leg", CubeListBuilder.create(), PartPose.offset(1.9F, 12.0F, 0.0F));
        partdefinition.addOrReplaceChild("right_leg", CubeListBuilder.create(), PartPose.offset(-1.9F, 12.0F, 0.0F));

        PartDefinition stand = partdefinition.addOrReplaceChild("stand", CubeListBuilder.create(), PartPose.offset(0.0F, 23.0F, 0.0F));

        stand.addOrReplaceChild("pole_r1", CubeListBuilder.create()
                        .texOffs(2, 20)
                        .addBox(-1.0F, -8.0F, -1.0F, 2.0F, 10.0F, 2.0F, new CubeDeformation(0.0F))
                        .texOffs(0, 0)
                        .addBox(-4.0F, 2.0F, -4.0F, 8.0F, 2.0F, 8.0F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(0.0F, -3.0F, 0.0F, 0.0F, -0.7854F, 0.0F));

        return LayerDefinition.create(meshdefinition, 64, 64);
    }

    @Override
    public void setupAnim(CombatDummyRenderState state) {
        this.dummyRoot.resetPose();

        state.walkAnimationSpeed = 0f;

        super.setupAnim(state);

        KeyframeAnimation anim = switch (state.animId) {
            case 1 -> this.hit1;
            case 2 -> this.hit2;
            case 3 -> this.hit3;
            case 4 -> this.crit1;
            case 5 -> this.crit2;
            default -> null;
        };

        this.leftArm.xRot = -0.125f;
        this.leftArm.yRot = 0.12f;
        this.leftArm.zRot = -0.1f;

        this.rightArm.xRot = -0.125f;
        this.rightArm.yRot = -0.12f;
        this.rightArm.zRot = 0.1f;

        if (anim != null) {
            anim.apply(state.hitState, state.ageInTicks);
        }
    }
}