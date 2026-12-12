package com.robotgolem;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.npc.villager.Villager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SpawnEggItem;

public class RobotGolemMod implements ModInitializer {
    public static final String ID = "robotgolem";

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(ID, path);
    }

    private static final ResourceKey<EntityType<?>> GOLEM_KEY =
            ResourceKey.create(Registries.ENTITY_TYPE, id("robot_golem"));
    private static final ResourceKey<Item> EGG_KEY =
            ResourceKey.create(Registries.ITEM, id("robot_golem_spawn_egg"));

    public static final EntityType<RobotGolemEntity> ROBOT_GOLEM = Registry.register(
            BuiltInRegistries.ENTITY_TYPE, GOLEM_KEY,
            EntityType.Builder.<RobotGolemEntity>of(RobotGolemEntity::new, MobCategory.MISC)
                    .sized(0.6F, 1.1F)
                    .build(GOLEM_KEY));

    public static final Item SPAWN_EGG = Registry.register(
            BuiltInRegistries.ITEM, EGG_KEY,
            new SpawnEggItem(new Item.Properties().spawnEgg(ROBOT_GOLEM).setId(EGG_KEY)));

    @Override
    public void onInitialize() {
        FabricDefaultAttributeRegistry.register(ROBOT_GOLEM, RobotGolemEntity.createRobotAttributes());
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.SPAWN_EGGS)
                .register(tab -> tab.accept(SPAWN_EGG));

        // Koyluye vuran olursa yakindaki robot golemler hemen saldirir
        ServerLivingEntityEvents.ALLOW_DAMAGE.register((entity, source, amount) -> {
            if (entity instanceof Villager
                    && source.getEntity() instanceof LivingEntity attacker
                    && !(attacker instanceof RobotGolemEntity)
                    && !(attacker instanceof Player p && (p.isCreative() || p.isSpectator()))) {
                for (RobotGolemEntity golem : entity.level().getEntitiesOfClass(
                        RobotGolemEntity.class, entity.getBoundingBox().inflate(24))) {
                    golem.setLastHurtByMob(attacker);
                    golem.setTarget(attacker);
                }
            }
            return true;
        });
    }
}
