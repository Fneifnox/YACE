package net.fneifnox.yace.mixin.accessor;

import dev.isxander.yacl3.api.OptionGroup;
import dev.isxander.yacl3.gui.OptionListWidget;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(OptionListWidget.GroupSeparatorEntry.class)
public interface GroupSeparatorEntryAccessor {
    @Accessor("group")
    OptionGroup getGroup();
}
