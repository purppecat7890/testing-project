package dev.purppecat.marvelprophecies.data.model;

import dev.purppecat.marvelprophecies.MarvelProphecies;
import dev.purppecat.marvelprophecies.world.item.MarvelPropheciesItems;
import java.util.Optional;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.model.ItemModelUtils;
import net.minecraft.client.data.models.model.ModelLocationUtils;
import net.minecraft.client.data.models.model.ModelTemplate;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.client.data.models.model.TextureMapping;
import net.minecraft.client.data.models.model.TextureSlot;
import net.minecraft.client.renderer.item.ItemModel;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;

public class MarvelPropheciesModelProvider extends ModelProvider {
    public MarvelPropheciesModelProvider(PackOutput output) {
        super(output, MarvelProphecies.MODID);
    }

    @Override
    protected void registerModels(BlockModelGenerators blockModels, ItemModelGenerators itemModels) {
        itemModels.generateFlatItem(MarvelPropheciesItems.SUPER_SOLDIER_SERUM_VIAL.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(MarvelPropheciesItems.MAGNETIC_RECALL_UPGRADE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(MarvelPropheciesItems.VIBRANIUM_THROWING_PLATE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(MarvelPropheciesItems.VIBRANIUM_THROWING_DISC.get(), ModelTemplates.FLAT_ITEM);

        generateVibraniumShield(
                itemModels,
                MarvelPropheciesItems.VIBRANIUM_SHIELD.asItem(),
                Identifier.fromNamespaceAndPath(MarvelProphecies.MODID, "item/model/vibranium_shield_model"),
                "_shield_model",
                "2");

        generateVibraniumShield(
                itemModels,
                MarvelPropheciesItems.CAPTAIN_AMERICA_SHIELD.asItem(),
                Identifier.fromNamespaceAndPath(MarvelProphecies.MODID, "item/model/captain_america_shield_model"),
                "_shield_model",
                "2");
    }

    private void generateVibraniumShield(ItemModelGenerators itemModels, Item shieldItem, Identifier textureLocation, String modelSuffix, String textureSlotName) {
        ItemModel.Unbaked flatModel = ItemModelUtils.plainModel(itemModels.createFlatItemModel(shieldItem, ModelTemplates.FLAT_ITEM));
        TextureSlot slot = TextureSlot.create(textureSlotName);
        Identifier parentModel = Identifier.fromNamespaceAndPath(MarvelProphecies.MODID, "custom/vibranium_shield_model");
        Identifier variantModelId = ModelLocationUtils.getModelLocation(shieldItem, modelSuffix);

        ModelTemplate shieldVariantTemplate = new ModelTemplate(Optional.of(parentModel), Optional.of(modelSuffix), slot);
        shieldVariantTemplate.create(variantModelId, new TextureMapping().put(slot, new Material(textureLocation)), itemModels.modelOutput);

        ItemModel.Unbaked inHandModel = ItemModelUtils.plainModel(variantModelId);
        itemModels.itemModelOutput.accept(shieldItem, ItemModelGenerators.createFlatModelDispatch(flatModel, inHandModel));
    }
}
