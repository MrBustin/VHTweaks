package xyz.iwolfking.woldsvaults.init;

import iskallia.vault.VaultMod;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.monster.Evoker;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.monster.Zombie;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import xyz.iwolfking.woldsvaults.WoldsVaults;
import xyz.iwolfking.woldsvaults.entities.*;
import net.minecraft.world.entity.npc.Villager;
import xyz.iwolfking.woldsvaults.entities.aprilfools.JackBoxEntity;
import xyz.iwolfking.woldsvaults.entities.astral.*;
import xyz.iwolfking.woldsvaults.entities.barnyard.HostileChickenEntity;
import xyz.iwolfking.woldsvaults.entities.barnyard.HostilePigEntity;
import xyz.iwolfking.woldsvaults.entities.barnyard.HostileSheepEntity;
import xyz.iwolfking.woldsvaults.entities.ghosts.*;
import xyz.iwolfking.woldsvaults.entities.msc.*;
import xyz.iwolfking.woldsvaults.entities.thanksgiving.CranberrySlimeEntity;
import xyz.iwolfking.woldsvaults.entities.thanksgiving.HaturkeyEntity;
import xyz.iwolfking.woldsvaults.entities.thanksgiving.HostileTurkeyEntity;
import xyz.iwolfking.woldsvaults.items.gear.rang.VaultRangEntity;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

public class ModEntities {
    private static final Map<EntityType<? extends LivingEntity>, Supplier<AttributeSupplier.Builder>> ATTRIBUTE_BUILDERS = new HashMap<>();
    public static EntityType<WoldBoss> WOLD;
// VH 4.3 disabled:     public static EntityType<ProtectVillagerEntity> PROTECT_VILLAGER;
    public static EntityType<VaultNecromancer> VAULT_NECROMANCER;
    public static EntityType<GreenGhost> GREEN_GHOST;
    public static EntityType<BlueGhost> BLUE_GHOST;
    public static EntityType<BlackGhost> BLACK_GHOST;
    public static EntityType<BrownGhost> BROWN_GHOST;
    public static EntityType<DarkBlueGhost> DARK_BLUE_GHOST;
    public static EntityType<DarkRedGhost> DARK_RED_GHOST;
    public static EntityType<PurpleGhost> PURPLE_GHOST;
    public static EntityType<RedGhost> RED_GHOST;
    public static EntityType<YellowGhost> YELLOW_GHOST;
    public static EntityType<DarkGrayGhost> DARK_GRAY_GHOST;
    public static EntityType<VaultRangEntity> VAULT_RANG;
    public static EntityType<HostileTurkeyEntity> HOSTILE_TURKEY;
    public static EntityType<CranberrySlimeEntity> CRANBERRY_SLIME;
    public static EntityType<HostileChickenEntity> HOSTILE_CHICKEN;
    public static EntityType<HostileSheepEntity> HOSTILE_SHEEP;
    public static EntityType<HostilePigEntity> HOSTILE_PIG;
    public static EntityType<HaturkeyEntity> HATURKIN;
    public static EntityType<JackBoxEntity> JACK_BOX;
    public static EntityType<ThornCloudEntity> THORN_CLOUD;
    public static EntityType<IdonasBarrageArrowEntity> IDONAS_BARRAGE_ARROW;
    public static EntityType<IdonasBarrageEntity> IDONAS_BARRAGE;
    public static EntityType<CustomFangEntity> CUSTOM_FANGS;
    public static EntityType<LoginarHostileAlienEntity> LOGINAR;
    public static EntityType<AstralStalkerEntity> ASTRAL_STALKER;
    public static EntityType<NebulaSentinelEntity> NEBULA_SENTINEL;
    public static EntityType<SingularityCreeperEntity> SINGULARITY_CREEPER;
    public static EntityType<StarDevourerEntity> STAR_DEVOURER_ENTITY;
    public static EntityType<CrystalVendorEntity> CRYSTAL_VENDOR_ENTITY;
    public static EntityType<WitchskallEntity> WITCHSKALL;

