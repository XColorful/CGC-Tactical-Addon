package dev.xcolorful.cgctactical.core.entity.throwable;

import dev.xcolorful.cgctactical.core.api.annotation.NeedHumanReview;
import dev.xcolorful.cgctactical.core.api.annotation.PureAiGenerated;
import dev.xcolorful.cgctactical.core.init.registry.ModEntities;
import net.minecraft.world.entity.AreaEffectCloud;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;

import java.util.List;

@NeedHumanReview(todo={"getter/setter排版统一按先getter再setter（跟resourcePojo、IGunModelObjectRenderer一样），用getXXX代替isXXX"})
@PureAiGenerated
public class EffectCloudEntity extends AreaEffectCloud {

    private boolean ignite = false;
    private int igniteTime = 2;
    private boolean extinguishBySmoke = false;

    public EffectCloudEntity(EntityType<? extends AreaEffectCloud> type, Level level) {
        super(type, level);
    }

    public EffectCloudEntity(Level level, double x, double y, double z) {
        this(ModEntities.EFFECT_CLOUD.get(), level);
        this.setPos(x, y, z);
    }

    @Override
    public void tick() {
        super.tick();

        Level level = this.level();
        if (level.isClientSide()) return;

        if (tickCount % 10 != 0) return;

        List<Entity> list = level.getEntitiesOfClass(Entity.class, this.getBoundingBox().inflate(0, 2, 0));
        for (Entity entity : list) {
            if (this.isExtinguishBySmoke() && entity instanceof ThrowableProjectile throwableProjectile) {
                if (shouldBeExtinguished(throwableProjectile)) {
                    this.discard();
                }
                continue;
            }

            if (this.isIgnite() && !entity.fireImmune() && entity instanceof LivingEntity
                    && this.getBoundingBox().intersects(entity.getBoundingBox())) {
                entity.setSecondsOnFire(this.getIgniteTime());
            }
        }
    }

    public boolean shouldBeExtinguished(ThrowableProjectile throwableProjectile) {
        return throwableProjectile.tickCount >= 40 && throwableProjectile.position().distanceToSqr(this.position()) < 25;
    }

    @Override
    public @NotNull EntityDimensions getDimensions(@NotNull Pose pose) {
        return EntityDimensions.scalable(this.getRadius() * 2.0F, 0.5F);
    }

    // --------Getter & Setter--------

    public boolean isIgnite() {
        return ignite;
    }
    public void setIgnite(boolean ignite) {
        this.ignite = ignite;
    }
    public boolean isExtinguishBySmoke() {
        return extinguishBySmoke;
    }
    public void setExtinguishBySmoke(boolean extinguishBySmoke) {
        this.extinguishBySmoke = extinguishBySmoke;
    }
    public int getIgniteTime() {
        return igniteTime;
    }
    public void setIgniteTime(int igniteTime) {
        this.igniteTime = igniteTime;
    }
}
