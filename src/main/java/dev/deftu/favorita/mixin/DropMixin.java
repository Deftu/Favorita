package dev.deftu.favorita.mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import dev.deftu.favorita.slots.SlotLocks;
import org.spongepowered.asm.mixin.Mixin;

//? if >=26.3 {
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.client.player.LocalPlayer;
//?} elif >=1.21 {
/*import net.minecraft.client.player.LocalPlayer;
*///?} else {
/*import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.item.ItemEntity;
import org.jspecify.annotations.Nullable;
*///?}

//? if >=26.3 {
@Mixin(MultiPlayerGameMode.class)
//?} elif >=1.21 {
/*@Mixin(LocalPlayer.class)
*///?} else {
/*@Mixin(LocalPlayer.class)
*///?}
public class DropMixin {
    //? if >=26.3 {
    @WrapMethod(method = "dropItem")
    private void favorita$blockLockedDrop(LocalPlayer player, boolean fullStack, Operation<Void> original) {
        if (!SlotLocks.blocksDrop()) original.call(player, fullStack);
    }
    //?} elif >=1.21 {
    /*@WrapMethod(method = "drop")
    private boolean favorita$blockLockedDrop(boolean fullStack, Operation<Boolean> original) {
        return !SlotLocks.blocksDrop() && original.call(fullStack);
    }
    *///?} else {
    /*@WrapMethod(method = "dropItem")
    private @Nullable ItemEntity favorita$blockLockedDrop(boolean fullStack, Operation<ItemEntity> original) {
        return SlotLocks.blocksDrop() ? null : original.call(fullStack);
    }
    *///?}
}
