package mash.deer.entity.deer;

import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.player.Player;

public class FollowPlayerGoal extends Goal {
    private final Deer _deer;
    // todo config
    private final double FollowPlayerRadius = 3d;
    private int timeToRecalcPath;

    private Player _playerToFollow;

    public FollowPlayerGoal(Deer deer) {
        super();
        this._deer = deer;
    }

    @Override
    public boolean canUse() {
        Player player = _deer.level().getNearestPlayer(_deer, FollowPlayerRadius);

        boolean isNearPlayer = player != null;

        return isNearPlayer;
    }

    @Override
    public void start() {
        this._playerToFollow = _deer.level().getNearestPlayer(_deer, FollowPlayerRadius);
        this.timeToRecalcPath = 0;
    }

    @Override
    public void stop() {
        this._playerToFollow = null;
    }

    @Override
    public void tick() {
        if (--this.timeToRecalcPath <= 0 && this._playerToFollow != null) {
            this.timeToRecalcPath = this.adjustedTickDelay(10);
            this._deer.getNavigation().moveTo(this._playerToFollow, 0.5);
        }
    }
}
