package dev.ryanhcode.sable.mixin.entity.entity_sublevel_collision;

import dev.ryanhcode.sable.api.math.LevelReusedVectors;
import dev.ryanhcode.sable.mixinterface.entity.entity_sublevel_collision.LevelExtension;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(Level.class)
public class LevelMixin implements LevelExtension {

    /**
     * The JOML sink for the current thread.
     * We store vectors here so that {@link dev.ryanhcode.sable.sublevel.entity_collision.SubLevelEntityCollision} doesn't have to
     * repeatedly allocate new vectors. Each thread needs an independent sink because collision calculations mutate every value.
     */
    @Unique
    private final ThreadLocal<LevelReusedVectors> sable$reusedVectors =
            ThreadLocal.withInitial(LevelReusedVectors::new);

    @Override
    public LevelReusedVectors sable$getJOMLSink() {
        return this.sable$reusedVectors.get();
    }
}
