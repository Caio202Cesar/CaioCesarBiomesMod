package com.caiocesarmods.caiocesarbiomes.item.custom;

import net.minecraft.block.BlockState;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.AxeItem;
import net.minecraft.item.IItemTier;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.text.TranslationTextComponent;
import net.minecraft.world.World;

import javax.annotation.Nullable;
import java.util.List;

public class ChainsawItem extends AxeItem {
    public ChainsawItem(IItemTier tier, float attackDamage, float attackSpeed,
                        Item.Properties properties) {
        super(tier, attackDamage, attackSpeed, properties);
    }

    @Override
    public boolean onBlockStartBreak(ItemStack stack, BlockPos pos, PlayerEntity player) {

        World world = player.world;

        if (!world.isRemote) {

            for (int x = -1; x <= 1; x++) {
                for (int y = -1; y <= 1; y++) {
                    for (int z = -1; z <= 1; z++) {

                        BlockPos targetPos = pos.add(x, y, z);

                        if (targetPos.equals(pos)) continue;

                        BlockState state = world.getBlockState(targetPos);

                        if (state.isIn(BlockTags.LEAVES) ||
                                state.isIn(BlockTags.LOGS)) {

                            world.destroyBlock(targetPos, true);
                        }
                    }
                }
            }
        }

        return false;
    }

    @Override
    public void addInformation(ItemStack stack, @Nullable World worldIn, List<ITextComponent> tooltip, ITooltipFlag flagIn) {
        super.addInformation(stack, worldIn, tooltip, flagIn);
        tooltip.add(new TranslationTextComponent("tooltip.caiocesarbiomes.chainsaw").mergeStyle(TextFormatting.GRAY));

    }
}
