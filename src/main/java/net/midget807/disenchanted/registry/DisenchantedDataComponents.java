package net.midget807.disenchanted.registry;

import com.mojang.serialization.Codec;
import net.midget807.disenchanted.DisenchantedMain;
import net.midget807.disenchanted.component.ArmorBoxContents;
import net.midget807.disenchanted.component.BypassedAttributeTooltip;
import net.midget807.disenchanted.component.ExpandableTooltip;
import net.midget807.disenchanted.component.SubnameTooltip;
import net.midget807.disenchanted.component.TripleShotContents;
import net.midget807.disenchanted.component.TripleShotProjectiles;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.ComponentSerialization;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.util.ExtraCodecs;

import java.util.function.UnaryOperator;

public class DisenchantedDataComponents {
    public static final DataComponentType<ExpandableTooltip> EXPANDABLE_TOOLTIP = register(
            "expandable_tooltip", b -> b.persistent(ExpandableTooltip.CODEC).networkSynchronized(ExpandableTooltip.STREAM_CODEC).cacheEncoding()
    );
    public static final DataComponentType<BypassedAttributeTooltip> BYPASSED_ATTRIBUTE_TOOLTIP = register(
            "bypassed_attribute_tooltip", b -> b.persistent(BypassedAttributeTooltip.CODEC).networkSynchronized(BypassedAttributeTooltip.STREAM_CODEC).cacheEncoding()
    );
    public static final DataComponentType<SubnameTooltip> SUBNAME_TOOLTIP = register(
            "subname_tooltip", b -> b.persistent(SubnameTooltip.CODEC).networkSynchronized(SubnameTooltip.STREAM_CODEC).cacheEncoding()
    );
    public static final DataComponentType<Integer> ARROW_INT_DATA = register("arrow_int_data", b -> b.persistent(Codec.INT).networkSynchronized(ByteBufCodecs.INT));
    public static final DataComponentType<Boolean> ARROW_BOOL_DATA = register("arrow_bool_data", b -> b.persistent(Codec.BOOL).networkSynchronized(ByteBufCodecs.BOOL));
    public static final DataComponentType<TripleShotContents> TRIPLE_SHOT_CONTENTS = register(
            "triple_shot_contents", b -> b.persistent(TripleShotContents.CODEC).networkSynchronized(TripleShotContents.STREAM_CODEC).cacheEncoding()
    );
    public static final DataComponentType<TripleShotProjectiles> TRIPLE_SHOT_PROJECTILES = register(
            "triple_shot_projectiles", b -> b.persistent(TripleShotProjectiles.CODEC).networkSynchronized(TripleShotProjectiles.STREAM_CODEC).cacheEncoding()
    );
    public static final DataComponentType<ArmorBoxContents> ARMOR_BOX_CONTENTS = register(
            "armor_box_contents", b -> b.persistent(ArmorBoxContents.CODEC).networkSynchronized(ArmorBoxContents.STREAM_CODEC).cacheEncoding()
    );
    /*public static final DataComponentType<SackContents> SACK_CONTENTS = register(
            "armor_box_contents", b -> b.persistent(SackContents.CODEC).networkSynchronized(SackContents.STREAM_CODEC).cacheEncoding()
    );*/
    public static final DataComponentType<Component> SIGNED_CONTRACT_SUBTEXT = register(
            "signed_contract_subtext", b -> b.persistent(ComponentSerialization.CODEC).networkSynchronized(ComponentSerialization.STREAM_CODEC).cacheEncoding()
    );
    public static final DataComponentType<Integer> EFFIGY_SOUL_COUNT = register("effigy_soul_count", b -> b.persistent(ExtraCodecs.NON_NEGATIVE_INT).ignoreSwapAnimation().networkSynchronized(ByteBufCodecs.VAR_INT));

    private static <T> DataComponentType<T> register(final String name, final UnaryOperator<DataComponentType.Builder<T>> builder) {
        return Registry.register(BuiltInRegistries.DATA_COMPONENT_TYPE, DisenchantedMain.id(name), builder.apply(DataComponentType.builder()).build());
    }

    public static void registerModDataComponents() {
        DisenchantedMain.LOGGER.info("Registering Disenchanted Data Components");
    }
}
