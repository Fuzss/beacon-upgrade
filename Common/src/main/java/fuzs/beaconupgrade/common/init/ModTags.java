package fuzs.beaconupgrade.common.init;

import fuzs.beaconupgrade.common.BeaconUpgrade;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.block.Block;

public class ModTags {
    public static class Blocks {
        public static final TagKey<Block> UNALTERED_BEACONS_BLOCK_TAG = register("unaltered_beacons");

        private static TagKey<Block> register(String name) {
            return TagKey.create(Registries.BLOCK, BeaconUpgrade.id(name));
        }
    }

    public static class EntityTypes {
        public static final TagKey<EntityType<?>> PLAYER_BEACON_TARGETS_ENTITY_TAG = register("player_beacon_targets");
        public static final TagKey<EntityType<?>> PET_BEACON_TARGETS_ENTITY_TAG = register("pet_beacon_targets");
        public static final TagKey<EntityType<?>> FRIEND_BEACON_TARGETS_ENTITY_TAG = register("friend_beacon_targets");
        public static final TagKey<EntityType<?>> ANIMAL_BEACON_TARGETS_ENTITY_TAG = register("animal_beacon_targets");

        private static TagKey<EntityType<?>> register(String name) {
            return TagKey.create(Registries.ENTITY_TYPE, BeaconUpgrade.id(name));
        }
    }
}
