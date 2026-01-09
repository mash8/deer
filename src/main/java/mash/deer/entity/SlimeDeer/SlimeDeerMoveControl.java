package mash.deer.entity.SlimeDeer;

import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.MoveControl;

public class SlimeDeerMoveControl extends MoveControl {
    private float yRot;
    private int jumpDelay;
    private final SlimeDeer slimeDeer;
    private boolean isAggressive;

    public SlimeDeerMoveControl(SlimeDeer p_33668_) {
        super(p_33668_);
        this.slimeDeer = p_33668_;
        this.yRot = 180.0F * p_33668_.getYRot() / (float) Math.PI;
    }

    public void setDirection(float p_33673_, boolean p_33674_) {
        this.yRot = p_33673_;
        this.isAggressive = p_33674_;
    }

    public void setWantedMovement(double p_33671_) {
        this.speedModifier = p_33671_;
        this.operation = MoveControl.Operation.MOVE_TO;
    }

    public void tick() {
        this.mob.setYRot(this.rotlerp(this.mob.getYRot(), this.yRot, 90.0F));
        this.mob.yHeadRot = this.mob.getYRot();
        this.mob.yBodyRot = this.mob.getYRot();
        if (this.operation != MoveControl.Operation.MOVE_TO) {
            this.mob.setZza(0.0F);
        } else {
            this.operation = MoveControl.Operation.WAIT;
            if (this.mob.onGround()) {
                this.mob.setSpeed((float) (this.speedModifier * this.mob.getAttributeValue(Attributes.MOVEMENT_SPEED)));
                if (this.jumpDelay-- <= 0) {
                    this.jumpDelay = this.slimeDeer.getJumpDelay();
                    if (this.isAggressive) {
                        this.jumpDelay /= 3;
                    }

                    this.slimeDeer.getJumpControl().jump();
                    if (this.slimeDeer.doPlayJumpSound()) {
                        this.slimeDeer.playSound(this.slimeDeer.getJumpSound(), this.slimeDeer.getSoundVolume(),
                                this.slimeDeer.getSoundPitch());
                    }
                } else {
                    this.slimeDeer.xxa = 0.0F;
                    this.slimeDeer.zza = 0.0F;
                    this.mob.setSpeed(0.0F);
                }
            } else {
                this.mob.setSpeed((float) (this.speedModifier * this.mob.getAttributeValue(Attributes.MOVEMENT_SPEED)));
            }

        }
    }
}
