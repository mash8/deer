package mash.deer.entity.SlimeDeer;

import java.util.EnumSet;

import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.ai.control.MoveControl;
import net.minecraft.world.entity.ai.goal.Goal;

public class SlimeDeerRandomDirationGoal extends Goal {
    private final SlimeDeer _slimeDeer;
    private float chosenDegrees;
    private int nextRandomizeTime;

    public SlimeDeerRandomDirationGoal(SlimeDeer slimeDeer) {
        this._slimeDeer = slimeDeer;
        this.setFlags(EnumSet.of(Goal.Flag.LOOK));
    }

    public boolean canUse() {
        return this._slimeDeer.getTarget() == null
                && (this._slimeDeer.onGround() || this._slimeDeer.isInWater() || this._slimeDeer.isInLava()
                        || this._slimeDeer.hasEffect(MobEffects.LEVITATION))
                && this._slimeDeer.getMoveControl() instanceof SlimeDeerMoveControl;
    }

    public void tick() {
        if (--this.nextRandomizeTime <= 0) {
            this.nextRandomizeTime = this.adjustedTickDelay(40 + this._slimeDeer.getRandom().nextInt(60));
            this.chosenDegrees = (float) this._slimeDeer.getRandom().nextInt(360);
        }

        MoveControl movecontrol = this._slimeDeer.getMoveControl();
        if (movecontrol instanceof SlimeDeerMoveControl slimeDeerMoveControl) {
            slimeDeerMoveControl.setDirection(this.chosenDegrees, false);
        }

    }
}
