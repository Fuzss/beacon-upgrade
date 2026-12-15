package fuzs.beaconupgrade.common.data.tags;

import fuzs.beaconupgrade.common.init.ModTags;
import fuzs.puzzleslib.common.api.data.v3.core.DataProviderContext;
import fuzs.puzzleslib.common.api.data.v3.tags.AbstractTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypeIds;

public class ModEntityTypeTagsProvider extends AbstractTagsProvider<EntityType<?>> {

    public ModEntityTypeTagsProvider(DataProviderContext context) {
        super(Registries.ENTITY_TYPE, context);
    }

    @Override
    public void addTags(HolderLookup.Provider provider) {
        this.tag(ModTags.EntityTypes.PLAYER_BEACON_TARGETS_ENTITY_TAG);
        this.tag(ModTags.EntityTypes.PET_BEACON_TARGETS_ENTITY_TAG);
        this.tag(ModTags.EntityTypes.FRIEND_BEACON_TARGETS_ENTITY_TAG).add(EntityTypeIds.ALLAY);
        this.tag(ModTags.EntityTypes.ANIMAL_BEACON_TARGETS_ENTITY_TAG);
    }
}
