package mash.deer.entity.SlimeDeer;

import java.util.EnumSet;

import net.minecraft.world.entity.ai.control.MoveControl;
import net.minecraft.world.entity.ai.goal.Goal;

public class SlimeDeerFloatGoal extends Goal {
    private final SlimeDeer _slimeDeer;

    public SlimeDeerFloatGoal(SlimeDeer slimeDeer) {
        this._slimeDeer = slimeDeer;
        this.setFlags(EnumSet.of(Goal.Flag.JUMP, Goal.Flag.MOVE));
        _slimeDeer.getNavigation().setCanFloat(true);
    }

    public boolean canUse() {
        return (this._slimeDeer.isInWater() || this._slimeDeer.isInLava())
                && this._slimeDeer.getMoveControl() instanceof SlimeDeerMoveControl;
    }

    public boolean requiresUpdateEveryTick() {
        return true;
    }

    public void tick() {
        if (this._slimeDeer.getRandom().nextFloat() < 0.8F) {
            this._slimeDeer.getJumpControl().jump();
        }

        MoveControl movecontrol = this._slimeDeer.getMoveControl();
        if (movecontrol instanceof SlimeDeerMoveControl slimeDeerMoveControl) {
            slimeDeerMoveControl.setWantedMovement(1.2D);
        }

    }
}