    public static EntityType<VaultMeteor> VAULT_METEOR;
    public static EntityType<VaultMeteorArrow> METEOR_ARROW;
    public static EntityType<VaultMeteorStormEntity> STORM;
    public static EntityType<ApexPredatorEntity> APEX_PREDATOR;



    public static void register(RegistryEvent.Register<EntityType<?>> event) {
// VH 4.3 disabled:         PROTECT_VILLAGER = registerLivingWV("protect_villager", EntityType.Builder.of(ProtectVillagerEntity::new, MobCategory.MISC)
// VH 4.3 disabled:                 .sized(0.6F, 1.95F)
// VH 4.3 disabled:                 .clientTrackingRange(10)
// VH 4.3 disabled:                 .setCustomClientFactory((spawnEntity, level) -> new ProtectVillagerEntity(PROTECT_VILLAGER, level)), Villager::createAttributes, event);
        WOLD = registerLivingWV("wold", EntityType.Builder.of(WoldBoss::new, MobCategory.MONSTER)
                .sized(1.2F, 3.9F), Zombie::createAttributes, event);
        VAULT_NECROMANCER = registerLivingWV("vault_necromancer", EntityType.Builder.of(VaultNecromancer::new, MobCategory.MONSTER)
                .sized(0.6F, 1.95F)
                .clientTrackingRange(8)
                .setCustomClientFactory((spawnEntity, level) -> new VaultNecromancer(VAULT_NECROMANCER, level)), Evoker::createAttributes, event);
        GREEN_GHOST = registerLivingWV("green_ghost", EntityType.Builder.of(GreenGhost::new, MobCategory.MONSTER).sized(0.6F, 1.95F).clientTrackingRange(8).fireImmune().setCustomClientFactory(((spawnEntity, level) -> new GreenGhost(GREEN_GHOST, level))), GreenGhost::createAttributes, event);
        BLUE_GHOST = registerLivingWV("blue_ghost", EntityType.Builder.of(BlueGhost::new, MobCategory.MONSTER).sized(0.6F, 1.95F).clientTrackingRange(8).fireImmune().setCustomClientFactory(((spawnEntity, level) -> new BlueGhost(BLUE_GHOST, level))), BlueGhost::createAttributes, event);
        BLACK_GHOST = registerLivingWV("black_ghost", EntityType.Builder.of(BlackGhost::new, MobCategory.MONSTER).sized(0.6F, 1.95F).clientTrackingRange(8).fireImmune().setCustomClientFactory(((spawnEntity, level) -> new BlackGhost(BLACK_GHOST, level))), BlackGhost::createAttributes, event);
        BROWN_GHOST = registerLivingWV("brown_ghost", EntityType.Builder.of(BrownGhost::new, MobCategory.MONSTER).sized(0.6F, 1.95F).clientTrackingRange(8).fireImmune().setCustomClientFactory(((spawnEntity, level) -> new BrownGhost(BROWN_GHOST, level))), BrownGhost::createAttributes, event);
        DARK_BLUE_GHOST = registerLivingWV("dark_blue_ghost", EntityType.Builder.of(DarkBlueGhost::new, MobCategory.MONSTER).sized(0.6F, 1.95F).clientTrackingRange(8).fireImmune().setCustomClientFactory(((spawnEntity, level) -> new DarkBlueGhost(DARK_BLUE_GHOST, level))), DarkBlueGhost::createAttributes, event);
        DARK_RED_GHOST = registerLivingWV("dark_red_ghost", EntityType.Builder.of(DarkRedGhost::new, MobCategory.MONSTER).sized(0.6F, 1.95F).clientTrackingRange(8).fireImmune().setCustomClientFactory(((spawnEntity, level) -> new DarkRedGhost(DARK_RED_GHOST, level))), DarkRedGhost::createAttributes, event);
        PURPLE_GHOST = registerLivingWV("purple_ghost", EntityType.Builder.of(PurpleGhost::new, MobCategory.MONSTER).sized(0.6F, 1.95F).clientTrackingRange(8).fireImmune().setCustomClientFactory(((spawnEntity, level) -> new PurpleGhost(PURPLE_GHOST, level))), PurpleGhost::createAttributes, event);
        RED_GHOST = registerLivingWV("red_ghost", EntityType.Builder.of(RedGhost::new, MobCategory.MONSTER).sized(0.6F, 1.95F).clientTrackingRange(8).fireImmune().setCustomClientFactory(((spawnEntity, level) -> new RedGhost(RED_GHOST, level))), RedGhost::createAttributes, event);
        YELLOW_GHOST = registerLivingWV("yellow_ghost", EntityType.Builder.of(YellowGhost::new, MobCategory.MONSTER).sized(0.6F, 1.95F).clientTrackingRange(8).fireImmune().setCustomClientFactory(((spawnEntity, level) -> new YellowGhost(YELLOW_GHOST, level))), YellowGhost::createAttributes, event);
        DARK_GRAY_GHOST = registerLivingWV("dark_gray_ghost", EntityType.Builder.of(DarkGrayGhost::new, MobCategory.MONSTER).sized(0.6F, 1.95F).clientTrackingRange(8).fireImmune().setCustomClientFactory(((spawnEntity, level) -> new DarkGrayGhost(DARK_GRAY_GHOST, level))), DarkGrayGhost::createAttributes, event);
        HOSTILE_TURKEY = registerLivingWV("hostile_turkey", EntityType.Builder.of(HostileTurkeyEntity::new, MobCategory.MONSTER).sized(0.6F, 1.95F).clientTrackingRange(8).fireImmune().setCustomClientFactory(((spawnEntity, level) -> new HostileTurkeyEntity(HOSTILE_TURKEY, level))), HostileTurkeyEntity::createAttributes, event);
        CRANBERRY_SLIME = registerLivingWV("cranberry_slime", EntityType.Builder.of(CranberrySlimeEntity::new, MobCategory.MONSTER).sized(1.0F, 1.0F).clientTrackingRange(8).fireImmune().setCustomClientFactory(((spawnEntity, level) -> new CranberrySlimeEntity(CRANBERRY_SLIME, level))), CranberrySlimeEntity::createAttributes, event);
        HOSTILE_CHICKEN = registerLivingWV("hostile_chicken", EntityType.Builder.of(HostileChickenEntity::new, MobCategory.MONSTER).sized(0.6F, 1.95F).clientTrackingRange(8).fireImmune().setCustomClientFactory(((spawnEntity, level) -> new HostileChickenEntity(HOSTILE_CHICKEN, level))), HostileChickenEntity::createAttributes, event);
        HOSTILE_SHEEP = registerLivingWV("hostile_sheep", EntityType.Builder.of(HostileSheepEntity::new, MobCategory.MONSTER).sized(1.0F, 1.0F).clientTrackingRange(8).fireImmune().setCustomClientFactory(((spawnEntity, level) -> new HostileSheepEntity(HOSTILE_SHEEP, level))), HostileSheepEntity::createAttributes, event);
        HOSTILE_PIG = registerLivingWV("hostile_pig", EntityType.Builder.of(HostilePigEntity::new, MobCategory.MONSTER).sized(1.0F, 1.0F).clientTrackingRange(8).fireImmune().setCustomClientFactory(((spawnEntity, level) -> new HostilePigEntity(HOSTILE_PIG, level))), HostilePigEntity::createAttributes, event);
        HATURKIN = registerLivingWV("haturkin", EntityType.Builder.of(HaturkeyEntity::new, MobCategory.MONSTER).sized(1.0F, 1.0F).clientTrackingRange(16).fireImmune().setCustomClientFactory(((spawnEntity, level) -> new HaturkeyEntity(HATURKIN, level))), HaturkeyEntity::createAttributes, event);
        VAULT_RANG = registerWV("rang", EntityType.Builder.<VaultRangEntity>of(VaultRangEntity::new, MobCategory.MISC)
                .sized(0.4F, 0.4F)
                .clientTrackingRange(4)
                .updateInterval(10) // update interval
                .setCustomClientFactory((spawnEntity, world) -> new VaultRangEntity(VAULT_RANG, world)), event);

        JACK_BOX = registerLivingWV("jack_box", EntityType.Builder.of(JackBoxEntity::new, MobCategory.MONSTER)
                .sized(1.0F, 1.0F)
                .clientTrackingRange(16)
                .fireImmune()
                .setCustomClientFactory(((spawnEntity, level) ->
                        new JackBoxEntity(JACK_BOX, level))), JackBoxEntity::createAttributes, event);

        THORN_CLOUD = registerWV("thorn_cloud", EntityType.Builder.of(ThornCloudEntity::new, MobCategory.MISC), event);
        IDONAS_BARRAGE_ARROW = registerWV("idonas_barrage_arrow", EntityType.Builder.<IdonasBarrageArrowEntity>of(IdonasBarrageArrowEntity::new, MobCategory.MISC)
                .sized(0.5F, 0.5F)
                .clientTrackingRange(4)
                .updateInterval(20), event);
        IDONAS_BARRAGE = registerWV("idonas_barrage", EntityType.Builder.<IdonasBarrageEntity>of(IdonasBarrageEntity::new, MobCategory.MISC)
                .sized(8.0F, 0.5F)
                .clientTrackingRange(8)
                .updateInterval(2), event);

        CUSTOM_FANGS = registerWV("custom_fangs", EntityType.Builder.<CustomFangEntity>of(CustomFangEntity::new, MobCategory.MISC).sized(1.0F, 1.0F).clientTrackingRange(16).fireImmune().setCustomClientFactory(((spawnEntity, level) -> new CustomFangEntity(CUSTOM_FANGS, level))), event);

        LOGINAR = registerLivingWV("loginar", EntityType.Builder.of(LoginarHostileAlienEntity::new, MobCategory.MONSTER).sized(1.0F, 1.0F).clientTrackingRange(16).fireImmune().setCustomClientFactory(((spawnEntity, level) -> new LoginarHostileAlienEntity(LOGINAR, level))), LoginarHostileAlienEntity::createAttributes, event);
        ASTRAL_STALKER = registerLivingWV("astral_stalker", EntityType.Builder.of(AstralStalkerEntity::new, MobCategory.MONSTER).sized(0.6F, 1.99F).clientTrackingRange(16).fireImmune().setCustomClientFactory(((spawnEntity, level) -> new AstralStalkerEntity(ASTRAL_STALKER, level))), AstralStalkerEntity::createAttributes, event);
        NEBULA_SENTINEL = registerLivingWV("nebula_sentinel", EntityType.Builder.of(NebulaSentinelEntity::new, MobCategory.MONSTER).sized(1.4F, 2.7F).clientTrackingRange(16).fireImmune().setCustomClientFactory(((spawnEntity, level) -> new NebulaSentinelEntity(NEBULA_SENTINEL, level))), NebulaSentinelEntity::createAttributes, event);
        STAR_DEVOURER_ENTITY = registerLivingWV("star_devourer", EntityType.Builder.of(StarDevourerEntity::new, MobCategory.MONSTER).sized(1.95F, 2.2F).clientTrackingRange(16).fireImmune().setCustomClientFactory(((spawnEntity, level) -> new StarDevourerEntity(STAR_DEVOURER_ENTITY, level))), StarDevourerEntity::createAttributes, event);
        SINGULARITY_CREEPER = registerLivingWV("singularity_creeper", EntityType.Builder.of(SingularityCreeperEntity::new, MobCategory.MONSTER).sized(0.6F, 1.7F).clientTrackingRange(16).fireImmune().setCustomClientFactory(((spawnEntity, level) -> new SingularityCreeperEntity(SINGULARITY_CREEPER, level))), SingularityCreeperEntity::createAttributes, event);

        CRYSTAL_VENDOR_ENTITY = registerLivingWV("crystal_vendor", EntityType.Builder.of(CrystalVendorEntity::new, MobCategory.MISC)
                .sized(0.6F, 1.95F)
                .clientTrackingRange(8)
                .setCustomClientFactory((spawnEntity, level) -> new CrystalVendorEntity(CRYSTAL_VENDOR_ENTITY, level)), CrystalVendorEntity::createAttributes, event);

        WITCHSKALL = registerLivingWV("witchskall", EntityType.Builder.of(WitchskallEntity::new, MobCategory.MONSTER)
                .sized(0.6F, 1.95F)
                .clientTrackingRange(8)
                .setCustomClientFactory((spawnEntity, level) -> new WitchskallEntity(WITCHSKALL, level)), Evoker::createAttributes, event);

        VAULT_METEOR = registerWV("vault_meteor", EntityType.Builder.<VaultMeteor>of(VaultMeteor::new, MobCategory.MISC)
                .sized(1.0F, 1.0F)
                .clientTrackingRange(16)
                .fireImmune()
                .setCustomClientFactory(((spawnEntity, level) -> new VaultMeteor(VAULT_METEOR, level))), event);

        METEOR_ARROW = registerWV("meteor_arrow", EntityType.Builder.<VaultMeteorArrow>of(VaultMeteorArrow::new, MobCategory.MISC)
                .sized(0.5F, 0.5F).clientTrackingRange(4).updateInterval(5),event);

        STORM = registerWV("storm", EntityType.Builder.<VaultMeteorStormEntity>of(VaultMeteorStormEntity::new, MobCategory.MISC)
                .sized(0.5F, 0.5F).clientTrackingRange(4).updateInterval(5), event);

        APEX_PREDATOR = registerLivingWV("apex_predator", EntityType.Builder.of(ApexPredatorEntity::new, MobCategory.MONSTER)
                .sized(2.2F, 3.9F)
                .clientTrackingRange(16)
                .updateInterval(1)
                .setCustomClientFactory((spawnEntity, level) -> new ApexPredatorEntity(APEX_PREDATOR, level)),
                Monster::createMonsterAttributes, event);
    }


