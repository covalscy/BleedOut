package com.covalscy.bleedout.api;

import com.covalscy.bleedout.BleedOutMod;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

/**
 * Item tags recognized by BleedOut for addon integration.
 */
public final class BleedOutTags {
    private BleedOutTags() {
    }

    public static final class Items {
        private Items() {
        }

        /**
         * Items in this tag may be held and used (RMB) while the player is downed/bleeding.
         */
        public static final TagKey<Item> USABLE_WHILE_BLEEDING = ItemTags.create(
                new ResourceLocation(BleedOutMod.MODID, "usable_while_bleeding")
        );

        /**
         * Items in this tag suppress BleedOut's default entity-interact revive when held in main hand
         * so an addon can provide its own item-use resuscitation flow.
         */
        public static final TagKey<Item> CUSTOM_REVIVE_TOOL = ItemTags.create(
                new ResourceLocation(BleedOutMod.MODID, "custom_revive_tool")
        );
    }
}
