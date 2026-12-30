package net.midget807.disenchanted.mixin.accessor;

import net.minecraft.world.item.CrossbowItem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(CrossbowItem.class)
public interface CrossbowItemAccessor {
    @Accessor("startSoundPlayed")
    boolean startSoundPlayed();

    @Accessor("startSoundPlayed")
    void setStartSoundPlayed(boolean value);

    @Accessor("midLoadSoundPlayed")
    boolean midLoadSoundPlayed();

    @Accessor("midLoadSoundPlayed")
    void setMidLoadSoundPlayed(boolean value);
}
