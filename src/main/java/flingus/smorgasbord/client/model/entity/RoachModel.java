package flingus.smorgasbord.client.model.entity;

import flingus.smorgasbord.Smorgasbord;
import net.minecraft.client.animation.KeyframeAnimation;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;

public class RoachModel extends EntityModel<LivingEntityRenderState> {
	public static final ModelLayerLocation LAYER = new ModelLayerLocation(Smorgasbord.id("roach"), "main");
	private final KeyframeAnimation idleAnimation;
	private final KeyframeAnimation walkAnimation;

	private final ModelPart brleg;
	private final ModelPart mrleg;
	private final ModelPart trleg;
	private final ModelPart blleg;
	private final ModelPart tlleg;
	private final ModelPart mlleg;
	private final ModelPart body;
	private final ModelPart attenna;

	public RoachModel(ModelPart root) {
		super(root);

		this.brleg = root.getChild("brleg");
		this.mrleg = root.getChild("mrleg");
		this.trleg = root.getChild("trleg");
		this.blleg = root.getChild("blleg");
		this.tlleg = root.getChild("tlleg");
		this.mlleg = root.getChild("mlleg");
		this.body = root.getChild("body");
		this.attenna = root.getChild("attenna");

		this.idleAnimation = RoachAnimations.idle.bake(this.root);
		this.walkAnimation = RoachAnimations.walk.bake(this.root);
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition brleg = partdefinition.addOrReplaceChild("brleg", CubeListBuilder.create(), PartPose.offset(0.9659F, 23.2588F, 1.0F));

		PartDefinition cube_r1 = brleg.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(5, 14).addBox(-1.0F, 0.0F, 0.5F, 4.0F, 0.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.2618F));

		PartDefinition mrleg = partdefinition.addOrReplaceChild("mrleg", CubeListBuilder.create(), PartPose.offset(0.9659F, 23.2588F, 1.0F));

		PartDefinition cube_r2 = mrleg.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(6, 13).addBox(-1.0F, 0.0F, -0.5F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.2618F));

		PartDefinition trleg = partdefinition.addOrReplaceChild("trleg", CubeListBuilder.create(), PartPose.offset(0.9659F, 23.2588F, -1.0F));

		PartDefinition cube_r3 = trleg.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(6, 11).addBox(-1.0F, 0.0F, -0.5F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.2618F));

		PartDefinition blleg = partdefinition.addOrReplaceChild("blleg", CubeListBuilder.create(), PartPose.offset(-0.9659F, 23.2588F, 1.0F));

		PartDefinition cube_r4 = blleg.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(5, 14).mirror().addBox(-3.0F, 0.0F, 0.5F, 4.0F, 0.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.2618F));

		PartDefinition tlleg = partdefinition.addOrReplaceChild("tlleg", CubeListBuilder.create(), PartPose.offset(-0.9659F, 23.2588F, -1.0F));

		PartDefinition cube_r5 = tlleg.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(6, 11).mirror().addBox(-3.0F, 0.0F, -0.5F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.2618F));

		PartDefinition mlleg = partdefinition.addOrReplaceChild("mlleg", CubeListBuilder.create(), PartPose.offset(-0.9659F, 23.2588F, 1.0F));

		PartDefinition cube_r6 = mlleg.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(6, 13).mirror().addBox(-3.0F, 0.0F, -0.5F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.2618F));

		PartDefinition body = partdefinition.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 16).addBox(-3.0F, -1.0F, -2.0F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(0, 0).addBox(-6.0F, -0.5F, -5.0F, 9.0F, 0.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offset(1.5F, 23.5F, 0.5F));

		PartDefinition attenna = partdefinition.addOrReplaceChild("attenna", CubeListBuilder.create(), PartPose.offset(0.0F, 23.0F, -1.5F));

		PartDefinition cube_r7 = attenna.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(12, 16).addBox(-1.5F, 0.0F, -3.0F, 3.0F, 0.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.3927F, 0.0F, 0.0F));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void setupAnim(LivingEntityRenderState state) {
		super.setupAnim(state);
		this.root.resetPose();

		this.idleAnimation.apply((long) (state.ageInTicks * 50.0F), 1.0F);

		float walkSpeed = Math.min(state.walkAnimationSpeed * 2.5F, 1.0F);
		if (walkSpeed > 0.01F) {
			this.walkAnimation.apply((long) (state.walkAnimationPos * 120.0F), walkSpeed);
		}
	}
}