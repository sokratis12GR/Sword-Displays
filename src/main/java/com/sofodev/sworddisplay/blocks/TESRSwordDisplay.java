package com.sofodev.sworddisplay.blocks;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import com.sofodev.sworddisplay.config.SDClientConfig;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.core.Direction;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;

import static com.sofodev.sworddisplay.blocks.SwordDisplayBlock.IS_REVERSE;
import static com.sofodev.sworddisplay.blocks.SwordWallDisplayBlock.IS_WALL_DISPLAY;

@OnlyIn(Dist.CLIENT)
public class TESRSwordDisplay implements BlockEntityRenderer<SwordDisplayTile> {

    private static final double[] NORTH_SOUTH_SLOT_X_PX = {3.2D, 8.0D, 12.8D};
    private static final double[] EAST_WEST_SLOT_X_PX = {5.0D, 8.0D, 11.0D};

    private final ItemRenderer renderer;

    public TESRSwordDisplay(BlockEntityRendererProvider.Context dispatcher) {
        this.renderer = dispatcher.getItemRenderer();
    }

    public void renderItem(SwordDisplayTile tile, ItemStack stack, float partialTicks, PoseStack matrix, MultiBufferSource buffer, int combinedLight, int combinedOverlay) {
        matrix.pushPose();

        boolean isReverse = tile.getBlockState().getValue(IS_REVERSE);
        boolean isWallDisplay = tile.getBlockState().getOptionalValue(IS_WALL_DISPLAY).orElse(false);
        boolean isPlaqueWall = tile.getBlockState().getBlock() instanceof PlaqueWallBlock;
        Direction facing = tile.getBlockState().getValue(SwordDisplayBlock.FACING);

        double standardScale = SDClientConfig.get(SDClientConfig.STANDARD_SCALE, 1.0D);
        var fullSize = new Vec3(standardScale, standardScale, standardScale);
        double wallScale = isPlaqueWall
                ? 0.66D * SDClientConfig.get(SDClientConfig.PLAQUE_WALL_SCALE, 1.0D)
                : 0.33D * SDClientConfig.get(SDClientConfig.WALL_SCALE, 1.0D);
        var wallSize = new Vec3(wallScale, wallScale, wallScale);
        double standardY = 0.6D + SDClientConfig.get(SDClientConfig.STANDARD_Y_OFFSET, 0.0D) / 16.0D;
        double wallY = 0.5D + SDClientConfig.get(SDClientConfig.WALL_Y_OFFSET, 0.0D) / 16.0D;
        var middleLocation = new Vec3(0.5D, standardY, 0.5D);

        if (!isWallDisplay) translateAndScale(matrix, middleLocation, fullSize);
        else {
            switch (facing) {
                case EAST -> translateAndScale(matrix, new Vec3(0.825D, wallY, 0.5D), wallSize);
                case WEST -> translateAndScale(matrix, new Vec3(0.175D, wallY, 0.5D), wallSize);
                case SOUTH -> translateAndScale(matrix, new Vec3(0.5D, wallY, 0.825D), wallSize);
                case NORTH -> translateAndScale(matrix, new Vec3(0.5D, wallY, 0.175D), wallSize);
            }
        }

        if (isReverse) {
            applyReverseTransform(matrix);
        }

        applyIdleAnimation(tile, partialTicks, matrix);

        matrix.mulPose(Axis.YP.rotationDegrees(tile.getHorizontalRotation() * 45.0F));
        applyFacingRotation(matrix, facing, isReverse);
        matrix.mulPose(Axis.ZP.rotationDegrees(-tile.getTiltRotation() * 45.0F));

        renderer.renderStatic(stack, ItemDisplayContext.FIXED, combinedLight, combinedOverlay, matrix, buffer, tile.getLevel(), 1);

        matrix.popPose();
    }

    /** Optional client-side spin and bob for single-weapon displays. */
    private void applyIdleAnimation(SwordDisplayTile tile, float partialTicks, PoseStack matrix) {
        double spinSpeed = SDClientConfig.get(SDClientConfig.SPIN_SPEED, 0.0D);
        boolean bob = SDClientConfig.get(SDClientConfig.BOB, false);
        if ((spinSpeed <= 0.0D && !bob) || tile.getLevel() == null) return;
        // Offset by position so neighbouring displays don't move in lockstep.
        long seed = tile.getBlockPos().asLong();
        double ticks = tile.getLevel().getGameTime() + partialTicks + (seed & 0xFF);
        if (bob) matrix.translate(0.0D, Math.sin(ticks / 10.0D) * 0.03D, 0.0D);
        if (spinSpeed > 0.0D) matrix.mulPose(Axis.YP.rotationDegrees((float) ((ticks / 20.0D * spinSpeed) % 360.0D)));
    }

