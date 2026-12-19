package xyz.iwolfking.woldsvaults.events;

import iskallia.vault.gear.modification.GearModification;
import iskallia.vault.gear.trinket.TrinketEffect;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import xyz.iwolfking.woldsvaults.api.pehkui.CustomScaleTypes;
// VH 4.3 disabled: import xyz.iwolfking.woldsvaults.entities.client.ProtectVillagerEntityRenderer;
import xyz.iwolfking.woldsvaults.entities.astral.client.renderers.*;
import xyz.iwolfking.woldsvaults.init.*;
import xyz.iwolfking.woldsvaults.init.client.ModModels;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD, modid = "woldsvaults")
public class RegistryEvents {
    @SubscribeEvent
    public static void onBlockRegister(RegistryEvent.Register<Block> event) {
        ModBlocks.registerBlocks(event);
    }

    @SubscribeEvent
    public static void onItemRegister(RegistryEvent.Register<Item> event) {
        ModBlocks.registerBlockItems(event);
    }

    @SubscribeEvent
    public static void onTileEntityRegister(RegistryEvent.Register<BlockEntityType<?>> event) {
        ModBlocks.registerTileEntities(event);
    }

    @SubscribeEvent
    public static void onContainerRegister(RegistryEvent.Register<MenuType<?>> event) {
        ModContainers.register(event);
    }

    @SubscribeEvent
    public static void onTrinketRegistry(RegistryEvent.Register<TrinketEffect<?>> event) {
        ModTrinkets.init(event);
    }

    @SubscribeEvent
    public static void onRegisterRenderers(EntityRenderersEvent.RegisterRenderers event) {
        ModBlocks.registerTileEntityRenderers(event);
// VH 4.3 disabled:         event.registerEntityRenderer(ModEntities.PROTECT_VILLAGER, ProtectVillagerEntityRenderer::new);
        event.registerEntityRenderer(ModEntities.LOGINAR, LoginarEntityRenderer::new);
        event.registerEntityRenderer(ModEntities.ASTRAL_STALKER, AstralStalkerRenderer::new);
        event.registerEntityRenderer(ModEntities.NEBULA_SENTINEL, NebulaSentinelRenderer::new);
        event.registerEntityRenderer(ModEntities.STAR_DEVOURER_ENTITY, StarDevourerRenderer::new);
        event.registerEntityRenderer(ModEntities.SINGULARITY_CREEPER, SingularityCreeperRenderer::new);

    }

    @SubscribeEvent
    public static void onParticleRegister(RegistryEvent.Register<ParticleType<?>> event) {
        ModParticles.register(event);
    }

    @SubscribeEvent
    public static void onEffectRegister(RegistryEvent.Register<MobEffect> event) {
        CustomScaleTypes.init();
        ModEffects.register(event);
    }

    @SubscribeEvent
    public static void onEntityRegister(RegistryEvent.Register<EntityType<?>> event) {
        ModEntities.register(event);
    }

    @SubscribeEvent
    public static void onModelRegister(ModelRegistryEvent event) {
        ModModels.setupRenderLayers();
    }

    @SubscribeEvent
    public static void onSoundRegister(RegistryEvent.Register<SoundEvent> event) {
        ModSounds.registerSounds(event);
    }

    @SubscribeEvent
    public static void onModificationRegistry(RegistryEvent.Register<GearModification> event) {
        ModGearModifications.init(event);
    }

}
