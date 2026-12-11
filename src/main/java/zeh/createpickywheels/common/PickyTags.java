package zeh.createpickywheels.common;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;

public class PickyTags {
    public static final TagKey<Biome> TFC_WHITELIST = create("tfc_whitelist");
    public static final TagKey<Biome> WATERWHEELS_WHITELIST = create("waterwheels_whitelist");
    public static final TagKey<Biome> WATERWHEELS_BOOSTED = create("waterwheels_boosted");
    public static final TagKey<Biome> WINDMILLS_WHITELIST = create("windmills_whitelist");
    public static final TagKey<Biome> WINDMILLS_BOOSTED = create("windmills_boosted");
    public static final TagKey<Block> WINDMILLS_NON_OBSTRUCTIVE = blockTag("windmills_non_obstructive");

    private static TagKey<Biome> create(String id) {
        return TagKey.create(Registries.BIOME, ResourceLocation.fromNamespaceAndPath(zeh.createpickywheels.CreatePickyWheels.MODID, id));
    }

    private static TagKey<Block> blockTag(String id) {
        return TagKey.create(Registries.BLOCK, ResourceLocation.fromNamespaceAndPath(zeh.createpickywheels.CreatePickyWheels.MODID, id));
    }
}