    private void translateAndScale(PoseStack matrix, Vec3 location, Vec3 scale) {
        matrix.translate(location.x, location.y, location.z);
        matrix.scale((float) scale.x, (float) scale.y, (float) scale.z);
    }

    private void applyReverseTransform(PoseStack matrix) {
        matrix.translate(0, 0.03D, 0);
        matrix.scale(0.94F, 0.94F, 0.94F);
    }

    private void applyFacingRotation(PoseStack matrix, Direction facing, boolean isReverse) {
        if (isReverse) {
            switch (facing) {
                case WEST, EAST -> rotateItem(matrix, 0, 90f, -45f);
                case NORTH, SOUTH -> rotateItem(matrix, 0, 180f, -45f);
            }
        } else {
            switch (facing) {
                case WEST, EAST -> rotateItem(matrix, 180f, 90f, -45f);
                case NORTH, SOUTH -> rotateItem(matrix, 180f, 180f, -45f);
            }
        }
    }

    private void rotateItem(PoseStack matrix, float a, float b, float c) {
        matrix.mulPose(Axis.XP.rotationDegrees(a));
        matrix.mulPose(Axis.YP.rotationDegrees(b));
        matrix.mulPose(Axis.ZP.rotationDegrees(c));
    }

    @Override
    public void render(SwordDisplayTile tile, float partialTicks, PoseStack matrix, MultiBufferSource buffer, int combinedLight, int combinedOverlay) {
        if (tile.isRack()) {
            renderRack(tile, matrix, buffer, combinedLight, combinedOverlay);
            return;
        }
        ItemStack sword = tile.getSword();
        if (!sword.isEmpty()) {
            this.renderItem(tile, sword, partialTicks, matrix, buffer, combinedLight, combinedOverlay);
        }
    }

    private void renderRack(SwordDisplayTile tile, PoseStack matrix, MultiBufferSource buffer, int combinedLight, int combinedOverlay) {
        Direction facing = tile.getBlockState().getValue(SwordDisplayBlock.FACING);
        boolean isWallDisplay = tile.getBlockState().getOptionalValue(IS_WALL_DISPLAY).orElse(false);
        boolean isCase = tile.getBlockState().getBlock() instanceof RackCaseBlock;
        boolean eastWest = facing == Direction.EAST || facing == Direction.WEST;

        double mountZPixels = isWallDisplay ? (eastWest ? 3.25D : 13.75D)
                : isCase ? (eastWest ? 3.25D : 12.75D)
                : (eastWest ? 5.25D : 10.75D);
        double mountYPixels = (isWallDisplay ? 8.0D : 10.0D) + SDClientConfig.get(SDClientConfig.RACK_Y_OFFSET, 0.0D);
        float rackScale = (float) SDClientConfig.get(SDClientConfig.RACK_SCALE, 1.0D);
        double[] slotXPixels = eastWest ? EAST_WEST_SLOT_X_PX : NORTH_SOUTH_SLOT_X_PX;

        matrix.pushPose();
        matrix.translate(0.5D, 0.0D, 0.5D);
        matrix.mulPose(Axis.YP.rotationDegrees(facing.toYRot()));

        for (int i = 0; i < 3; i++) {
            ItemStack weapon = tile.getWeapon(i);
            if (weapon.isEmpty()) continue;
            matrix.pushPose();
            matrix.translate((slotXPixels[i] - 8.0D) / 16.0D, mountYPixels / 16.0D, (mountZPixels - 8.0D) / 16.0D);
            matrix.scale(0.33F * rackScale, 0.44F * rackScale, 0.33F * rackScale);
            matrix.mulPose(Axis.YP.rotationDegrees(tile.getRackHorizontalRotation(i) * 45.0F));
            matrix.mulPose(Axis.ZP.rotationDegrees(-tile.getRackTiltRotation(i) * 45.0F));
            rotateItem(matrix, 180.0F, 180.0F, -45.0F);
            renderer.renderStatic(weapon, ItemDisplayContext.FIXED, combinedLight, combinedOverlay, matrix, buffer, tile.getLevel(), 1);
            matrix.popPose();
        }
        matrix.popPose();
    }

    @Override
    public boolean shouldRenderOffScreen(SwordDisplayTile p_112306_) {
        return SDClientConfig.get(SDClientConfig.RENDER_OFF_SCREEN, true);
    }

    @Override
    public int getViewDistance() {
        return SDClientConfig.get(SDClientConfig.RENDER_DISTANCE, 256);
    }

}