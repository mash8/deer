package mash.deer.entity.SlimeDeer;

import mash.deer.register.EntityRegister;
import net.minecraft.core.BlockPos;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.RandomSource;
import net.minecraft.world.Difficulty;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.animal.IronGolem;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.animatable.SingletonGeoAnimatable;
import software.bernie.geckolib.core.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.core.animation.AnimatableManager.ControllerRegistrar;
import software.bernie.geckolib.util.GeckoLibUtil;

public class SlimeDeer extends Mob implements Enemy, GeoEntity {
    public static final String ENTITY_NAME = "slime_deer";
    private static final EntityDataAccessor<Integer> ID_SIZE = SynchedEntityData.defineId(SlimeDeer.class,
            EntityDataSerializers.INT);

    private final AnimatableInstanceCache animationCache = GeckoLibUtil.createInstanceCache(this);

    public SlimeDeer(EntityType<SlimeDeer> type, Level level) {
        super(type, level);
        SingletonGeoAnimatable.registerSyncedAnimatable(this);

        this.moveControl = new SlimeDeerMoveControl(this);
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
                .add(Attributes.ATTACK_DAMAGE, 5);
    }

    public static boolean canSpawn(EntityType<SlimeDeer> entityType, LevelAccessor levelAccessor,
            MobSpawnType mobSpawnType, BlockPos blockPos, RandomSource randomSource) {
        if (levelAccessor.getDifficulty() == Difficulty.PEACEFUL) {
            return false;
        }

        return Mob.checkMobSpawnRules(entityType, levelAccessor, mobSpawnType, blockPos, randomSource);
    }

    public int getSize() {
        return this.entityData.get(ID_SIZE);
    }

    public boolean isTiny() {
        return this.getSize() <= 1;
    }

    @Override
    public void registerControllers(ControllerRegistrar controllers) {

    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return animationCache;
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(ID_SIZE, 1);
    }

    @Override
    public void onSyncedDataUpdated(EntityDataAccessor<?> p_21104_) {
        if (ID_SIZE.equals(p_21104_)) {
            this.refreshDimensions();
            this.setYRot(this.yHeadRot);
            this.yBodyRot = this.yHeadRot;
            if (this.isInWater() && this.random.nextInt(20) == 0) {
                this.doWaterSplashEffect();
            }
        }

        super.onSyncedDataUpdated(p_21104_);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(1, new SlimeDeerFloatGoal(this));
        this.goalSelector.addGoal(2, new SlimeDeerAttackGoal(this));
        this.goalSelector.addGoal(3, new SlimeDeerRandomDirationGoal(this));
        this.goalSelector.addGoal(5, new SlimeDeerKeepOnJumpingGoal(this));
        this.targetSelector.addGoal(1,
                new NearestAttackableTargetGoal<>(this, Player.class, 10, true, false, (p_289461_) -> {
                    return Math.abs(p_289461_.getY() - this.getY()) <= 4.0D;
                }));
        this.targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, IronGolem.class, true));

    }

    protected int getJumpDelay() {
        return this.random.nextInt(20) + 10;
    }

    protected boolean doPlayJumpSound() {
        return this.getSize() > 0;
    }

    protected SoundEvent getJumpSound() {
        return this.isTiny() ? SoundEvents.SLIME_JUMP_SMALL : SoundEvents.SLIME_JUMP;
    }

    protected float getSoundVolume() {
        return 0.4F * (float) this.getSize();
    }

    protected float getSoundPitch() {
        float f = this.isTiny() ? 1.4F : 0.8F;
        return ((this.random.nextFloat() - this.random.nextFloat()) * 0.2F + 1.0F) * f;
    }

    protected boolean isDealsDamage() {
        return !this.isTiny() && this.isEffectiveAi();
    }

}
