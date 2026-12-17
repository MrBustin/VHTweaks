package xyz.iwolfking.woldsvaults.mixin.accessors;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

import java.util.Set;

@Mixin(BlockEntityType.class)
public interface BlockEntityTypeAccessor {
    @Accessor("validBlocks")
    Set<Block> woldsvaults$getValidBlocks();

    @Mutable
    @Accessor("validBlocks")
    void woldsvaults$setValidBlocks(Set<Block> blocks);
}
