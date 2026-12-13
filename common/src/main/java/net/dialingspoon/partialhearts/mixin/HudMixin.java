package net.dialingspoon.partialhearts.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.dialingspoon.partialhearts.PatternManager;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.Hud;
import net.minecraft.world.entity.player.Player;
import org.jetbrains.annotations.Nullable;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = Hud.class)
public abstract class HudMixin {
    @Shadow
    @Nullable protected abstract Player getCameraPlayer();
    @Unique
    private boolean partialhearts$first = true;
    @Unique
    private boolean partialhearts$aborptionFirst = true;
    @Unique
    private boolean partialhearts$blinkingCalled = false;

    @Inject(method = "tickPlayerHealth", at = @At(value = "FIELD", target = "Lnet/minecraft/client/gui/Hud;displayHealth:I", opcode = Opcodes.PUTFIELD))
    private void recordDisplayHealth(CallbackInfo ci) {
        PatternManager.displayHealthFloat = getCameraPlayer().getHealth();
    }

    @WrapOperation(method = "extractHearts", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/Hud;extractHeart(Lnet/minecraft/client/gui/GuiGraphicsExtractor;Lnet/minecraft/client/gui/Hud$HeartType;IIZZZ)V", ordinal = 1))
    private void prepareAbsorptionMask(Hud instance, GuiGraphicsExtractor guiGraphics, Hud.HeartType heartType, int heartX, int heartY, boolean hardcore, boolean blinking, boolean half, Operation<Void> original) {
        if (partialhearts$aborptionFirst) {
            partialhearts$aborptionFirst = false;
            PatternManager.health = getCameraPlayer().getAbsorptionAmount();
        }
        original.call(instance, guiGraphics, heartType, heartX, heartY, hardcore, blinking, false);
    }
    @WrapOperation(method = "extractHearts", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/Hud;extractHeart(Lnet/minecraft/client/gui/GuiGraphicsExtractor;Lnet/minecraft/client/gui/Hud$HeartType;IIZZZ)V", ordinal = 2))
    private void prepareFlashingMask(Hud instance, GuiGraphicsExtractor guiGraphics, Hud.HeartType heartType, int heartX, int heartY, boolean hardcore, boolean blinking, boolean half, Operation<Void> original) {
        if (partialhearts$first) {
            partialhearts$first = false;
            partialhearts$blinkingCalled = true;
            PatternManager.health = PatternManager.displayHealthFloat;
        }
        original.call(instance, guiGraphics, heartType, heartX, heartY, hardcore, blinking, false);
    }
    @WrapOperation(method = "extractHearts", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/Hud;extractHeart(Lnet/minecraft/client/gui/GuiGraphicsExtractor;Lnet/minecraft/client/gui/Hud$HeartType;IIZZZ)V", ordinal = 3))
    private void prepareHeartMask(Hud instance, GuiGraphicsExtractor guiGraphics, Hud.HeartType heartType, int heartX, int heartY, boolean hardcore, boolean blinking, boolean half, Operation<Void> original) {
        if (!partialhearts$blinkingCalled) {
            if (partialhearts$first) {
                partialhearts$first = false;
                PatternManager.health = getCameraPlayer().getHealth();
            }
            original.call(instance, guiGraphics, heartType, heartX, heartY, hardcore, blinking, false);
        }
    }

    @Inject(method = "extractHearts", at = @At("TAIL"))
    public void resetFirstHeartTrackers(GuiGraphicsExtractor guiGraphics, Player player, int i, int j, int k, int l, float f, int m, int n, int o, boolean bl, CallbackInfo ci) {
        partialhearts$first = true;
        partialhearts$aborptionFirst = true;
        partialhearts$blinkingCalled = false;
    }
}
