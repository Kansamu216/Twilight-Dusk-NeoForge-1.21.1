package github.gold_block.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.util.RandomSource;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.goal.FleeSunGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RangedBowAttackGoal;
import net.minecraft.world.entity.ai.goal.RestrictSunGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.AbstractSkeleton;
import net.minecraft.world.item.HoeItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import twilightforest.entity.monster.SkeletonDruid;
import twilightforest.entity.projectile.NatureBolt;
import twilightforest.init.TFItems;
import twilightforest.init.TFSounds;

/**
 * 哥布林德鲁伊：会远程施法、受到攻击后才反击。
 *
 * <p>实现对齐 Twilight Dusk 原项目 {@code entity/GoblinDruid}：
 * 沿用暮色森林骷髅德鲁伊的施法逻辑，去掉亡灵日晒与主动索敌，
 * 主手固定为铁木锄并以此发射自然弹。</p>
 */
public class GoblinDruid extends SkeletonDruid {
    public GoblinDruid(EntityType<? extends GoblinDruid> type, Level level) {
        super(type, level);
        // /summon 创建的实体不一定走完整生成流程，这里也补一次装备。
        setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(TFItems.IRONWOOD_HOE.get()));
    }

    public static AttributeSupplier.Builder createAttributes() {
        return AbstractSkeleton.createAttributes();
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        // 保留游荡与德鲁伊施法，去掉亡灵日晒行为。
        goalSelector.removeAllGoals(goal -> goal instanceof RestrictSunGoal || goal instanceof FleeSunGoal);
        // 只保留受击反击，不主动追击玩家、傀儡或海龟。
        targetSelector.removeAllGoals(goal -> goal instanceof NearestAttackableTargetGoal<?>);
    }

    @Override
    public void reassessWeaponGoal() {
        if (!level().isClientSide && getMainHandItem().getItem() instanceof HoeItem) {
            // 持锄时移除近战与弓箭目标，保留远程施法目标。
            goalSelector.removeAllGoals(goal -> goal instanceof MeleeAttackGoal || goal instanceof RangedBowAttackGoal<?>);
        }
        super.reassessWeaponGoal();
    }

    @Override
    protected void populateDefaultEquipmentSlots(RandomSource random, DifficultyInstance difficulty) {
        setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(TFItems.IRONWOOD_HOE.get()));
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        // 读档时把主手金锄换成铁木锄，并保留原物品组件。
        if (getMainHandItem().is(Items.GOLDEN_HOE)) {
            ItemStack replacement = new ItemStack(TFItems.IRONWOOD_HOE.get());
            replacement.applyComponents(getMainHandItem().getComponents());
            setItemSlot(EquipmentSlot.MAINHAND, replacement);
        }
    }

    @Override
    protected void playStepSound(BlockPos pos, BlockState state) {
        // 脚步音效取自脚下方块。
        SoundType sound = state.getSoundType(level(), pos, this);
        playSound(sound.getStepSound(), sound.getVolume() * 0.15F, sound.getPitch());
    }

    @Override
    public void performRangedAttack(LivingEntity target, float power) {
        if (!(getMainHandItem().getItem() instanceof HoeItem)) {
            super.performRangedAttack(target, power);
            return;
        }
        // 发射自然弹，伤害、中毒与地形效果由弹体处理。
        NatureBolt bolt = new NatureBolt(level(), this);
        double dx = target.getX() - getX();
        double dz = target.getZ() - getZ();
        double dy = target.getY(0.3333333333333333D) - bolt.getY();
        bolt.shoot(dx, dy + Math.sqrt(dx * dx + dz * dz) * 0.2D, dz, 0.6F, 6.0F);
        playSound(TFSounds.SKELETON_DRUID_SHOOT.get(), 1.0F,
                1.0F / (getRandom().nextFloat() * 0.4F + 0.8F));
        level().addFreshEntity(bolt);
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return TFSounds.GOBLIN_KNIGHT_AMBIENT.get();
    }

    @Override
    protected SoundEvent getHurtSound(net.minecraft.world.damagesource.DamageSource source) {
        return TFSounds.GOBLIN_KNIGHT_HURT.get();
    }

    @Override
    protected SoundEvent getDeathSound() {
        return TFSounds.GOBLIN_KNIGHT_DEATH.get();
    }

    @Override
    protected float getEyeHeight(Pose pose, net.minecraft.world.entity.EntityDimensions dimensions) {
        // 眼睛在帽子下方，约离地 18.5 像素。
        return dimensions.height() * (18.5F / 22.0F);
    }
}
