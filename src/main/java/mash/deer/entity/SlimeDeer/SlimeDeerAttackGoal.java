package mash.deer.entity.SlimeDeer;

import java.util.EnumSet;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.control.MoveControl;
import net.minecraft.world.entity.ai.goal.Goal;

public class SlimeDeerAttackGoal extends Goal {
    private final SlimeDeer _slimeDeer;
    private int growTiredTimer;

    public SlimeDeerAttackGoal(SlimeDeer slimeDeer) {
        this._slimeDeer = slimeDeer;
        this.setFlags(EnumSet.of(Goal.Flag.LOOK));
    }

    public boolean canUse() {
        LivingEntity livingentity = this._slimeDeer.getTarget();
        if (livingentity == null) {
            return false;
        } else {
            return !this._slimeDeer.canAttack(livingentity) ? false
                    : this._slimeDeer.getMoveControl() instanceof SlimeDeerMoveControl;
        }
    }

    public void start() {
        this.growTiredTimer = reducedTickDelay(300);
        super.start();
    }

    public boolean canContinueToUse() {
        LivingEntity livingentity = this._slimeDeer.getTarget();
        if (livingentity == null) {
            return false;
        } else if (!this._slimeDeer.canAttack(livingentity)) {
            return false;
        } else {
            return --this.growTiredTimer > 0;
        }
    }

    public boolean requiresUpdateEveryTick() {
        return true;
    }

    public void tick() {
        LivingEntity livingentity = this._slimeDeer.getTarget();
        if (livingentity != null) {
            this._slimeDeer.lookAt(livingentity, 10.0F, 10.0F);
        }

        MoveControl movecontrol = this._slimeDeer.getMoveControl();
        if (movecontrol instanceof SlimeDeerMoveControl slime$slimemovecontrol) {
            slime$slimemovecontrol.setDirection(this._slimeDeer.getYRot(), this._slimeDeer.isDealsDamage());
        }

    }
}
