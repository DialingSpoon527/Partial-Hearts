package net.dialingspoon.partialhearts.mixin.appleskin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.dialingspoon.partialhearts.PatternManager;
import net.minecraft.client.gui.Hud;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(targets = "squeek.appleskin.client.HUDOverlayHandler", remap = false)
public abstract class AppleSkinHudOverlayMixin {
    @ModifyExpressionValue(
            method = "drawHealthOverlay",
            at = @At(value = "INVOKE", target = "Ljava/lang/Math;ceil(D)D", ordinal = 1))
    private static double includePartiallyFilledHeart(double roundedHealth, @Local(argsOnly = true, ordinal = 0) float health) {
        return health;
    }

    @ModifyExpressionValue(
            method = "drawHealthOverlay",
            at = @At(value = "INVOKE", target = "Lsqueek/appleskin/helpers/TextureHelper;getHeartTexture(ZLsqueek/appleskin/helpers/TextureHelper$HeartType;)Lnet/minecraft/resources/Identifier;", ordinal = 1))
    private static Identifier usePartialHeartSprite(Identifier sprite,
                                                    @Local(argsOnly = true, ordinal = 1) float modifiedHealth,
                                                    @Local(name = "i") int heartIndex,
                                                    @Local(name = "isHardcore") boolean hardcore) {
        float healthInHeart = modifiedHealth - heartIndex * 2;
        if (healthInHeart < 2) {
            PatternManager.health = modifiedHealth;
            return Hud.HeartType.NORMAL.getSprite(hardcore, false, false);
        }
        return sprite;
    }
}