    private static <T extends LivingEntity> EntityType<T> registerLiving(String name, EntityType.Builder<T> builder, Supplier<AttributeSupplier.Builder> attributes, RegistryEvent.Register<EntityType<?>> event) {
        EntityType<T> entityType = register(name, builder, event);
        if (attributes != null) {
            ATTRIBUTE_BUILDERS.put(entityType, attributes);
        }

        return entityType;
    }

    private static <T extends LivingEntity> EntityType<T> registerLivingWV(String name, EntityType.Builder<T> builder, Supplier<AttributeSupplier.Builder> attributes, RegistryEvent.Register<EntityType<?>> event) {
        EntityType<T> entityType = registerWV(name, builder, event);
        if (attributes != null) {
            ATTRIBUTE_BUILDERS.put(entityType, attributes);
        }

        return entityType;
    }

    private static <T extends Entity> EntityType<T> register(String name, EntityType.Builder<T> builder, RegistryEvent.Register<EntityType<?>> event) {
        EntityType<T> entityType = builder.build(VaultMod.sId(name));
        event.getRegistry().register((EntityType)entityType.setRegistryName(VaultMod.id(name)));
        return entityType;
    }

    private static <T extends Entity> EntityType<T> registerWV(String name, EntityType.Builder<T> builder, RegistryEvent.Register<EntityType<?>> event) {
        EntityType<T> entityType = builder.build(WoldsVaults.sId(name));
        event.getRegistry().register((EntityType)entityType.setRegistryName(WoldsVaults.id(name)));
        return entityType;
    }

    public static void registerAttributes(EntityAttributeCreationEvent event) {
        ATTRIBUTE_BUILDERS.forEach((e, b) -> {
            event.put(e, ((AttributeSupplier.Builder)b.get()).build());
        });
        ATTRIBUTE_BUILDERS.clear();
    }
}
