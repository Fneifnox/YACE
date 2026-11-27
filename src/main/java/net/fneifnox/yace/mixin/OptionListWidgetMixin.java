package net.fneifnox.yace.mixin;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import dev.isxander.yacl3.api.OptionGroup;
import dev.isxander.yacl3.gui.OptionListWidget;
import net.fneifnox.yace.mixin.accessor.GroupSeparatorEntryAccessor;
import net.fneifnox.yace.optionGroup.YaceOptionGroup;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(OptionListWidget.class)
public class OptionListWidgetMixin {

    @WrapWithCondition(method = "expandAllGroups", at = @At(value = "INVOKE", target = "Ldev/isxander/yacl3/gui/OptionListWidget$GroupSeparatorEntry;setExpanded(Z)V"))
    private boolean toggleGroupExpanding(OptionListWidget.GroupSeparatorEntry groupSeparatorEntry, boolean expanded) {
        OptionGroup group = ((GroupSeparatorEntryAccessor) groupSeparatorEntry).getGroup();
        return !(group instanceof YaceOptionGroup yaceOptionGroup) || !yaceOptionGroup.keepCollapseOnSearch();
    }
}
