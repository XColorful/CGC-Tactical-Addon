package dev.xcolorful.cgctactical.core.throwable.projectile.impact.explode;

import com.google.common.collect.Sets;
import dev.xcolorful.cgctactical.core.api.annotation.PureAiGenerated;
import dev.xcolorful.cgctactical.core.network.message.world.S2CMessageNearbyExplosion;
import dev.xcolorful.cgctactical.core.util.SendUtils;
import dev.xcolorful.customgun.core.util.EntityUtils;
import dev.xcolorful.customgun.core.util.Mth;
import net.minecraft.util.Util;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.PrimedTnt;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.level.Explosion;
import net.minecraft.world.level.ExplosionDamageCalculator;
import net.minecraft.world.level.ServerExplosion;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Set;

/**
 * 跟 {@link dev.xcolorful.customgun.core.projectile.impact._TempExplode} 坐一桌
 */
@PureAiGenerated(comments = "待CGC提一个公共爆炸类实现")
public class CustomExplosion extends ServerExplosion {

    private final ServerLevel level;
    private final double x;
    private final double y;
    private final double z;
    @Nullable
    private final Entity source;
    private final float radius;
    private final DamageSource damageSource;
    private final ExplosionDamageCalculator damageCalculator;
    private final double damage;
    private int fireTime;
    private float damageMultiplier;
    private double screenShakeTime = 20;
    private double screenShakeAmplitude = 50;
    private float destroyMultiplier = 1.0f;

    public CustomExplosion(ServerLevel pLevel, @Nullable Entity pSource, @Nullable DamageSource source, @Nullable ExplosionDamageCalculator pDamageCalculator,
                           double damage, double pToBlowX, double pToBlowY, double pToBlowZ, float pRadius,
                           Explosion.BlockInteraction pBlockInteraction) {
        super(pLevel, pSource, source, pDamageCalculator, new Vec3(pToBlowX, pToBlowY, pToBlowZ), pRadius, false, pBlockInteraction);
        this.level = pLevel;
        this.source = pSource;
        this.radius = pRadius;
        this.damageSource = source == null ? pLevel.damageSources().explosion(this) : source;
        this.damageCalculator = pDamageCalculator == null ? new ExplosionDamageCalculator() : pDamageCalculator;
        this.x = pToBlowX;
        this.y = pToBlowY;
        this.z = pToBlowZ;
        this.damage = damage;
    }

    public CustomExplosion(ServerLevel pLevel, @NotNull Entity pSource, double damage, float pRadius, Explosion.BlockInteraction pBlockInteraction) {
        this(pLevel, pSource, null, null, damage, pSource.getX(), pSource.getY(), pSource.getZ(), pRadius, pBlockInteraction);
    }

    public CustomExplosion setFireTime(int fireTime) {
        this.fireTime = fireTime;
        return this;
    }

    public CustomExplosion setDamageMultiplier(float damageMultiplier) {
        this.damageMultiplier = damageMultiplier;
        return this;
    }

    public void setDestroyMultiplier(float destroyMultiplier) {
        this.destroyMultiplier = destroyMultiplier;
    }

    public void setScreenShakeTime(double screenShakeTime) {
        this.screenShakeTime = screenShakeTime;
    }

    public void setScreenShakeAmplitude(double screenShakeAmplitude) {
        this.screenShakeAmplitude = screenShakeAmplitude;
    }

