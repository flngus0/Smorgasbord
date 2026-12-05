package flingus.smorgasbord.client.model.entity;

import flingus.smorgasbord.Smorgasbord;
import net.minecraft.client.animation.KeyframeAnimation;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;

public class MothModel extends EntityModel<LivingEntityRenderState> {
    public static final ModelLayerLocation LAYER = new ModelLayerLocation(Smorgasbord.id("moth"), "main");
    private final KeyframeAnimation flyAnimation;

    public final ModelPart root;
    public final ModelPart body;
    public final ModelPart head;
    public final ModelPart bone;
    public final ModelPart bone2;
    public final ModelPart wingL;
    public final ModelPart wingR;

    public MothModel(ModelPart root) {
        super(root);

        this.root = root.getChild("root");
        this.body = this.root.getChild("body");
        this.head = this.body.getChild("head");
        this.bone = this.head.getChild("bone");
        this.bone2 = this.head.getChild("bone2");
        this.wingL = this.body.getChild("wingL");
        this.wingR = this.body.getChild("wingR");

        this.flyAnimation = MothAnimations.fly.bake(this.root);
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition root = partdefinition.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.0F, 27.0F, 0.0F));

        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 12).addBox(-0.5F, 0.0F, -1.0F, 6.0F, 6.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(0, 21).addBox(0.0F, 0.5F, 2.0F, 5.0F, 5.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(0, 29).addBox(0.5F, 1.0F, 5.0F, 4.0F, 4.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(-1.5F, -1.0F, -5.0F, 8.0F, 8.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(-2.5F, -12.0F, 0.0F));

        PartDefinition leg6_r1 = body.addOrReplaceChild("leg6_r1", CubeListBuilder.create().texOffs(6, 35).addBox(0.0F, 0.0F, -0.5F, 0.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 6.0F, -0.5F, 0.0F, 0.0F, 0.1745F));

        PartDefinition leg5_r1 = body.addOrReplaceChild("leg5_r1", CubeListBuilder.create().texOffs(8, 40).addBox(0.0F, 0.0F, -0.5F, 0.0F, 4.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(4, 35).addBox(0.0F, 0.0F, -2.5F, 0.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5F, 6.0F, -2.5F, 0.0F, 0.0F, 0.1745F));

        PartDefinition leg3_r1 = body.addOrReplaceChild("leg3_r1", CubeListBuilder.create().texOffs(2, 35).addBox(0.0F, 0.0F, -0.5F, 0.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.5F, 6.0F, -0.5F, 0.0F, 0.0F, -0.1745F));

        PartDefinition leg2_r1 = body.addOrReplaceChild("leg2_r1", CubeListBuilder.create().texOffs(8, 35).addBox(0.0F, 0.0F, -0.5F, 0.0F, 4.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(0, 35).addBox(0.0F, 0.0F, -2.5F, 0.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.5F, 6.0F, -2.5F, 0.0F, 0.0F, -0.1745F));

        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create().texOffs(24, 0).addBox(-4.0F, -4.0F, 1.0F, 6.0F, 6.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(3.5F, 4.0F, -8.0F));

        PartDefinition bone = head.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offset(1.0F, -4.0F, 1.0F));

        PartDefinition antenna1_r1 = bone.addOrReplaceChild("antenna1_r1", CubeListBuilder.create().texOffs(24, 16).addBox(0.0F, -8.0F, 0.0F, 8.0F, 8.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.1745F, 0.0F));

        PartDefinition bone2 = head.addOrReplaceChild("bone2", CubeListBuilder.create(), PartPose.offset(-3.0F, -4.0F, 1.0F));

        PartDefinition antenna2_r1 = bone2.addOrReplaceChild("antenna2_r1", CubeListBuilder.create().texOffs(24, 8).addBox(-8.0F, -8.0F, 0.0F, 8.0F, 8.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.1745F, 0.0F));

        PartDefinition wingL = body.addOrReplaceChild("wingL", CubeListBuilder.create(), PartPose.offset(5.0F, 0.0F, 0.0F));

        PartDefinition wingL2_r1 = wingL.addOrReplaceChild("wingL2_r1", CubeListBuilder.create().texOffs(0, 24).addBox(0.0F, 0.0F, 0.0F, 16.0F, 0.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5F, 0.0F, -1.0F, 0.0F, 0.0F, -0.0873F));

        PartDefinition wingL1_r1 = wingL.addOrReplaceChild("wingL1_r1", CubeListBuilder.create().texOffs(0, 24).addBox(0.0F, 0.0F, 0.0F, 16.0F, 0.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5F, 0.0F, -1.0F, 0.0F, 0.1745F, -0.2618F));

        PartDefinition wingR = body.addOrReplaceChild("wingR", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition wingR2_r1 = wingR.addOrReplaceChild("wingR2_r1", CubeListBuilder.create().texOffs(0, 40).addBox(-16.0F, 0.0F, 0.0F, 16.0F, 0.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5F, 0.0F, -1.0F, 0.045F, 0.0058F, 0.0041F));

        PartDefinition wingR1_r1 = wingR.addOrReplaceChild("wingR1_r1", CubeListBuilder.create().texOffs(0, 40).addBox(-16.0F, 0.0F, 0.0F, 16.0F, 0.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5F, 0.0F, -1.0F, 0.0F, -0.1745F, 0.2618F));

        return LayerDefinition.create(meshdefinition, 64, 64);
    }

    @Override
    public void setupAnim(LivingEntityRenderState state) {
        super.setupAnim(state);
        this.root.resetPose();
        this.flyAnimation.apply((long) (state.ageInTicks * 50), 1);

        this.body.yRot = state.yRot * ((float)Math.PI / 180);
        this.body.xRot = (float)Math.toRadians(Math.clamp(state.xRot, -20, 20));
    }
}