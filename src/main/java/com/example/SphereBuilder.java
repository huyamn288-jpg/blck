package com.example;

import com.mojang.math.Transformation;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Display;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;

import org.joml.Quaternionf;
import org.joml.Vector3f;

// One display entity that shows the round black sphere model.
// The model is 32 px across (2 blocks at scale 1). Scale 8 makes it 16 blocks across.
// Centered on the ground spot: half under the ground, half above.
public final class SphereBuilder {

	private static final float SCALE = 8f;

	private SphereBuilder() {}

	public static Display.ItemDisplay spawn(ServerLevel level, Vec3 center, int radius) {
		Display.ItemDisplay d = new Display.ItemDisplay(displayType("item_display"), level);
		d.setItemStack(new ItemStack(ExampleMod.BLACK_SPHERE));
		d.setBillboardConstraints(Display.BillboardConstraints.FIXED);
		d.setPos(center.x, center.y, center.z);
		d.setTransformation(new Transformation(
				new Vector3f(0f, 0f, 0f),
				new Quaternionf(),
				new Vector3f(SCALE, SCALE, SCALE),
				new Quaternionf()));
		level.addFreshEntity(d);
		return d;
	}

	@SuppressWarnings("unchecked")
	private static <T extends Display> EntityType<T> displayType(String name) {
		return (EntityType<T>) BuiltInRegistries.ENTITY_TYPE.getValue(
				Identifier.fromNamespaceAndPath("minecraft", name));
	}
}
