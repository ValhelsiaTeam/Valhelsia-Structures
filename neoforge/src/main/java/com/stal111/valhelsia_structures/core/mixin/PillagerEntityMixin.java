package com.stal111.valhelsia_structures.core.mixin;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.monster.illager.AbstractIllager;
import net.minecraft.world.entity.monster.illager.Pillager;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Pillager Entity Mixin <br>
 * Valhelsia Structures - com.stal111.valhelsia_structures.core.mixin.PillagerEntityMixin
 *
 * @author Valhelsia Team
 * @version 1.17.1-0.1.0
 * @since 2021-04-26
 */
@Mixin(Pillager.class)
public abstract class PillagerEntityMixin extends AbstractIllager {

    protected PillagerEntityMixin(EntityType<? extends AbstractIllager> entityType, Level level) {
        super(entityType, level);
    }

    @Inject(at = @At("TAIL"), method = "registerGoals")
    private void valhelsia_addMeleeAttackGoal(CallbackInfo ci) {
        this.goalSelector.addGoal(5, new MeleeAttackGoal(this, 1.0D, true));
    }

    @Redirect(at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/monster/illager/Pillager;setItemSlot(Lnet/minecraft/world/entity/EquipmentSlot;Lnet/minecraft/world/item/ItemStack;)V"), method = "populateDefaultEquipmentSlots")
    private void valhelsia_avoidOverridingEquipment(Pillager entity, EquipmentSlot slot, ItemStack stack) {
        if (!entity.hasItemInSlot(slot)) {
            entity.setItemSlot(slot, stack);
        }
    }
}