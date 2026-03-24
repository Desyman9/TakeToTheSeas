package me.desy.tttsea.entity.ai;

import com.mojang.logging.LogUtils;
import me.desy.tttsea.entity.custom.SculkolodonEntity;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;

public class DelayedMeleeAttackGoal extends MeleeAttackGoal {
    private final SculkolodonEntity entity;
    private final int attackDelay;
    private final int totalLength;
    private int ticksUntilNextAttack;

    public DelayedMeleeAttackGoal(PathfinderMob pMob, double pSpeedModifier, boolean pFollowingTargetEvenIfNotSeen,int delay,int total) {
        super(pMob, pSpeedModifier, pFollowingTargetEvenIfNotSeen);
        entity = ((SculkolodonEntity) pMob);
        attackDelay=delay;
        totalLength=total;
    }

    @Override
    public void start() {
        super.start();
        ticksUntilNextAttack = totalLength;
        LogUtils.getLogger().debug("started attack");
    }
    @Override
    public void tick() {
        super.tick();
        LivingEntity target = this.entity.getTarget();

        if(target != null){
            if(this.entity.distanceTo(target) <= 3F && ticksUntilNextAttack <= 0){
                this.start();
            }
            if (ticksUntilNextAttack>0) {
                this.entity.swing(this.entity.getUsedItemHand());
                this.entity.getNavigation().stop();

                LogUtils.getLogger().debug("Counting Down");
                if (ticksUntilNextAttack==attackDelay){
                    LogUtils.getLogger().debug("Attack Done");
                    checkAndPerformAttack(target);
                }ticksUntilNextAttack--;
            }
        }
    }
    @Override
    protected void checkAndPerformAttack(LivingEntity target) {
            LogUtils.getLogger().debug("Doing Damage");
            super.checkAndPerformAttack(target);
    }

//    @Override
//    protected boolean isTimeToAttack() {
//        return this.ticksUntilNextAttack == attackDelay;
//    }


    @Override
    public void stop() {
        super.stop();
    }
}
