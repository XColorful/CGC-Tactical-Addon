package dev.xcolorful.cgctactical.core.entity.throwable;

import dev.xcolorful.cgctactical.core.api.annotation.PureAiGenerated;
import dev.xcolorful.cgctactical.core.init.registry.ModEntities;
import net.minecraft.world.entity.*;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;

import java.util.List;

/**
 * 这个（上游）类到处硬编码挺傻b的，也不提常量解释啥意思、为啥是这个值
 * 但是一次性代码，也没啥扩展性或后续更新的必要，需要扩展性了再提修改
 * 暂时搁置
 */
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
            if (this.getExtinguishBySmoke() && entity instanceof ThrowableProjectile throwableProjectile) {
                if (shouldBeExtinguished(throwableProjectile)) {
                    this.discard();
                }
                continue;
            }

            if (this.getIgnite() && !entity.fireImmune() && entity instanceof LivingEntity
                    && this.getBoundingBox().intersects(entity.getBoundingBox())) {
                entity.igniteForSeconds(this.getIgniteTime());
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

    public boolean getIgnite() {
        return ignite;
    }
    public int getIgniteTime() {
        return igniteTime;
    }
    public boolean getExtinguishBySmoke() {
        return extinguishBySmoke;
    }

    public void setIgnite(boolean ignite) {
        this.ignite = ignite;
    }
    public void setIgniteTime(int igniteTime) {
        this.igniteTime = igniteTime;
    }
    public void setExtinguishBySmoke(boolean extinguishBySmoke) {
        this.extinguishBySmoke = extinguishBySmoke;
    }
}
