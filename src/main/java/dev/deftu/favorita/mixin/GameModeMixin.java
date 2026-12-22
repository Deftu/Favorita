package dev.deftu.favorita.mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import dev.deftu.favorita.slots.SlotLocks;
import org.spongepowered.asm.mixin.Mixin;

//? if >=1.21 {
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.world.entity.player.Player;
//?} else {
/*import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import org.jspecify.annotations.Nullable;
*///?}

//? if >=26.1 {
import net.minecraft.world.inventory.ContainerInput;
//?} elif >=1.21 {
/*import net.minecraft.world.inventory.ClickType;
*///?}

//? if >=1.21 {
@Mixin(MultiPlayerGameMode.class)
//?} else {
/*@Mixin(MultiPlayerGameMode.class)
*///?}
public class GameModeMixin {
    //? if >=26.1 {
    @WrapMethod(method = "handleContainerInput")
    private void favorita$blockLockedSlots(int containerId, int slotId, int button, ContainerInput input, Player player, Operation<Void> original) {
        if (!SlotLocks.blocksMenuClick(slotId, button, input)) original.call(containerId, slotId, button, input, player);
    }
    //?} elif >=1.21 {
    /*@WrapMethod(method = "handleInventoryMouseClick")
    private void favorita$blockLockedSlots(int containerId, int slotId, int button, ClickType type, Player player, Operation<Void> original) {
        if (!SlotLocks.blocksMenuClick(slotId, button, type)) original.call(containerId, slotId, button, type, player);
    }
    *///?} else {
    /*@WrapMethod(method = "clickSlot")
    private @Nullable ItemStack favorita$blockLockedSlots(int networkId, int slotId, int button, int action, Player player, Operation<ItemStack> original) {
        return SlotLocks.blocksMenuClick(slotId, button, action) ? null : original.call(networkId, slotId, button, action, player);
    }
    *///?}
}
