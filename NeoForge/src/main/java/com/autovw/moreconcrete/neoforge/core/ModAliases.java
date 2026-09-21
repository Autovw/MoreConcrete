package com.autovw.moreconcrete.neoforge.core;

import com.autovw.moreconcrete.common.MoreConcrete;
import com.autovw.moreconcrete.common.common.ColourUtil;
import com.autovw.moreconcrete.common.common.block.BlockType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;

/**
 * @author Autovw
 */
public final class ModAliases
{
    public static void init()
    {
        ColourUtil.getBlocksByType(BlockType.SLAB).forEach(ModAliases::addAlias);
        ColourUtil.getBlocksByType(BlockType.STAIRS).forEach(ModAliases::addAlias);
    }

    private static void addAlias(String path)
    {
        Identifier originalId = Identifier.fromNamespaceAndPath(MoreConcrete.MOD_ID, path);
        Identifier replacementId = Identifier.withDefaultNamespace(path);
        BuiltInRegistries.BLOCK.addAlias(originalId, replacementId);
        BuiltInRegistries.ITEM.addAlias(originalId, replacementId);
    }
}
