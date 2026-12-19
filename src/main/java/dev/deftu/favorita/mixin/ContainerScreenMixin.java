package dev.deftu.favorita.mixin;

import dev.deftu.favorita.render.LockOverlay;
import dev.deftu.favorita.slots.FavoriteKey;
import dev.deftu.favorita.slots.SlotLocks;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;

import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

//? if >=1.21 {
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Slot;
//?} else {
/*import net.minecraft.inventory.menu.InventoryMenu;
import net.minecraft.inventory.slot.InventorySlot;
import org.polyfrost.oneconfig.internal.legacy.KeyCodes;
*///?}

//? if >=26.1 {
import net.minecraft.client.gui.GuiGraphicsExtractor;
//?} elif >=1.21 {
/*import net.minecraft.client.gui.GuiGraphics;
*///?}

//? if >=26.4 {
/*import java.util.List;
import net.minecraft.client.gui.components.inventory.SlotGroup;
import net.minecraft.client.gui.components.inventory.SlotWidget;
import org.spongepowered.asm.mixin.Final;
*///?}

//? if >=1.21.11 {
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
//?}

@Mixin(AbstractContainerScreen.class)
public abstract class ContainerScreenMixin {
    //? if >=26.4 {
    /*@Shadow @Final private List<SlotGroup> slotGroups;

    @Shadow protected abstract SlotWidget getHoveredSlot();
    *///?} elif >=1.21 {
    @Shadow
    protected Slot hoveredSlot;
    //?} else {
    /*@Shadow private InventorySlot hoveredSlot;
    *///?}

    //? if >=26.4 {
    /*@Inject(method = "extractSlots", at = @At("TAIL"))
    private void favorita$drawLocks(GuiGraphicsExtractor graphics, CallbackInfo ci) {
        for (SlotGroup group : this.slotGroups) {
            for (SlotWidget widget : group.children()) {
                Slot slot = widget.slot();
                if (slot.isActive() && SlotLocks.isLocked(slot)) LockOverlay.draw(graphics, widget.getX() + 1, widget.getY() + 1);
            }
        }
    }
    *///?} elif >=26.1 {
    @Inject(method = "extractSlot", at = @At("TAIL"))
    private void favorita$drawLock(GuiGraphicsExtractor graphics, Slot slot, int mouseX, int mouseY, CallbackInfo ci) {
        if (SlotLocks.isLocked(slot)) LockOverlay.draw(graphics, slot.x, slot.y);
    }
    //?} elif >=1.21.11 {
    /*@Inject(method = "renderSlot", at = @At("TAIL"))
    private void favorita$drawLock(GuiGraphics graphics, Slot slot, int mouseX, int mouseY, CallbackInfo ci) {
        if (SlotLocks.isLocked(slot)) LockOverlay.draw(graphics, slot.x, slot.y);
    }
    *///?} elif >=1.21 {
    /*@Inject(method = "renderSlot", at = @At("TAIL"))
    private void favorita$drawLock(GuiGraphics graphics, Slot slot, CallbackInfo ci) {
        if (SlotLocks.isLocked(slot)) LockOverlay.draw(graphics, slot.x, slot.y);
    }
    *///?} else {
    /*@Inject(method = "renderSlot", at = @At("TAIL"))
    private void favorita$drawLock(InventorySlot slot, CallbackInfo ci) {
        if (SlotLocks.isLocked(slot)) LockOverlay.draw(null, slot.x, slot.y);
    }
    *///?}

    // OneConfig stores 1.8.9 binds in modern key codes, so LWJGL 2's codes are translated before comparing
    //? if >=1.21.11 {
    @WrapMethod(method = "keyPressed")
    private boolean favorita$toggleOnKey(KeyEvent event, Operation<Boolean> original) {
        return (FavoriteKey.matchesKey(event.key()) && favorita$toggleHovered()) || original.call(event);
    }

    @WrapMethod(method = "mouseClicked")
    private boolean favorita$toggleOnClick(MouseButtonEvent event, boolean doubleClick, Operation<Boolean> original) {
        return (FavoriteKey.matchesMouse(event.button()) && favorita$toggleHovered()) || original.call(event, doubleClick);
    }
    //?} elif >=1.21 {
    /*@WrapMethod(method = "keyPressed")
    private boolean favorita$toggleOnKey(int keyCode, int scanCode, int modifiers, Operation<Boolean> original) {
        return (FavoriteKey.matchesKey(keyCode) && favorita$toggleHovered()) || original.call(keyCode, scanCode, modifiers);
    }

    @WrapMethod(method = "mouseClicked")
    private boolean favorita$toggleOnClick(double mouseX, double mouseY, int button, Operation<Boolean> original) {
        return (FavoriteKey.matchesMouse(button) && favorita$toggleHovered()) || original.call(mouseX, mouseY, button);
    }
    *///?} else {
    /*@WrapMethod(method = "keyPressed")
    private void favorita$toggleOnKey(char character, int keyCode, Operation<Void> original) {
        if (FavoriteKey.matchesKey(KeyCodes.fromLegacy(keyCode).getValue()) && favorita$toggleHovered()) return;
        original.call(character, keyCode);
    }

    @WrapMethod(method = "mouseClicked")
    private void favorita$toggleOnClick(int mouseX, int mouseY, int button, Operation<Void> original) {
        if (FavoriteKey.matchesMouse(KeyCodes.mouseFromLegacy(button)) && favorita$toggleHovered()) return;
        original.call(mouseX, mouseY, button);
    }
    *///?}

    // Dragging a stack across the inventory skips locked slots. Checked here since menus such as the creative one override the check
    //? if >=1.21 {
    @WrapOperation(method = "*", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/inventory/AbstractContainerMenu;canDragTo(Lnet/minecraft/world/inventory/Slot;)Z"))
    private boolean favorita$skipLockedSlots(AbstractContainerMenu menu, Slot slot, Operation<Boolean> original) {
        return !SlotLocks.isLocked(slot) && original.call(menu, slot);
    }
    //?} else {
    /*@WrapOperation(method = "*", at = @At(value = "INVOKE", target = "Lnet/minecraft/inventory/menu/InventoryMenu;canClickDragInto(Lnet/minecraft/inventory/slot/InventorySlot;)Z"))
    private boolean favorita$skipLockedSlots(InventoryMenu menu, InventorySlot slot, Operation<Boolean> original) {
        return !SlotLocks.isLocked(slot) && original.call(menu, slot);
    }
    *///?}

    @Unique
    private boolean favorita$toggleHovered() {
        //? if >=26.4 {
        /*SlotWidget hovered = this.getHoveredSlot();
        return SlotLocks.toggle(hovered == null ? null : hovered.slot());
        *///?} else {
        return SlotLocks.toggle(this.hoveredSlot);
        //?}
    }
}
