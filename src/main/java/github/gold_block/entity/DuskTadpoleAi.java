package github.gold_block.entity;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.mojang.datafixers.util.Pair;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.Brain;
import net.minecraft.world.entity.ai.behavior.AnimalPanic;
import net.minecraft.world.entity.ai.behavior.BehaviorControl;
import net.minecraft.world.entity.ai.behavior.CountDownCooldownTicks;
import net.minecraft.world.entity.ai.behavior.FollowTemptation;
import net.minecraft.world.entity.ai.behavior.GateBehavior;
import net.minecraft.world.entity.ai.behavior.LookAtTargetSink;
import net.minecraft.world.entity.ai.behavior.MoveToTargetSink;
import net.minecraft.world.entity.ai.behavior.RandomStroll;
import net.minecraft.world.entity.ai.behavior.SetEntityLookTargetSometimes;
import net.minecraft.world.entity.ai.behavior.SetWalkTargetFromLookTarget;
import net.minecraft.world.entity.ai.behavior.declarative.BehaviorBuilder;
import net.minecraft.world.entity.ai.memory.MemoryModuleType;
import net.minecraft.world.entity.ai.memory.MemoryStatus;
import net.minecraft.world.entity.animal.frog.Tadpole;
import net.minecraft.world.entity.schedule.Activity;

/**
 * 暮光蝌蚪的 Brain 构建。
 *
 * <p>迁移自原项目 {@code DuskTadpoleAi}，只依赖原版行为，不涉及 Twilight Forest 内部 API。</p>
 *
 * <p>1.21.1 中 {@code Tadpole#brainProvider()} 与 {@code #getBrain()} 为 final，
 * Brain 的泛型固定为 {@link Tadpole}，因此本类按 {@code Tadpole} 编写，
 * 暮光蝌蚪通过重写 {@code makeBrain} 注入。</p>
 */
public final class DuskTadpoleAi {
    private static final float SPEED_MULTIPLIER_WHEN_TEMPTED = 1.25F;

    private DuskTadpoleAi() {
    }

    public static Brain<?> makeBrain(Brain<Tadpole> brain) {
        brain.addActivity(Activity.CORE, 0, ImmutableList.<BehaviorControl<? super Tadpole>>of(
                new AnimalPanic<>(2.0F),
                new LookAtTargetSink(45, 90),
                new MoveToTargetSink(),
                new CountDownCooldownTicks(MemoryModuleType.TEMPTATION_COOLDOWN_TICKS)));
        brain.addActivity(Activity.IDLE, ImmutableList.of(
                Pair.of(0, SetEntityLookTargetSometimes.create(EntityType.PLAYER, 6.0F, UniformInt.of(30, 60))),
                Pair.of(1, new FollowTemptation(speed -> SPEED_MULTIPLIER_WHEN_TEMPTED)),
                Pair.of(2, new GateBehavior<>(
                        ImmutableMap.of(MemoryModuleType.WALK_TARGET, MemoryStatus.VALUE_ABSENT),
                        ImmutableSet.of(), GateBehavior.OrderPolicy.ORDERED, GateBehavior.RunningPolicy.TRY_ALL,
                        ImmutableList.of(
                                Pair.of(RandomStroll.swim(0.5F), 2),
                                Pair.of(SetWalkTargetFromLookTarget.create(0.5F, 3), 3),
                                Pair.of(BehaviorBuilder.triggerIf((Tadpole tadpole) -> tadpole.isInWaterOrBubble()),
                                        5))))));
        brain.setCoreActivities(ImmutableSet.of(Activity.CORE));
        brain.setDefaultActivity(Activity.IDLE);
        brain.useDefaultActivity();
        return brain;
    }

    public static void updateActivity(Tadpole tadpole) {
        tadpole.getBrain().setActiveActivityToFirstValid(ImmutableList.of(Activity.IDLE));
    }
}
