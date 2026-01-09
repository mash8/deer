package mash.deer.entity.SlimeDeer;

import java.util.EnumSet;

import net.minecraft.world.entity.ai.control.MoveControl;
import net.minecraft.world.entity.ai.goal.Goal;

public class SlimeDeerKeepOnJumpingGoal extends Goal {
    private final SlimeDeer _slimeDeer;

    public SlimeDeerKeepOnJumpingGoal(SlimeDeer slimeDeer) {
        this._slimeDeer = slimeDeer;
        this.setFlags(EnumSet.of(Goal.Flag.JUMP, Goal.Flag.MOVE));
    }

    public boolean canUse() {
        return !this._slimeDeer.isPassenger();
    }

    public void tick() {
        MoveControl movecontrol = this._slimeDeer.getMoveControl();
        if (movecontrol instanceof SlimeDeerMoveControl slimeDeerMoveControl) {
            slimeDeerMoveControl.setWantedMovement(1.0D);
        }

    }
}
