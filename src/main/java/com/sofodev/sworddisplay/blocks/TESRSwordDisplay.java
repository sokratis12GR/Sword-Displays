package com.sofodev.sworddisplay.blocks;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import com.sofodev.sworddisplay.config.SDClientConfig;
import com.sofodev.thedragonlib.client.util.PoseStackHelper;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.phys.Vec3;

import static com.sofodev.sworddisplay.blocks.SwordDisplayBlock.IS_REVERSE;
import static com.sofodev.sworddisplay.blocks.SwordWallDisplayBlock.IS_WALL_DISPLAY;

public class TESRSwordDisplay implements BlockEntityRenderer<SwordDisplayTile, TESRSwordDisplay.State> {


    private static final double[] NORTH_SOUTH_SLOT_X_PX = {3.2D, 8.0D, 12.8D};
    private static final double[] EAST_WEST_SLOT_X_PX = {5.0D, 8.0D, 11.0D};

    public TESRSwordDisplay(BlockEntityRendererProvider.Context context) {
    }

    public static class State extends BlockEntityRenderState {
        final ItemStackRenderState sword = new ItemStackRenderState();
        final ItemStackRenderState[] rackSwords = {new ItemStackRenderState(), new ItemStackRenderState(), new ItemStackRenderState()};
        final int[] rackHorizontal = new int[3];
        final int[] rackTilt = new int[3];
        boolean rack;
        boolean reverse;
        boolean wallDisplay;
        boolean caseDisplay;
        boolean plaqueWall;
        int horizontalRotation;
        int tiltRotation;
        double animationTicks;
        Direction facing = Direction.NORTH;
    }

    @Override
    public State createRenderState() {
        return new State();
    }

    @Override
    public void extractRenderState(SwordDisplayTile tile, State state, float partialTick, Vec3 cameraPosition, ModelFeatureRenderer.CrumblingOverlay breakProgress) {
        BlockEntityRenderer.super.extractRenderState(tile, state, partialTick, cameraPosition, breakProgress);
        var blockState = tile.getBlockState();
        String blockName = BuiltInRegistries.BLOCK.getKey(blockState.getBlock()).getPath();
        state.plaqueWall = blockName.endsWith("_wall_display_plaque");
        state.reverse = blockState.getValue(IS_REVERSE);
        state.rack = blockName.endsWith("_rack");
        state.wallDisplay = blockState.getOptionalValue(IS_WALL_DISPLAY).orElse(false);
        state.caseDisplay = blockName.contains("_sword_case_");
        state.facing = blockState.getValue(SwordDisplayBlock.FACING);
        state.horizontalRotation = tile.getHorizontalRotation();
        state.tiltRotation = tile.getTiltRotation();
        // Offset by position so neighbouring displays don't animate in lockstep.
        state.animationTicks = tile.getLevel() == null ? 0.0D
                : tile.getLevel().getGameTime() + partialTick + (tile.getBlockPos().asLong() & 0xFF);
        Minecraft.getInstance().getItemModelResolver().updateForTopItem(
                state.sword, tile.getSword(), ItemDisplayContext.FIXED, tile.getLevel(), null, 1);
        if (state.rack) for (int i = 0; i < 3; i++) {
            state.rackHorizontal[i] = tile.getRackHorizontalRotation(i);
            state.rackTilt[i] = tile.getRackTiltRotation(i);
            Minecraft.getInstance().getItemModelResolver().updateForTopItem(
                    state.rackSwords[i], tile.getWeapon(i), ItemDisplayContext.FIXED, tile.getLevel(), null, 1);
        }
    }