    @Override
    public int explode() {
        if (!this.level.isClientSide()) {
            if (this.source != null) {
                SendUtils.sendMessageToNearbyPlayers(this.source,
                        new S2CMessageNearbyExplosion(new Vec3(this.x, this.y, this.z), (float) screenShakeTime, this.radius * 2, (float) screenShakeAmplitude));
            }
        }
        this.level.gameEvent(this.source, GameEvent.EXPLODE, new Vec3(this.x, this.y, this.z));
        Set<BlockPos> set = Sets.newHashSet();

        for (int j = 0; j < 16; ++j) {
            for (int k = 0; k < 16; ++k) {
                for (int l = 0; l < 16; ++l) {
                    if (j == 0 || j == 15 || k == 0 || k == 15 || l == 0 || l == 15) {
                        double d0 = (float) j / 15.0F * 2.0F - 1.0F;
                        double d1 = (float) k / 15.0F * 2.0F - 1.0F;
                        double d2 = (float) l / 15.0F * 2.0F - 1.0F;
                        double d3 = Math.sqrt(d0 * d0 + d1 * d1 + d2 * d2);
                        d0 /= d3;
                        d1 /= d3;
                        d2 /= d3;
                        float f = this.radius * (0.4F + this.level.getRandom().nextFloat() * 0.3F) * destroyMultiplier;
                        double d4 = this.x;
                        double d6 = this.y;
                        double d8 = this.z;

                        for (; f > 0.0F; f -= 0.22500001F) {
                            BlockPos blockpos = BlockPos.containing(d4, d6, d8);
                            BlockState blockstate = this.level.getBlockState(blockpos);
                            FluidState fluidstate = this.level.getFluidState(blockpos);
                            if (!this.level.isInWorldBounds(blockpos)) {
                                break;
                            }

                            Optional<Float> optional = this.damageCalculator.getBlockExplosionResistance(this, this.level, blockpos, blockstate, fluidstate);
                            if (optional.isPresent()) {
                                f -= (optional.get() + 1F) * 0.3F;
                            }

                            if (f > 0.0F && this.damageCalculator.shouldBlockExplode(this, this.level, blockpos, blockstate, f)) {
                                set.add(blockpos);
                            }

                            d4 += d0 * (double) 0.3F;
                            d6 += d1 * (double) 0.3F;
                            d8 += d2 * (double) 0.3F;
                        }
                    }
                }
            }
        }

        List<BlockPos> blocks = new ArrayList<>(set);

        float diameter = this.radius * 2.0F;
        int x0 = Mth.floor(this.x - (double) diameter - 1.0D);
        int x1 = Mth.floor(this.x + (double) diameter + 1.0D);
        int y0 = Mth.floor(this.y - (double) diameter - 1.0D);
        int y1 = Mth.floor(this.y + (double) diameter + 1.0D);
        int z0 = Mth.floor(this.z - (double) diameter - 1.0D);
        int z1 = Mth.floor(this.z + (double) diameter + 1.0D);
        List<Entity> list = this.level.getEntities(this.source, new AABB(x0, y0, z0, x1, y1, z1));
        onExplosionDetonate(this.level, this, list, blocks);
        Vec3 position = new Vec3(this.x, this.y, this.z);

        for (Entity entity : list) {
            if (!entity.ignoreExplosion(this)) {
                double distanceRate = Math.sqrt(entity.distanceToSqr(position)) / (double) diameter;
                if (distanceRate <= 1.0D) {
                    double xDistance = entity.getX() - this.x;
                    double yDistance = (entity instanceof PrimedTnt ? entity.getY() : entity.getEyeY()) - this.y;
                    double zDistance = entity.getZ() - this.z;
                    double distance = Math.sqrt(xDistance * xDistance + yDistance * yDistance + zDistance * zDistance);

                    if (distance != 0.0D) {
                        double seenPercent = Mth.clamp(ServerExplosion.getSeenPercent(position, entity), 0.01, Double.POSITIVE_INFINITY);
                        double damagePercent = (1.0D - distanceRate) * seenPercent;
                        double damageFinal = (damagePercent * damagePercent + damagePercent) * damage / 2.0;

                        if (entity instanceof Monster monster) {
                            EntityUtils.hurt(monster, this.damageSource, (float) damageFinal * (1 + 0.2f * this.damageMultiplier));
                        } else {
                            EntityUtils.hurt(entity, this.damageSource, (float) damageFinal);
                        }

                        if (fireTime > 0) {
                            entity.igniteForSeconds(fireTime);
                        }
                    }
                }
            }
        }

        if (this.getBlockInteraction() != Explosion.BlockInteraction.KEEP) {
            this.interactWithBlocks(blocks);
        }

        return blocks.size();
    }

    private void interactWithBlocks(List<BlockPos> blocks) {
        Util.shuffle(blocks, this.level.getRandom());
        for (BlockPos blockpos : blocks) {
            this.level.getBlockState(blockpos).onExplosionHit(this.level, blockpos, this,
                    (stack, dropPos) -> Block.popResource(this.level, dropPos, stack));
        }
    }

    @ApiStatus.Internal
    public static void onExplosionDetonate(ServerLevel level, CustomExplosion explosion, List<Entity> list, List<BlockPos> blocks) {
        // mixin注入点
    }
}
