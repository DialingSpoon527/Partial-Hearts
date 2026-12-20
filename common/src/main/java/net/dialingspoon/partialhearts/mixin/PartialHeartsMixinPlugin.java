package net.dialingspoon.partialhearts.mixin;

import net.dialingspoon.partialhearts.PlatformSpecific;
import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;

import java.util.List;
import java.util.Set;

public class PartialHeartsMixinPlugin implements IMixinConfigPlugin {

    @Override
    public void onLoad(String mixinPackage) {}

    @Override
    public String getRefMapperConfig() {
        return null;
    }

    @Override
    public boolean shouldApplyMixin(String targetClassName, String mixinClassName) {
        if (mixinClassName.contains("partialhearts.mixin.colorful"))
            return PlatformSpecific.isModLoaded("colorfulhearts");
        if (mixinClassName.contains("partialhearts.mixin.armorpointspp"))
            return PlatformSpecific.isModLoaded("armorpointspp");
        if (mixinClassName.contains("partialhearts.mixin.overflowingbars"))
            return PlatformSpecific.isModLoaded("overflowingbars");
        if (mixinClassName.contains("partialhearts.mixin.immediatelyfast"))
            return PlatformSpecific.isModLoaded("immediatelyfast");

        if (mixinClassName.contains("partialhearts.mixin.appleskin"))
            return PlatformSpecific.isModLoaded("appleskin");

        return true;
    }

    @Override
    public void acceptTargets(Set<String> myTargets, Set<String> otherTargets) {}

    @Override
    public List<String> getMixins() {
        return null;
    }

    @Override
    public void preApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {}

    @Override
    public void postApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {}
}
