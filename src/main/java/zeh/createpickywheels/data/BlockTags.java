package zeh.createpickywheels.data;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;
import zeh.createpickywheels.CreatePickyWheels;
import zeh.createpickywheels.common.PickyTags;

import java.util.concurrent.CompletableFuture;

public class BlockTags extends BlockTagsProvider {


    public BlockTags(PackOutput output,
                     CompletableFuture<HolderLookup.Provider> lookupProvider,
                     @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, CreatePickyWheels.MODID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(PickyTags.WINDMILLS_NON_OBSTRUCTIVE)
                //.add(Blocks.CAMPFIRE)
                .getInternalBuilder();
    }

}
