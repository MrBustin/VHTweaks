// VH 4.3: Protect the Villager is temporarily disabled; preserve for restoration.
// package xyz.iwolfking.woldsvaults.core.vault.challenge.protectvillager;
//
// import iskallia.vault.VaultMod;
// import iskallia.vault.block.entity.challenge.ChallengeControllerBlockEntity;
// import iskallia.vault.block.entity.challenge.ChallengeControllerBlockEntity.State;
// import iskallia.vault.block.entity.challenge.DragonPathNodeBlockEntity;
// import iskallia.vault.core.event.CommonEvents;
// import iskallia.vault.core.event.common.BlockUseEvent;
// import iskallia.vault.core.data.adapter.Adapters;
// import iskallia.vault.core.random.JavaRandom;
// import iskallia.vault.core.random.RandomSource;
// import iskallia.vault.core.vault.challenge.action.ChallengeAction;
// import iskallia.vault.core.vault.challenge.action.TileRewardChallengeAction;
// import iskallia.vault.core.vault.challenge.base.ChallengeManager;
// import iskallia.vault.core.world.storage.IZonedWorld;
// import iskallia.vault.init.ModSounds;
// import iskallia.vault.util.ServerScheduler;
// import iskallia.vault.world.data.ChallengeData;
// import net.minecraft.ChatFormatting;
// import net.minecraft.nbt.ListTag;
// import net.minecraft.nbt.Tag;
// import net.minecraft.network.chat.Component;
// import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
// import net.minecraft.network.protocol.game.ClientboundBlockUpdatePacket;
// import net.minecraft.server.level.ServerPlayer;
// import net.minecraft.world.entity.ai.attributes.AttributeInstance;
// import net.minecraft.world.entity.ai.attributes.Attributes;
// import net.minecraft.world.level.block.Rotation;
// import net.minecraft.world.level.block.entity.BlockEntity;
// import iskallia.vault.core.vault.challenge.curse.renderer.context.ChallengeRenderContext;
// import iskallia.vault.core.world.storage.BlockCuboid;
// import java.util.ArrayList;
// import java.util.List;
// import java.util.Optional;
// import java.util.UUID;
// import lombok.Generated;
// import net.minecraft.core.BlockPos;
// import net.minecraft.nbt.CompoundTag;
// import net.minecraft.network.chat.TextComponent;
// import net.minecraft.resources.ResourceKey;
// import net.minecraft.resources.ResourceLocation;
// import net.minecraft.server.level.ServerLevel;
// import net.minecraft.sounds.SoundEvents;
// import net.minecraft.sounds.SoundSource;
// import net.minecraft.world.entity.Entity;
// import net.minecraft.world.entity.EntityType;
// import xyz.iwolfking.woldsvaults.entities.ProtectVillagerEntity;
// import xyz.iwolfking.woldsvaults.WoldsVaults;
// import xyz.iwolfking.woldsvaults.init.ModBlocks;
// import xyz.iwolfking.woldsvaults.init.ModEntities;
// import xyz.iwolfking.woldsvaults.blocks.tiles.challenge.ProtectVillagerControllerProxyBlockEntity;
// import net.minecraft.world.entity.player.Player;
// import net.minecraft.world.level.Level;
// import net.minecraftforge.api.distmarker.Dist;
// import net.minecraftforge.api.distmarker.OnlyIn;
// import net.minecraftforge.common.MinecraftForge;
// import net.minecraftforge.event.entity.living.LivingAttackEvent;
// import net.minecraftforge.eventbus.api.EventPriority;
// import net.minecraftforge.eventbus.api.SubscribeEvent;
//
//
//
// public class ProtectVillagerChallengeManager extends ChallengeManager {
//    public static final ResourceLocation HUD = WoldsVaults.id("textures/gui/challenge/protect_villager.png");
//
//    static {
//       Adapters.CHALLENGE_MANAGER.register(
//          "woldsvaults:protect-villager",
//          ProtectVillagerChallengeManager.class,
//          ProtectVillagerChallengeManager::new
//       );
//    }
//
//    public static void registerAdapter() {
//       // Calling this method forces the challenge-manager adapter registration on the client too.
//    }
//
//    private BlockCuboid zone;
//    private final List<String> blockedAbilities = new ArrayList<>();
//    private Phase phase;
//    private final ProtectVillagerSpawner spawner = new ProtectVillagerSpawner();
//    private final List<ChallengeAction<?>> successActions = new ArrayList<>();
//    private final List<ChallengeAction<?>> failureActions = new ArrayList<>();
//    private final List<ChallengeAction<?>> scheduledSuccessActions = new ArrayList<>();
//    private final List<ChallengeAction<?>> scheduledFailureActions = new ArrayList<>();
//    private final List<ChallengeAction<?>> rewardChoiceActions = new ArrayList<>();
//    private UUID villagerId;
//    private double villagerHealth;
//    private double villagerMaxHealth;
//    private double baseMobHealth = 100.0;
//    private final List<ChallengeAction<?>> actions = new ArrayList<>();
//    private final List<ChallengeAction<?>> scheduledActions = new ArrayList<>();
//    private final List<ChallengeAction<?>> floatingItemActions = new ArrayList<>();
//    private final java.util.Map<BlockPos, List<ChallengeAction<?>>> proxies = new java.util.LinkedHashMap<>();
//    private final java.util.Map<String, List<ChallengeAction<?>>> rewardOptions = new java.util.LinkedHashMap<>();
//    private int proxyTicker;
//    private boolean activatingGroundRewards;
//
//    private final ProtectVillagerAnimation animation = new ProtectVillagerAnimation();
//
//    public ProtectVillagerChallengeManager() {
//       this.phase = Phase.IDLE;
//    }
//
//    public ProtectVillagerChallengeManager(UUID uuid, ResourceKey<Level> dimension, BlockPos pos) {
//       super(uuid, dimension, pos);
//       this.phase = Phase.IDLE;
//    }
//
//    public void setMobTypes(List<EntityType<?>> types) {
//       this.spawner.setMobTypes(types);
//    }
//
//    public void setMaxWaves(int waves) {
//       this.spawner.setMaxWaves(waves);
//    }
//
//    public void setBaseMobHealth(double baseMobHealth) {
//       this.baseMobHealth = baseMobHealth;
//    }
//
//    public void addGate(BlockPos offset, Rotation rotation) {
//       this.animation.addGate(offset, rotation);
//    }
//
//    public void addSuccessActions(List<ChallengeAction<?>> actions) {
//       this.scheduledSuccessActions.addAll(actions);
//    }
//
//    public void setRewardChoiceActions(List<ChallengeAction<?>> actions) {
//       this.rewardChoiceActions.clear();
//       this.rewardChoiceActions.addAll(actions);
//    }
//
//    public void addFailureActions(List<ChallengeAction<?>> actions) {
//       this.scheduledFailureActions.addAll(actions);
//    }
//
//    public void setRewardActions(String category, List<ChallengeAction<?>> actions) {
//       this.rewardOptions.put(category, new ArrayList<>(actions));
//    }
//
//    public void setFloatingItemActions(List<ChallengeAction<?>> actions) {
//       this.floatingItemActions.clear();
//       this.floatingItemActions.addAll(actions);
//    }
//
//    @Override
//    public void onAttach(ServerLevel world) {
//       super.onAttach(world);
//       this.spawner.onAttach(world);
//       MinecraftForge.EVENT_BUS.register(this);
//       CommonEvents.BLOCK_USE.in(world).at(BlockUseEvent.Phase.HEAD).of(ModBlocks.PROTECT_VILLAGER_CONTROLLER_PROXY)
//          .register(this, event -> {
//             if (event.getPlayer() == null || !(world.getBlockEntity(event.getPos()) instanceof ProtectVillagerControllerProxyBlockEntity proxy)) return;
//             this.onProxyClick(world, event.getPlayer(), proxy);
//          });
//       this.registerZone(world);
//       this.spawner.setPathNodes(this.findVillagerPathNodes(world));
//       ProtectVillagerEntity villager = ModEntities.PROTECT_VILLAGER.create(world);
//       if (villager != null) {
//          villager.setCustomName(new TextComponent("Dinnerbone"));
//          villager.moveTo((double)this.pos.getX() + 0.5, (double)(this.pos.getY() - 5), (double)this.pos.getZ() + 0.5, 0.0F, 0.0F);
//          AttributeInstance healthAttribute = villager.getAttribute(Attributes.MAX_HEALTH);
//
//          if(healthAttribute != null){
//             healthAttribute.setBaseValue(100.0D);
//             villager.setHealth(villager.getMaxHealth());
//          }
//
//          world.addFreshEntity(villager);
//          this.villagerId = villager.getUUID();
//          this.villagerMaxHealth = (double)villager.getMaxHealth();
//          this.villagerHealth = (double)villager.getHealth();
//          this.spawner.setTargetVillager(villager.getUUID());
//       } else {
//          VaultMod.LOGGER.warn("Failed to create villager for ProtectVillager challenge at {}", this.pos);
//          this.setPhase(Phase.FAILED);
//       }
//    }
//
//    private List<BlockPos> findVillagerPathNodes(ServerLevel world) {
//       BlockCuboid worldZone = this.zone == null ? null : this.zone.offset(this.pos);
//       BlockPos min = worldZone == null ? this.pos.offset(-32, -16, -32) : worldZone.getMin();
//       BlockPos max = worldZone == null ? this.pos.offset(32, 16, 32) : worldZone.getMax();
//       List<BlockPos> pathNodes = new ArrayList<>();
//       for (BlockPos pos : BlockPos.betweenClosed(min, max)) {
//          if (world.getBlockEntity(pos) instanceof DragonPathNodeBlockEntity) {
//             pathNodes.add(pos.immutable());
//          }
//       }
//       return pathNodes;
//    }
//
//    @Override
//    public void onDetach() {
//       super.onDetach();
//       this.spawner.onDetach();
//       CommonEvents.BLOCK_USE.release(this);
//       MinecraftForge.EVENT_BUS.unregister(this);
//    }
//
//    @SubscribeEvent(priority = EventPriority.HIGHEST)
//    public void onVillagerAttacked(LivingAttackEvent event) {
//       if (this.villagerId == null || !event.getEntityLiving().getUUID().equals(this.villagerId)) {
//          return;
//       }
//
//       if (!this.spawner.isWaveMob(event.getSource().getEntity())) {
//          event.setCanceled(true);
//       }
//    }
//
//    @Override
//    public boolean addPlayer(Player player) {
//       if (!super.addPlayer(player)) {
//          return false;
//       } else {
//          for (ChallengeAction<?> action : this.successActions) {
//             action.onAddPlayer(player);
//          }
//
//          for (ChallengeAction<?> action : this.failureActions) {
//             action.onAddPlayer(player);
//          }
//
//          return true;
//       }
//    }
//
//    @Override
//    public boolean removePlayer(Player player) {
//       if (!super.removePlayer(player)) {
//          return false;
//       } else {
//          for (ChallengeAction<?> action : this.successActions) {
//             action.onRemovePlayer(player);
//          }
//
//          for (ChallengeAction<?> action : this.failureActions) {
//             action.onRemovePlayer(player);
//          }
//
//          return true;
//       }
//    }
//
//    private void computeScheduledActions(ServerLevel world) {
//       this.computeActions(this.scheduledSuccessActions, this.successActions, world);
//       this.computeActions(this.scheduledFailureActions, this.failureActions, world);
//    }
//
//    @Override
//    public void onTick(ServerLevel world) {
//       if (!this.isDeleted()) {
//          this.refreshPlayers(world);
//          if (!this.scheduledSuccessActions.isEmpty() || !this.scheduledFailureActions.isEmpty()) {
//             this.computeScheduledActions(world);
//          }
//
//
//          if (this.getBlockEntity(world.getServer()) instanceof ChallengeControllerBlockEntity<?> controller
//             && controller.getState() == State.ACTIVE
//             && this.phase == Phase.IDLE
//             && !this.players.isEmpty()) {
//             this.setPhase(Phase.PROXIES);
//             this.animation.onStart(ProtectVillagerAnimation.State.CLOSE_ROOM);
//             this.spawnRewardProxies(world);
//          }
//
//          if (this.phase == Phase.IN_WAVE) {
//             if (world.getEntity(this.villagerId) instanceof ProtectVillagerEntity villager) {
//                this.villagerHealth = (double)villager.getHealth();
//                this.villagerMaxHealth = (double)villager.getMaxHealth();
//                if (!villager.isAlive()) {
//                   this.fail(world);
//                }
//             } else {
//                this.fail(world);
//             }
//
//                this.spawner.onTick(world);
//                if (this.phase == Phase.IN_WAVE && this.spawner.isWaveCleared()) {
//                   if (this.spawner.getWave() >= this.spawner.getMaxWaves()) {
//                      this.success(world);
//                      VaultMod.LOGGER.info("Success!");
//                   } else {
//                   this.setPhase(Phase.PROXIES);
//                   this.spawnContinueProxies(world);
//                }
//             }
//          }
//
//          if (this.phase == Phase.COMPLETED || this.phase == Phase.FAILED) {
//             this.finishChallenge(world);
//             if (this.animation.isCompleted()) {
//                this.setDeleted(true);
//             }
//          }
//
//          this.animation.onTick(world, this.pos);
//          super.onTick(world);
//       }
//    }
//
//    private void spawnRewardProxies(ServerLevel world) {
//       if (!this.rewardChoiceActions.isEmpty()) {
//          List<List<ChallengeAction<?>>> options = new ArrayList<>();
//          for (int i = 0; i < 4; i++) {
//             List<ChallengeAction<?>> scheduled = new ArrayList<>(this.rewardChoiceActions);
//             scheduled.addAll(this.floatingItemActions);
//             options.add(this.computeActions(scheduled, new ArrayList<>(), world));
//          }
//          // Empty labels let the renderer show the resolved rewards, as in Wild West.
//          this.spawnProxies(world, List.of("", "", "", ""), options);
//          return;
//       }
//       List<String> categories = List.of("Gilded", "Ornate", "Living", "Coin Piles");
//       this.spawnProxies(world, categories, categories.stream().map(this.rewardOptions::get).toList());
//    }
//
//    private void spawnContinueProxies(ServerLevel world) {
//       this.spawnProxies(world, List.of("Double It", "Forfeit and Loot"), List.of(List.of(), List.of()));
//    }
//
//    private void spawnProxies(ServerLevel world, List<String> labels, List<List<ChallengeAction<?>>> options) {
//       this.clearProxies(world);
//       this.proxies.clear();
//       int[][] offsets = labels.size() == 4
//          ? new int[][]{{-2, 0, -2}, {2, 0, -2}, {-2, 0, 2}, {2, 0, 2}}
//          : new int[][]{{-2, 0, 0}, {2, 0, 0}};
//       for (int i = 0; i < labels.size(); i++) {
//          BlockPos offset = new BlockPos(offsets[i][0], offsets[i][1], offsets[i][2]);
//          BlockPos proxyPos = this.pos.offset(offset);
//          List<ChallengeAction<?>> optionActions = options.get(i) == null ? new ArrayList<>() : new ArrayList<>(options.get(i));
//          if (this.rewardOptions.containsKey(labels.get(i))) {
//             optionActions.addAll(this.floatingItemActions);
//          }
//          this.proxies.put(offset, optionActions);
//          IZonedWorld.runWithBypass(world, true, () -> world.setBlock(proxyPos, ModBlocks.PROTECT_VILLAGER_CONTROLLER_PROXY.defaultBlockState(), 3));
//          if (world.getBlockEntity(proxyPos) instanceof ProtectVillagerControllerProxyBlockEntity proxy) {
//             proxy.setController(this.pos);
//             proxy.setActions(optionActions);
//             proxy.setLabel(labels.get(i));
//          }
//       }
//       this.proxyTicker = 0;
//    }
//
//    private void clearProxies(ServerLevel world) {
//       IZonedWorld.runWithBypass(world, true, () -> {
//          for (BlockPos offset : this.proxies.keySet()) {
//             BlockPos proxyPos = this.pos.offset(offset);
//             world.destroyBlock(proxyPos, false);
//             forceBlockSync(world, proxyPos);
//          }
//       });
//    }
//
//    public void onProxyClick(ServerLevel world, Player player, ProtectVillagerControllerProxyBlockEntity proxy) {
//       if (this.phase != Phase.PROXIES) return;
//       String label = proxy.getLabel();
//       this.clearProxies(world);
//       this.proxies.clear();
//       if ("Forfeit and Loot".equals(label)) {
//          this.setPhase(Phase.FORFEITED);
//          this.success(world);
//          return;
//       }
//       if ("Double It".equals(label)) {
//          this.actions.addAll(new ArrayList<>(this.actions));
//       } else if (label.isEmpty()) {
//          // These choices were already rolled for display; selecting must not reroll them.
//          this.actions.addAll(proxy.getActions());
//       } else if (this.rewardOptions.containsKey(label)) {
//          this.scheduledActions.addAll(proxy.getActions());
//          List<ChallengeAction<?>> computedActions = this.computeActions(this.scheduledActions, new ArrayList<>(), world);
//          this.actions.addAll(computedActions);
//          this.scheduledActions.clear();
//       }
//       this.setPhase(Phase.IN_WAVE);
//       this.spawner.spawnWave(world, this.pos, baseMobHealth);
//       ServerScheduler.INSTANCE.schedule(20, () -> world.playSound(null, this.pos, ModSounds.ARENA_HORNS_SFX, SoundSource.BLOCKS, 1.0F, 1.0F));
//    }
//
//    private void fail(ServerLevel world) {
//       if (this.phase != Phase.FAILED && this.phase != Phase.COMPLETED) {
//          this.setPhase(Phase.FAILED);
//          this.animation.onStart(ProtectVillagerAnimation.State.OPEN_ROOM);
//          this.invokeFailEvent(world);
//          RandomSource random = JavaRandom.ofInternal(world.getRandom().nextLong());
//
//          for (ChallengeAction<?> action : this.failureActions) {
//             action.onActivate(world, this, random);
//          }
//       }
//    }
//
//    private void success(ServerLevel world) {
//       if (this.phase != Phase.FAILED && this.phase != Phase.COMPLETED) {
//          this.setPhase(Phase.COMPLETED);
//          this.invokeCompletionEvent(world);
//          this.animation.onStart(ProtectVillagerAnimation.State.OPEN_ROOM);
//          Entity entity = world.getEntity(this.villagerId);
//          if (entity != null) {
//             entity.discard();
//          }
//
//          RandomSource random = JavaRandom.ofInternal(world.getRandom().nextLong());
//
//          for (ChallengeAction<?> action : this.successActions) {
//             this.activateRewardAction(action, world, random);
//          }
//
//          for (ChallengeAction<?> action : this.actions) {
//             this.activateRewardAction(action, world, random);
//          }
//
//          world.playSound(null, this.pos, SoundEvents.VILLAGER_CELEBRATE, SoundSource.NEUTRAL, 1.8F, 1.0F);
//       }
//    }
//
//    private void finishChallenge(ServerLevel world) {
//       if (!this.proxies.isEmpty()) {
//          this.clearProxies(world);
//          this.proxies.clear();
//       }
//       Entity villager = this.villagerId == null ? null : world.getEntity(this.villagerId);
//       if (villager != null) {
//          villager.discard();
//       }
//       if (this.getBlockEntity(world.getServer()) instanceof ChallengeControllerBlockEntity<?> controller
//          && controller.getState() != State.DESTROYED) {
//          this.setControllerState(world, State.DESTROYED);
//       }
//       // Match Wild West: release protection while the opening animation finishes,
//       // then let the challenge lifecycle remove the manager once it is deleted.
//       this.unregisterZone(world.getServer());
//    }
//
//    private void activateRewardAction(ChallengeAction<?> action, ServerLevel world, RandomSource random) {
//       // Use VH's native actions; only ground tiles need the controller-height ceiling.
//       this.activatingGroundRewards = action instanceof TileRewardChallengeAction;
//       try {
//          action.onActivate(world, this, random);
//       } finally {
//          this.activatingGroundRewards = false;
//       }
//    }
//
//
//    @Override
//    public boolean shouldRenderObjectives() {
//       return this.phase == Phase.IDLE;
//    }
//
//    @OnlyIn(Dist.CLIENT)
//    @Override
//    public void onRender(ChallengeRenderContext context) {
//
//       int currentWave = this.spawner.getWave();
//       int maxWaves = this.spawner.getMaxWaves();
//       Component txt;
//
//       if (this.phase != Phase.IDLE ){
//          if (this.phase != Phase.FAILED && this.phase != Phase.COMPLETED) {
//             txt = new TextComponent("").withStyle(ChatFormatting.WHITE)
//                     .append(new TextComponent("Wave ").withStyle(ChatFormatting.WHITE))
//                     .append(new TextComponent((this.phase == Phase.IN_WAVE ? currentWave : currentWave + 1)
//                             + (this.phase == Phase.IN_WAVE || maxWaves <= 0 ? "" : " of " + maxWaves)).withStyle(ChatFormatting.WHITE));
//          } else if (this.phase != Phase.FAILED){
//             txt = new TextComponent("Complete").withStyle(ChatFormatting.WHITE);
//          } else {
//             txt = new TextComponent("Failed").withStyle(ChatFormatting.WHITE);
//          }
//
//          double progress = this.villagerMaxHealth <= 0.0 ? 0.0 : this.villagerHealth / this.villagerMaxHealth;
//          this.renderProgressBar(context, HUD, progress, txt);
//       }
//    }
//
//    @Generated
//    @Override
//    public BlockCuboid getZone() {
//       if (!this.activatingGroundRewards || this.zone == null || this.zone.getMaxY() <= 0) {
//          return this.zone;
//       }
//
//       int maxY = Math.min(this.zone.getMaxY(), 0);
//       int minY = Math.min(this.zone.getMinY(), maxY);
//       return BlockCuboid.of(
//          this.zone.getMinX(),
//          minY,
//          this.zone.getMinZ(),
//          this.zone.getMaxX(),
//          maxY,
//          this.zone.getMaxZ()
//       );
//    }
//
//    @Generated
//    @Override
//    public void setZone(BlockCuboid zone) {
//       this.zone = zone;
//    }
//
//    public void setBlockedAbilities(List<String> abilities) {
//       this.blockedAbilities.clear();
//       abilities.stream().map(String::trim).filter(id -> !id.isEmpty()).distinct().forEach(this.blockedAbilities::add);
//    }
//
//    public static boolean isAbilityBlocked(ServerPlayer player, String abilityId) {
//       return ChallengeData.get(player.getServer())
//          .getManagers(ProtectVillagerChallengeManager.class, player.level.dimension())
//          .stream().anyMatch(manager -> manager.blocksAbility(player, abilityId));
//    }
//
//    private boolean blocksAbility(ServerPlayer player, String abilityId) {
//       if (this.isDeleted() || this.attachedWorld != player.level || !this.blockedAbilities.contains(abilityId)
//          || this.phase == Phase.COMPLETED || this.phase == Phase.FAILED || this.phase == Phase.FORFEITED) {
//          return false;
//       }
//       // Check the server controller directly: the base isActive() selects client state
//       // on an integrated server. Never rely on cached room membership for a cast.
//       if (!(this.getBlockEntity(player.getServer()) instanceof ChallengeControllerBlockEntity<?> controller)
//          || controller.getState() != State.ACTIVE) {
//          return false;
//       }
//       BlockCuboid activeZone = this.getActiveZone();
//       return activeZone != null && activeZone.contains(player.blockPosition());
//    }
//
//    @Generated
//    public Phase getPhase() {
//       return this.phase;
//    }
//
//    @Generated
//    public void setPhase(Phase phase) {
//       this.phase = phase;
//    }
//
//    private static void forceBlockSync(ServerLevel world, BlockPos pos) {
//       BlockEntity blockEntity = world.getBlockEntity(pos);
//       for (ServerPlayer player : world.players()) {
//          player.connection.send(new ClientboundBlockUpdatePacket(world, pos));
//          if (blockEntity != null) {
//             player.connection.send(ClientboundBlockEntityDataPacket.create(blockEntity));
//          }
//       }
//    }
//
//    @Override
//    public Optional<CompoundTag> writeNbt() {
//       return super.writeNbt().map(nbt -> {
//          Adapters.BLOCK_CUBOID.writeNbt(this.zone).ifPresent(tag -> nbt.put("zone", tag));
//          Adapters.<String>ofArrayList(Adapters.UTF_8).writeNbt(this.blockedAbilities).ifPresent(tag -> nbt.put("blockedAbilities", tag));
//          Adapters.UUID.writeNbt(this.villagerId).ifPresent(tag -> nbt.put("villager", tag));
//          Adapters.DOUBLE.writeNbt(Double.valueOf(this.villagerHealth)).ifPresent(tag -> nbt.put("villagerHealth", tag));
//          Adapters.DOUBLE.writeNbt(Double.valueOf(this.villagerMaxHealth)).ifPresent(tag -> nbt.put("villagerMaxHealth", tag));
//          Adapters.DOUBLE.writeNbt(Double.valueOf(this.baseMobHealth)).ifPresent(tag -> nbt.put("baseMobHealth", tag));
//          nbt.putString("phase", this.phase.name());
//          this.writeActionsNbt(nbt, "successActions", this.successActions);
//          this.writeActionsNbt(nbt, "failureActions", this.failureActions);
//          this.writeActionsNbt(nbt, "scheduledSuccessActions", this.scheduledSuccessActions);
//          this.writeActionsNbt(nbt, "scheduledFailureActions", this.scheduledFailureActions);
//          this.writeActionsNbt(nbt, "rewardChoiceActions", this.rewardChoiceActions);
//          this.writeActionsNbt(nbt, "rewardActions", this.actions);
//          this.writeActionsNbt(nbt, "scheduledRewardActions", this.scheduledActions);
//          this.writeActionsNbt(nbt, "floatingItemActions", this.floatingItemActions);
//          this.rewardOptions.forEach((category, optionActions) -> this.writeActionsNbt(nbt, "rewardOption_" + category.replace(" ", ""), optionActions));
//          nbt.putInt("proxyTicker", this.proxyTicker);
//          this.spawner.writeNbt().ifPresent(tag -> nbt.put("spawner", tag));
//
//          ListTag gatesTag = new ListTag();
//          this.animation.getGates().forEach((offset, rotation) -> {
//             CompoundTag gateEntry = new CompoundTag();
//             Adapters.BLOCK_POS.writeNbt(offset).ifPresent(tag -> gateEntry.put("pos", tag));
//             Adapters.INT.writeNbt(rotation.ordinal()).ifPresent(tag -> gateEntry.put("rotation", tag));
//             gatesTag.add(gateEntry);
//          });
//          nbt.put("gates", gatesTag);
//
//          return (CompoundTag)nbt;
//       });
//    }
//
//    @Override
//    public void readNbt(CompoundTag nbt) {
//       super.readNbt(nbt);
//       this.zone = Adapters.BLOCK_CUBOID.readNbt(nbt.get("zone")).orElse(null);
//       this.setBlockedAbilities(Adapters.<String>ofArrayList(Adapters.UTF_8).readNbt(nbt.get("blockedAbilities")).orElseGet(ArrayList::new));
//       this.villagerId = Adapters.UUID.readNbt(nbt.get("villager")).orElse(null);
//       this.villagerHealth = Adapters.DOUBLE.readNbt(nbt.get("villagerHealth")).orElse(0.0);
//       this.villagerMaxHealth = Adapters.DOUBLE.readNbt(nbt.get("villagerMaxHealth")).orElse(0.0);
//       this.baseMobHealth = Adapters.DOUBLE.readNbt(nbt.get("baseMobHealth"))
//          .orElseGet(() -> Adapters.DOUBLE.readNbt(nbt.get("baseModHealth")).orElse(100.0));
//       if (nbt.contains("phase")) {
//          try {
//             this.phase = Phase.valueOf(nbt.getString("phase"));
//          } catch (IllegalArgumentException ignored) {
//             this.phase = Phase.IDLE;
//          }
//       }
//       this.readActionsNbt(nbt, "successActions", this.successActions);
//       this.readActionsNbt(nbt, "failureActions", this.failureActions);
//       this.readActionsNbt(nbt, "scheduledSuccessActions", this.scheduledSuccessActions);
//       this.readActionsNbt(nbt, "scheduledFailureActions", this.scheduledFailureActions);
//       this.readActionsNbt(nbt, "rewardChoiceActions", this.rewardChoiceActions);
//       this.readActionsNbt(nbt, "rewardActions", this.actions);
//       this.readActionsNbt(nbt, "scheduledRewardActions", this.scheduledActions);
//       this.readActionsNbt(nbt, "floatingItemActions", this.floatingItemActions);
//       this.rewardOptions.clear();
//       for (String category : List.of("Gilded", "Ornate", "Living", "Coin Piles")) {
//          List<ChallengeAction<?>> optionActions = new ArrayList<>();
//          this.readActionsNbt(nbt, "rewardOption_" + category.replace(" ", ""), optionActions);
//          this.rewardOptions.put(category, optionActions);
//       }
//       this.proxyTicker = nbt.getInt("proxyTicker");
//       if (nbt.contains("spawner")) {
//          this.spawner.readNbt(nbt.getCompound("spawner"));
//       }
//
//       if (nbt.contains("gates")) {
//          this.animation.getGates().clear();
//          ListTag gatesTag = nbt.getList("gates", Tag.TAG_COMPOUND);
//          for (int i = 0; i < gatesTag.size(); i++) {
//             CompoundTag gateEntry = gatesTag.getCompound(i);
//             BlockPos gatePos = Adapters.BLOCK_POS.readNbt(gateEntry.get("pos")).orElse(null);
//             int rotationOrdinal = Adapters.INT.readNbt(gateEntry.get("rotation")).orElse(0);
//             if (gatePos != null) {
//                this.animation.addGate(gatePos, Rotation.values()[Math.floorMod(rotationOrdinal, Rotation.values().length)]);
//             }
//          }
//       }
//    }
//
//    public static enum Phase {
//       IDLE,
//       STARTING,
//       PROXIES,
//       IN_WAVE,
//       FORFEITED,
//       FAILED,
//       COMPLETED;
//    }
// }
