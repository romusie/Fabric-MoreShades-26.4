package net.romusie.moreshades.item;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.romusie.moreshades.MoreShades;

import java.util.function.Function;

public class ModItems {
    public static final Item DARK_BLUE_DYE = registerItem("dark_blue_dye", Item::new);
    public static final Item DARK_BROWN_DYE = registerItem("dark_brown_dye", Item::new);
    public static final Item DARK_CYAN_DYE = registerItem("dark_cyan_dye", Item::new);
    public static final Item DARK_GRAY_DYE = registerItem("dark_gray_dye", Item::new);
    public static final Item DARK_GREEN_DYE = registerItem("dark_green_dye", Item::new);
    public static final Item DARK_LIME_DYE = registerItem("dark_lime_dye", Item::new);
    public static final Item DARK_MAGENTA_DYE = registerItem("dark_magenta_dye", Item::new);
    public static final Item DARK_ORANGE_DYE = registerItem("dark_orange_dye", Item::new);
    public static final Item DARK_PINK_DYE = registerItem("dark_pink_dye", Item::new);
    public static final Item DARK_PURPLE_DYE = registerItem("dark_purple_dye", Item::new);
    public static final Item DARK_RED_DYE = registerItem("dark_red_dye", Item::new);
    public static final Item DARK_YELLOW_DYE = registerItem("dark_yellow_dye", Item::new);
    public static final Item LIGHT_BROWN_DYE = registerItem("light_brown_dye", Item::new);
    public static final Item LIGHT_CYAN_DYE = registerItem("light_cyan_dye", Item::new);
    public static final Item LIGHT_GREEN_DYE = registerItem("light_green_dye", Item::new);
    public static final Item LIGHT_LIME_DYE = registerItem("light_lime_dye", Item::new);
    public static final Item LIGHT_MAGENTA_DYE = registerItem("light_magenta_dye", Item::new);
    public static final Item LIGHT_ORANGE_DYE = registerItem("light_orange_dye", Item::new);
    public static final Item LIGHT_PINK_DYE = registerItem("light_pink_dye", Item::new);
    public static final Item LIGHT_PURPLE_DYE = registerItem("light_purple_dye", Item::new);
    public static final Item LIGHT_RED_DYE = registerItem("light_red_dye", Item::new);
    public static final Item LIGHT_YELLOW_DYE = registerItem("light_yellow_dye", Item::new);





     private static Item registerItem(String name, Function<Item.Properties, Item> itemFunction) {
         return Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(MoreShades.MOD_ID, name),
                 itemFunction.apply(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(MoreShades.MOD_ID, name)))));
     }

    public static void registerModItems() {
        MoreShades.LOGGER.info("Registering ModItems for " + MoreShades.MOD_ID);

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS).register(output -> {
            output.accept(DARK_GRAY_DYE);
            output.accept(LIGHT_BROWN_DYE);
            output.accept(DARK_BLUE_DYE);
            output.accept(DARK_CYAN_DYE);
            output.accept(DARK_GREEN_DYE);
            output.accept(DARK_LIME_DYE);
            output.accept(DARK_PINK_DYE);
            output.accept(DARK_PURPLE_DYE);
            output.accept(DARK_RED_DYE);
            output.accept(DARK_YELLOW_DYE);
            output.accept(DARK_MAGENTA_DYE);
            output.accept(DARK_BROWN_DYE);
            output.accept(DARK_ORANGE_DYE);
            output.accept(LIGHT_PINK_DYE);
            output.accept(LIGHT_PURPLE_DYE);
            output.accept(LIGHT_RED_DYE);
            output.accept(LIGHT_YELLOW_DYE);
            output.accept(LIGHT_MAGENTA_DYE);
            output.accept(LIGHT_CYAN_DYE);
            output.accept(LIGHT_GREEN_DYE);
            output.accept(LIGHT_LIME_DYE);
            output.accept(LIGHT_ORANGE_DYE);

        });

    }

}
