package net.midget807.disenchanted.registry;

import net.midget807.disenchanted.DisenchantedMain;
import net.midget807.disenchanted.entity.MagicArrow;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;

public class DisenchantedEntities {
    public static final ResourceKey<EntityType<?>> MAGIC_ARROW_ID = createId("magic_arrow");

    public static final EntityType<MagicArrow> MAGIC_ARROW = register(
            MAGIC_ARROW_ID,
            EntityType.Builder.<MagicArrow>of(MagicArrow::new, MobCategory.MISC)
                    .noLootTable()
                    .sized(0.5f, 0.5f)
                    .eyeHeight(0.13f)
                    .clientTrackingRange(4)
                    .updateInterval(20)
    );

    private static <T extends Entity> EntityType<T> register(ResourceKey<EntityType<?>> entityId, EntityType.Builder<T> builder) {
        return Registry.register(BuiltInRegistries.ENTITY_TYPE, entityId, builder.build(entityId));
    }

    private static ResourceKey<EntityType<?>> createId(final String name) {
        return ResourceKey.create(Registries.ENTITY_TYPE, DisenchantedMain.id(name));
    }
    public static void registerModEntities() {
        DisenchantedMain.LOGGER.info("Registering Disenchanted Entities");
    }
}
