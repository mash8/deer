package mash.deer.entity.deer;

import javax.annotation.Nullable;

import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import mash.deer.register.EntityRegister;
import mash.deer.register.SoundRegister;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.RandomSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.BreedGoal;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.FollowParentGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.PanicGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.TemptGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.animatable.SingletonGeoAnimatable;
import software.bernie.geckolib.core.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.core.animation.AnimationController;
import software.bernie.geckolib.core.animation.RawAnimation;
import software.bernie.geckolib.core.animation.AnimatableManager.ControllerRegistrar;
import software.bernie.geckolib.core.object.PlayState;
import software.bernie.geckolib.util.GeckoLibUtil;

public class Deer extends Animal implements GeoEntity {
    private static final Logger LOGGER = LogUtils.getLogger();

    public static final String ENTITY_NAME = "deer";

    private final AnimatableInstanceCache animationCache = GeckoLibUtil.createInstanceCache(this);

    private static final RawAnimation WALK_ANIMATION = RawAnimation.begin().thenLoop("walk");
    private static final RawAnimation STAND_ANIMATION = RawAnimation.begin().thenPlayAndHold("stand");
    private static final RawAnimation IDLE_ANIMATION = RawAnimation.begin().thenLoop("idle");
    private static final RawAnimation FLAP_EARS_ANIMATION = RawAnimation.begin().thenPlay("flap ears");
    private static final RawAnimation WIGGLE_TAIL_ANIMATION = RawAnimation.begin().thenPlay("wiggle tail");

    public Deer(EntityType<Deer> type, Level level) {
        super(type, level);
        SingletonGeoAnimatable.registerSyncedAnimatable(this);
    }

    public Deer(Level level, double x, double y, double z) {
        this(EntityRegister.DEER_ENTITY.get(), level);
        setPos(x, y, z);
    }

    public Deer(Level level, BlockPos blockPos) {
        this(EntityRegister.DEER_ENTITY.get(), level);
        setPos(blockPos.getX(), blockPos.getY(), blockPos.getZ());
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 15)
                .add(Attributes.MOVEMENT_SPEED, 0.3f);
    }

    @Override
    public void tick() {
        super.tick();
        if (tickCount % 20 == 0) {
            if (this.random.nextIntBetweenInclusive(1, 100) <= 5) {
                triggerAnim("flap_ears_controller", "flap_ears");
                return;
            }

            if (this.random.nextIntBetweenInclusive(1, 100) <= 10) {
                triggerAnim("wiggle_tail_controller", "wiggle_tail");
                return;
            }
        }
    }

    @Override
    public AgeableMob getBreedOffspring(ServerLevel serverLevel, AgeableMob parent) {
        return EntityRegister.DEER_ENTITY.get().create(serverLevel);
    }

    @Override
    public boolean isFood(ItemStack item) {
        return item.is(Items.SWEET_BERRIES);
    }

    public static boolean canSpawn(EntityType<Deer> entityType, LevelAccessor levelAccessor,
            MobSpawnType mobSpawnType, BlockPos blockPos, RandomSource randomSource) {
        return Animal.checkAnimalSpawnRules(entityType, levelAccessor, mobSpawnType, blockPos, randomSource);
    }

    @Override
    @Nullable
    protected SoundEvent getAmbientSound() {
        return SoundRegister.DEER_AMBIENT.get();
    }

    @Override
    @Nullable
    protected SoundEvent getHurtSound(DamageSource p_21239_) {
        return SoundRegister.DEER_HURT.get();
    }

    @Override
    @Nullable
    protected SoundEvent getDeathSound() {
        return SoundEvents.RAVAGER_DEATH;
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new PanicGoal(this, 1.0D));
        this.goalSelector.addGoal(2, new BreedGoal(this, 1.0D));
        this.goalSelector.addGoal(3, new TemptGoal(this, 1.0D, Ingredient.of(Items.SWEET_BERRIES), false));
        this.goalSelector.addGoal(4, new FollowParentGoal(this, 1D));
        this.goalSelector.addGoal(5, new FollowPlayerGoal(this));
        this.goalSelector.addGoal(6, new StandGoal(this));
        this.goalSelector.addGoal(7, new WaterAvoidingRandomStrollGoal(this, 1.0D));
        this.goalSelector.addGoal(8, new LookAtPlayerGoal(this, Player.class, 6F));
        this.goalSelector.addGoal(9, new RandomLookAroundGoal(this));
    }

    @Override
    public boolean canBreed() {
        return !this.isBaby();
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return animationCache;
    }

    @Override
    public void registerControllers(ControllerRegistrar controllers) {
        controllers.add(new AnimationController<Deer>(this, "walk", 0,
                (state) -> state.isMoving() ? state.setAndContinue(WALK_ANIMATION)
                        : state.setAndContinue(IDLE_ANIMATION)));
        controllers.add(new AnimationController<Deer>(this, "flap_ears_controller", 0, (state) -> PlayState.STOP)
                .triggerableAnim("flap_ears", FLAP_EARS_ANIMATION));
        controllers.add(new AnimationController<Deer>(this, "wiggle_tail_controller", 0, (state) -> PlayState.STOP)
                .triggerableAnim("wiggle_tail", WIGGLE_TAIL_ANIMATION));
        controllers.add(new AnimationController<Deer>(this, "stand_controller", 0, (state) -> PlayState.STOP)
                .triggerableAnim("stand", STAND_ANIMATION));
    }
}
