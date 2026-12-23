package com.example;

import net.fabricmc.api.ModInitializer;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ExampleMod implements ModInitializer {
	public static final String MOD_ID = "sphere-remote";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	public static final ResourceKey<Item> REMOTE_KEY =
			ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(MOD_ID, "sphere_remote"));

	public static final Item SPHERE_REMOTE = Registry.register(
			BuiltInRegistries.ITEM,
			REMOTE_KEY,
			new SphereRemoteItem(new Item.Properties().setId(REMOTE_KEY).stacksTo(1))
	);

	// The round black sphere model (one display entity)
	public static final ResourceKey<Item> SPHERE_KEY =
			ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(MOD_ID, "black_sphere"));

	public static final Item BLACK_SPHERE = Registry.register(
			BuiltInRegistries.ITEM,
			SPHERE_KEY,
			new Item(new Item.Properties().setId(SPHERE_KEY))
	);

	@Override
	public void onInitialize() {
		LOGGER.info("Sphere Remote loaded!");
	}
}
