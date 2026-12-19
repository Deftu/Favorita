package dev.deftu.favorita.mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import dev.deftu.favorita.slots.SlotLocks;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

//? if >=1.21 {
import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
//?} else {
/*import net.minecraft.client.ClientPlayerInteractionManager;
import net.minecraft.client.gui.screen.game.inventory.CreativeInventoryScreen;
import net.minecraft.inventory.slot.InventorySlot;
import net.minecraft.world.item.ItemStack;
*///?}

//? if >=26.4 {
/*import net.minecraft.client.gui.components.inventory.SlotWidget;
*///?}

//? if >=26.1 {
import net.minecraft.world.inventory.ContainerInput;
//?} elif >=1.21 {
/*import net.minecraft.world.inventory.ClickType;
*///?}

/** The creative screen edits the inventory itself instead of asking the game mode, so its clicks are checked here */
//? if >=1.21 {
@Mixin(CreativeModeInventoryScreen.class)
//?} else {
/*@Mixin(CreativeInventoryScreen.class)
*///?}
public class CreativeScreenMixin {
    //? if >=26.4 {
    /*@WrapMethod(method = "slotClicked")
    private void favorita$blockLockedSlots(SlotWidget widget, int slotId, int button, ContainerInput input, Operation<Void> original) {
        if (!SlotLocks.blocksCreativeClick(widget == null ? null : widget.slot(), button, input)) original.call(widget, slotId, button, input);
    }
    *///?} elif >=26.1 {
    @WrapMethod(method = "slotClicked")
    private void favorita$blockLockedSlots(Slot slot, int slotId, int button, ContainerInput input, Operation<Void> original) {
        if (!SlotLocks.blocksCreativeClick(slot, button, input)) original.call(slot, slotId, button, input);
    }
    //?} elif >=1.21 {
    /*@WrapMethod(method = "slotClicked")
    private void favorita$blockLockedSlots(Slot slot, int slotId, int button, ClickType type, Operation<Void> original) {
        if (!SlotLocks.blocksCreativeClick(slot, button, type)) original.call(slot, slotId, button, type);
    }
    *///?} else {
    /*@WrapMethod(method = "clickSlot")
    private void favorita$blockLockedSlots(InventorySlot slot, int slotId, int button, int action, Operation<Void> original) {
        if (!SlotLocks.blocksCreativeClick(slot, button, action)) original.call(slot, slotId, button, action);
    }
    *///?}

    // Shift-clicking the bin writes an empty stack into every slot, so locked ones keep their items
    //? if >=1.21 {
    @WrapWithCondition(method = "slotClicked", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;handleCreativeModeItemAdd(Lnet/minecraft/world/item/ItemStack;I)V"))
    private boolean favorita$keepLockedSlots(MultiPlayerGameMode gameMode, ItemStack stack, int slotId) {
        return !SlotLocks.keepsOnCreativeClear(slotId);
    }
    //?} else {
    /*@WrapWithCondition(method = "clickSlot", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/ClientPlayerInteractionManager;addItemToCreativeMenu(Lnet/minecraft/world/item/ItemStack;I)V"))
    private boolean favorita$keepLockedSlots(ClientPlayerInteractionManager interactionManager, ItemStack stack, int slotId) {
        return !SlotLocks.keepsOnCreativeClear(slotId);
    }
    *///?}

    //? if >=1.21.11 {
    // From 1.21.4 the bin also empties each slot on the client before telling the server
    @WrapWithCondition(method = "slotClicked", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/inventory/Slot;set(Lnet/minecraft/world/item/ItemStack;)V"))
    private boolean favorita$keepLockedSlotsLocally(Slot slot, ItemStack stack) {
        return !SlotLocks.isLocked(slot);
    }
    //?}

    //? if >=1.21 {
    // Loading a saved creative hotbar leaves locked hotbar slots as they are
    @WrapWithCondition(method = "handleHotbarLoadOrSave", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/player/Inventory;setItem(ILnet/minecraft/world/item/ItemStack;)V"))
    private static boolean favorita$keepLockedHotbarSlots(Inventory inventory, int index, ItemStack stack) {
        return !SlotLocks.isLocked(index);
    }

    @WrapWithCondition(method = "handleHotbarLoadOrSave", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;handleCreativeModeItemAdd(Lnet/minecraft/world/item/ItemStack;I)V"))
    private static boolean favorita$keepLockedHotbarSlotsOnServer(MultiPlayerGameMode gameMode, ItemStack stack, int slotId) {
        return !SlotLocks.keepsOnCreativeClear(slotId);
    }
    //?}
}