    @Override
    public void submit(State state, PoseStack pose, SubmitNodeCollector collector, CameraRenderState camera) {
        if (state.rack) {
            // Rotate rack-local slot positions with the block facing.
            pose.pushPose();
            pose.translate(0.5D, 0.0D, 0.5D);
            pose.mulPose(Axis.YP.rotationDegrees(state.facing.toYRot()));

            final boolean eastWest = state.facing == Direction.EAST || state.facing == Direction.WEST;
            final double mountZPixels;
            if (state.wallDisplay) {
                mountZPixels = eastWest ? 3.25D : 13.75D;
            } else if (state.caseDisplay) {
                mountZPixels = eastWest ? 3.25D : 12.75D;
            } else {
                mountZPixels = eastWest ? 5.25D : 10.75D;
            }
            final double mountYPixels = (state.wallDisplay ? 8.0D : 10.0D) + SDClientConfig.get(SDClientConfig.RACK_Y_OFFSET, 0.0D);
            final float rackScale = (float) SDClientConfig.get(SDClientConfig.RACK_SCALE, 1.0D);
            final double[] slotXPixels = eastWest ? EAST_WEST_SLOT_X_PX : NORTH_SOUTH_SLOT_X_PX;

            for (int i = 0; i < 3; i++) {
                if (state.rackSwords[i].isEmpty()) continue;
                pose.pushPose();
                pose.translate((slotXPixels[i] - 8.0D) / 16.0D,
                        mountYPixels / 16.0D,
                        (mountZPixels - 8.0D) / 16.0D);

                pose.scale(0.33F * rackScale, 0.44F * rackScale, 0.33F * rackScale);
                pose.mulPose(Axis.YP.rotationDegrees(state.rackHorizontal[i] * 45.0F));
                pose.mulPose(Axis.ZP.rotationDegrees(-state.rackTilt[i] * 45.0F));
                PoseStackHelper.rotateItem(pose, 180.0F, 180.0F, -45.0F);
                state.rackSwords[i].submit(pose, collector, state.lightCoords, OverlayTexture.NO_OVERLAY, 0);
                pose.popPose();
            }
            pose.popPose();
            return;
        }
        if (state.sword.isEmpty()) return;
        pose.pushPose();
        if (!state.wallDisplay) {
            double standardScale = SDClientConfig.get(SDClientConfig.STANDARD_SCALE, 1.0D);
            double standardY = 0.6D + SDClientConfig.get(SDClientConfig.STANDARD_Y_OFFSET, 0.0D) / 16.0D;
            PoseStackHelper.translateAndScale(pose, new Vec3(0.5D, standardY, 0.5D), new Vec3(standardScale, standardScale, standardScale));
        } else {
            // Plaques display a larger weapon; original wall displays keep their scale.
            double size = state.plaqueWall
                    ? 0.66D * SDClientConfig.get(SDClientConfig.PLAQUE_WALL_SCALE, 1.0D)
                    : 0.33D * SDClientConfig.get(SDClientConfig.WALL_SCALE, 1.0D);
            double wallY = 0.5D + SDClientConfig.get(SDClientConfig.WALL_Y_OFFSET, 0.0D) / 16.0D;
            Vec3 scale = new Vec3(size, size, size);
            switch (state.facing) {
                case EAST -> PoseStackHelper.translateAndScale(pose, new Vec3(0.825D, wallY, 0.5D), scale);
                case WEST -> PoseStackHelper.translateAndScale(pose, new Vec3(0.175D, wallY, 0.5D), scale);
                case SOUTH -> PoseStackHelper.translateAndScale(pose, new Vec3(0.5D, wallY, 0.825D), scale);
                case NORTH -> PoseStackHelper.translateAndScale(pose, new Vec3(0.5D, wallY, 0.175D), scale);
                default -> { }
            }
        }
        if (state.reverse) {
            pose.translate(0, 0.03D, 0);
            pose.scale(0.94F, 0.94F, 0.94F);
        }
        applyIdleAnimation(pose, state.animationTicks);
        pose.mulPose(Axis.YP.rotationDegrees(state.horizontalRotation * 45.0F));
        applyFacingRotation(pose, state.facing, state.reverse);
        pose.mulPose(Axis.ZP.rotationDegrees(-state.tiltRotation * 45.0F));
        state.sword.submit(pose, collector, state.lightCoords, OverlayTexture.NO_OVERLAY, 0);
        pose.popPose();
    }

    private static void applyFacingRotation(PoseStack pose, Direction facing, boolean reverse) {
        if (reverse) {
            switch (facing) {
                case WEST, EAST -> PoseStackHelper.rotateItem(pose, 0, 90f, -45f);
                case NORTH, SOUTH -> PoseStackHelper.rotateItem(pose, 0, 180f, -45f);
                default -> {
                }
            }
        } else {
            switch (facing) {
                case WEST, EAST -> PoseStackHelper.rotateItem(pose, 180f, 90f, -45f);
                case NORTH, SOUTH -> PoseStackHelper.rotateItem(pose, 180f, 180f, -45f);
                default -> {
                }
            }
        }
    }

    /** Optional client-side spin and bob for single-weapon displays. */
    private static void applyIdleAnimation(PoseStack pose, double ticks) {
        double spinSpeed = SDClientConfig.get(SDClientConfig.SPIN_SPEED, 0.0D);
        boolean bob = SDClientConfig.get(SDClientConfig.BOB, false);
        if (bob) pose.translate(0.0D, Math.sin(ticks / 10.0D) * 0.03D, 0.0D);
        if (spinSpeed > 0.0D) pose.mulPose(Axis.YP.rotationDegrees((float) ((ticks / 20.0D * spinSpeed) % 360.0D)));
    }

    @Override
    public boolean shouldRenderOffScreen() {
        return SDClientConfig.get(SDClientConfig.RENDER_OFF_SCREEN, true);
    }

    @Override
    public int getViewDistance() {
        return SDClientConfig.get(SDClientConfig.RENDER_DISTANCE, 256);
    }
}
