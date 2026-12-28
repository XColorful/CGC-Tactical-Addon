package dev.xcolorful.cgctactical.core.util;

import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.world.entity.AreaEffectCloud;
import org.jetbrains.annotations.NotNull;

/**
 * 之后并到CGC
 */
public class _ParticleUtils {

    public static void setCustomParticle(AreaEffectCloud cloud, @NotNull ParticleOptions particle) {
        // [1.20.1, 1.21.6)
        cloud.setParticle(particle);

        // [1.21.6, )
//        cloud.setCustomParticle(particle);
    }
}
