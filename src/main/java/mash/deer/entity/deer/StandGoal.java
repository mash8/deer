package mash.deer.entity.deer;

import java.util.List;
import java.util.stream.Collectors;

import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.EntitySelector;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;

public class StandGoal extends Goal {
    private static final Logger LOGGER = LogUtils.getLogger();

    private final Deer _deer;

    // todo config
    private final double MaxDistanceToStareAtDeer = 256;

    public StandGoal(Deer deer) {
        super();
        this._deer = deer;
    }

    @Override
    public boolean canUse() {
        // 10% chane to stand every second when not being looked at
        if (_deer.tickCount % 20 == 0 && _deer.getRandom().nextIntBetweenInclusive(1,
                100) <= 100) {
            return !isDeerBeingLookedAt();
        }

        return false;
    }

    @Override
    public boolean canContinueToUse() {
        return !isDeerBeingLookedAt();
    }

    @Override
    public void start() {
        _deer.triggerAnim("stand_controller", "stand");
    }

    @Override
    public void stop() {
        _deer.stopTriggeredAnimation("stand_controller", "stand");
    }

    @Override
    public void tick() {

    }

    private boolean isDeerBeingLookedAt() {
        List<Player> players = this._deer.level().players().stream().filter(EntitySelector.NO_SPECTATORS)
                .filter((p) -> {
                    return !p.isInvisible() && p.closerThan(_deer, MaxDistanceToStareAtDeer) && p.hasLineOfSight(_deer);
                }).collect(Collectors.toList());

        if (players.isEmpty()) {
            return false;
        }

        for (Player player : players) {
            Vec3 playerViewVector = player.getViewVector(0).normalize();
            Vec3 playerLocation = new Vec3(player.getX(), player.getEyeY(), player.getZ());
            Vec3 deerLocation = new Vec3(_deer.getX(), _deer.getY(), _deer.getZ());

            Vec3 vec31 = deerLocation.subtract(playerLocation);
            double d0 = vec31.length();
            vec31 = vec31.normalize();
            double d1 = playerViewVector.dot(vec31);

            boolean isLooking = d1 > 1.0D / d0;

            if (isLooking) {
                return true;
            }
        }

        return false;
    }
}
