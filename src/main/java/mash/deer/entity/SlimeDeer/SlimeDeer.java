package mash.deer.entity.SlimeDeer;

import mash.deer.register.EntityRegister;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.util.RandomSource;
import net.minecraft.world.Difficulty;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.monster.Slime;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.animatable.SingletonGeoAnimatable;
import software.bernie.geckolib.core.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.core.animation.AnimatableManager.ControllerRegistrar;
import software.bernie.geckolib.util.GeckoLibUtil;

public class SlimeDeer extends Slime implements GeoEntity {
    public static final String ENTITY_NAME = "slime_deer";

    private final AnimatableInstanceCache animationCache = GeckoLibUtil.createInstanceCache(this);

    public SlimeDeer(EntityType<SlimeDeer> type, Level level) {
        super(type, level);
        SingletonGeoAnimatable.registerSyncedAnimatable(this);
    }

    public SlimeDeer(Level level, double x, double y, double z) {
        this(EntityRegister.SLIME_DEER_ENTITY.get(), level);
        setPos(x, y, z);
    }

    public SlimeDeer(Level level, BlockPos blockPos) {
        this(EntityRegister.SLIME_DEER_ENTITY.get(), level);
        setPos(blockPos.getX(), blockPos.getY(), blockPos.getZ());
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMobAttributes()
                .add(Attributes.ATTACK_DAMAGE, 8)
                .add(Attributes.MAX_HEALTH, 40)
                .add(Attributes.ATTACK_KNOCKBACK, 3)
                .add(Attributes.MOVEMENT_SPEED, 0.5);
    }

    public static boolean canSpawn(EntityType<SlimeDeer> entityType, LevelAccessor levelAccessor,
            MobSpawnType mobSpawnType, BlockPos blockPos, RandomSource randomSource) {
        if (levelAccessor.getDifficulty() == Difficulty.PEACEFUL) {
            return false;
        }

        return Mob.checkMobSpawnRules(entityType, levelAccessor, mobSpawnType, blockPos, randomSource);
    }

    @Override
    public void registerControllers(ControllerRegistrar controllers) {

    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return animationCache;
    }

    @Override
    protected ParticleOptions getParticleType() {
        return ParticleTypes.SCULK_SOUL;
    }

    // @Override
    // public EntityDimensions getDimensions(Pose pose) {
    //     int size = this.getSize();
    //     EntityDimensions dim = super.getDimensions(pose);
    //     switch (size) {
    //         case 1:
    //             return dim.scale(3);
    //         case 2:
    //             return dim.scale(4);
    //         case 3:
    //             return dim.scale(6);
    //         default:
    //             return dim.scale(size);
    //     }

    //     // return super.getDimensions(pose);
    // }
}
