package net.dino.moremcv.block.entity;
import io.github.lieonlion.mcv.block.MoreChestBlock;
import net.dino.moremcv.block.MoreMoreChestBlock;
import net.dino.moremcv.init.MMCVBlockInit;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.ChestBlockEntity;
import net.minecraft.block.entity.LootableContainerBlockEntity;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;
public class MoreMoreChestBlockEntity extends ChestBlockEntity {
    public MoreMoreChestBlockEntity(BlockPos blockPos, BlockState blockState) {
        super(MMCVBlockInit.MORE_MORE_CHEST_BLOCK_ENTITY, blockPos, blockState);
        //registers the position (blockPos) and direction (blockState) the block is facing to the MORE_MORE_CHEST_BLOCK_ENTITY variable
    }

    @Override
    protected Text getContainerName() {
        if (this.getCachedState().getBlock() instanceof MoreMoreChestBlock customBlock) {
            return Text.translatable("container.moremcv_ns." + customBlock.chestType + "_chest");
        }
        return Text.translatable("container.lolmcv.oak_chest");
        //That way, if it cannot find a specific chest tied to the planks type, it will fall back to an oak chest.
    }
    public MoreMoreChestBlock getBlock() {
        return (MoreMoreChestBlock)this.getCachedState().getBlock();
        //lets other classes grab the block without having to manually recreate it every time
    }
}    //9/10/26: this isnt working this pises me off
//10/10/26: it works with BlockEntity. Honestly entirely my fault