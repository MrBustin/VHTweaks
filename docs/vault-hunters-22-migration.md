# Vault Hunters 4 migration and in-game checklist

For the current 4.3 port, disabled features and test steps, see the [VH 4.3 migration log](vault-hunters-43-migration.md). The results below describe the earlier migration.

## Target versions

- Minecraft 1.18.2, Forge 40.3.11, Java 17.
- Vault Hunters CurseForge file **9714466**: `1.18.2-22.0.0-remastered.7209`.
- Vault Hunters API beta file **9722865**: internal mod version `6.0.0`.
- The dependency selections in `build.gradle` were supplied by the user. `mods.toml` now requires these API generations instead of accepting incompatible older releases.

This document separates the current port from the earlier **Update4 merge `be31e77`**. That merge targeted local prerelease `the_vault-1.18.2-22.0.0-remastered.7152.jar`; several APIs changed again before the current release.

## Current port: changes and checks

Every checkbox below is an **outstanding manual in-game check**, not a claim that the scenario has passed. Exercise multiplayer-sensitive actions with two players and check both client and server logs.

| Area | Changes in this port | In-game checks |
| --- | --- | --- |
| Potent Elixir | Commented out the entire talent, its skill registration and description generation, plus all seven obsolete bottle-effect accessors. Source is retained for later restoration. | [ ] Talent is absent from the configured tree and descriptions. Remove its entries from external talent configs before upgrading. Respec affected players before migration; test old saved talent trees/builds on a copy. No automatic conversion/refund of saved Potent Elixir was added. |
| Potion drinking / Healthy Elixir | Moved the drink event from removed bottle methods to `PotionDrinking.tryDrink`, after native eligibility checks. Preserved cancellation and optional charge consumption. Healthy Elixir uses potion tier indices, with bonus multipliers 0.5 / 0.75 / 1.0 / 1.5. | [ ] Drink each tier inside/outside a vault, from supported input paths. Verify health bonus, native effects, one charge consumption and cooldown. Empty charges, cooldown, spectator and downed states must not award the bonus. Check any other mod listening to the custom drink event against its changed data API. |
| Vault Royale vials | Replaced legacy effect/recharge selection with VH4 charges and infusions for stacks tagged `VaultRoyaleVial`. | [ ] Generated Royale vials have valid charge counts and random infusions; ordinary potions retain native behavior. Check external loot templates for old bottle item IDs/NBT. |
| Artisan Station | Replaced the deleted tab enum/container integration with VH4 action catalogue entries and focus-button rows. Added Blazing, Eccentric and Empowered Fundamental foci. Reduced row spacing to fit. Retained 21 legacy inventory slots for stash migration. | [ ] All three buttons appear, show correct costs/tooltips, accept the right focus, consume ingredients once and apply the expected gear change. Check every other focus row, shift-click, full inventory, reopening and client/server sync. Load an old station containing items in its custom slots and recover them through the stash. |
| Corruption / Gear Sealer | Adjusts VH4's native add-versus-replace probability, preserving the prestige chance to turn replacements into additions. | [ ] Corrupt valid/invalid/sealed gear with prestige absent and at 0%, partial and 100% chance. Confirm native corruption costs/results and no preview RNG. |
| Crystal Workbench | Retargeted the output slot to the new anonymous class. Capacity refunds use the applied-row report and actual catalyst counts. Normal pickup and shift-click each refund once when taking the result. | [ ] Single and stacked catalysts, mixed rows, partially applied rows, multiple sizes, full inventory and repeated preview refreshes. Confirm ingredient consumption, capacity, crystal output and no extra refunds on rejected transfers. |
| Tool Station / Tooler | Registered the missing server plan/context mixins and ported client result/tooltip hooks to VH4's new apply screen. Client previews remain deterministic; server rolls prestige on application. | [ ] Apply single/multiple jewels with sufficient and insufficient capacity, with/without Tooler. Check failed rolls, double-click confirmation, shift-click, duplicate/sealed restrictions, capacity-granting geodes, and leftovers. Two players must not share application context. |
| Capes | Replaced the removed Customisation Station screen/container hooks with a Capes button on Looks and a standalone selection screen. Selection packets validate discovery on the server. | [ ] Open Looks → Capes, search/scroll, inspect requirements, select/unset a discovered cape, and return with Back/Escape. Verify preview, relog persistence and visibility to another player. Undiscovered selections must be rejected. |
| Player statistics | Ported custom stats to the new `PlayerStatEntry` list; preserved Echoing Damage and Mana Cost Reduction caps. Armor sets, Powers and thorns scaling now use sourced snapshot values, with readable source labels. Removed the deleted CombatStats screen fix. | [ ] All custom stat rows, Shift/source tooltips and caps render without errors. Equip/remove armor sets and Powers, relog and compare actual effects with displayed totals. Check thorns scaling and vault summary screens. |
| Fire Nova | Updated burst signature and etching damage-over-time share. Uses a dedicated fire-nova spell ID; ordinary recasts replace that player's burn, while extra casts retain existing effects. | [ ] Normal/repeated/etched/suppressed casts; damage ticks and numbers; simultaneous Poison Nova and two players' Fire Nova effects. |
| Fireball / Smite | Updated the Fireball projectile helper's split flag and the renamed Twin Thunder echo sound hook. | [ ] Repeated Fireball, Trinity, split etchings and PvP; normal Smite, Twin Thunder and armor-set sound variants. |
| Chain Thorns / Lucky Thorns | Captures the attacker during native thorns reflection with a scoped thread-local; centers quills on that attacker. Keeps base-target falloff and flat Quillstorm extra-target share. Removed the LuckyHitTalent workaround because VH4 handles thorns lucky hits natively. | [ ] Melee/projectile thorns, nearby/distant attackers, normal versus Quillstorm targets, pets and invulnerable mobs, lucky-hit procs and multiplayer isolation. Confirm no duplicate base reflection. |
| Blocking / Safer Spaces | Replaced the old block overwrite with focused hooks. Shieldless blocking remains available; VH4 retains half-damage blocking against bosses/elites and native shield-model effects. Safer Spaces remains a full-hit ward with its existing cooldown. | [ ] Ordinary mobs versus bosses/elites, with/without shield; knockback after half-blocks; Safer Spaces stacks/cooldown; fall/bypass/unreducible vessel damage; Stunning Block procs. |
| Haunted Braziers | Keeps the original modifier/overstack gameplay using persistent custom tile data and surviving legacy objective keys. Reads old tile NBT into the new storage. Restores modifier descriptions using VH4's hover-card renderer. | [ ] Normal and overstack activation, modifier preview/chat, target increases, loot, Wraith damage/stun, HUD and completion. Save/reload and unload/reload chunks before/after activation; compare old and fresh vaults. Normal VH4 braziers must still use hold/wave mechanics. |
| Brewing Altar | Replaced removed alchemy particle packets and easing helper with server particles and smoothstep easing; retained the 60-tick craft cooldown. | [ ] Every recipe completes once; ingredients/results, animation, colored particles, sounds and cooldown appear to nearby clients. |
| Pylon Pilferer | Moved drop-chance adjustment to `PylonBlock.shatter`; queries unlocked expertises through the new tree API. Removed the deleted upstream uber-drop hook. | [ ] Pylons drop correctly at each expertise rank and without expertise. Confirm no duplicated drops. VH4 no longer exposes the old uber-drop behavior. |
| Other retargeted hooks | Updated Shocking Hit / legacy cloud lambdas and Ballistic Bingo's seal lambda. Registered the new gear-cloud hook. | [ ] Voltaic Distance knockback, active legacy/new gear clouds, and Ballistic Bingo seal application/objective entry. |
| Previously omitted mixins | Enabled tool-forge client recipe tooltip, catalyst recycling, vault-altar ingredient scaling, chain Vein Miner handler and Gecko item renderer hooks. Restricted the chain handler replacement to Chain Vein Miner so standard Vein Miner keeps its native handler. | [ ] Tool-forge hints, catalyst recycling, altar scaling at several levels, normal/Chain Vein Miner targeting and block counts, animated tools/weapons and ordinary item rendering. |
| Startup guards | Greedy Meal skips tooltip construction while `ModConfigs.GREED_BOX` is null; native tooltip resumes once config initialization completes. Approved by the user. Added the missing barrels map initialization before `VaultStatsConfig.reset()` populates its defaults. | [ ] Fresh-profile client launch, creative search, rolled/unrolled Greedy Meal tooltip and normal meal use after loading. Confirm generated `vault_stats.json` contains barrel XP defaults, existing configured values survive loading, and vault XP summaries include barrels. |

## Temporarily disabled / deferred

- **Potent Elixir:** all implementation, registration, description generation and legacy bottle accessors are commented out at the user's request. Restore only after designing a VH4 potion-effect implementation and validating existing configs/saved talent data.
- No additional feature needed to be commented out during this pass. Obsolete hooks listed above were replaced or removed because their upstream target/API no longer exists.
- **Dedicated-server startup and gameplay:** remain manual verification tasks; the isolated server run stopped at the existing EULA setting.

## Mixin registration audit

The Update4 merge changed Java mixins but retained the first parent's JSON after a merge conflict. The following nine existing mixins were missing and are now registered:

- `client.MixinToolStationApplyTab`
- `the_vault.custom.MixinGearClouds`
- `the_vault.custom.MixinJewelApplication`
- `the_vault.custom.MixinToolForgeRecipeClient`
- `the_vault.custom.MixinToolStationContainer`
- `the_vault.custom.MixinVaultCatalystItem`
- `the_vault.custom.VaultAltarIngredientsConfigMixin`
- `the_vault.skills.MixinAbstractVeinMinerAbility`
- `vault_gecko_compat.MixinItem`

Removed stale registrations left by the merge: `client.MixinDamageParticleType`, `lucky_thorns.MixinShellQuillAbility`, `skillaltarfix.SkillAltarDataMixin`, and the old jewel-application station message/tile mixins. Also removed registrations for retired bottle accessors and workstation/stat/lucky-hit hooks superseded during this port. Added the new replacement mixins described above.

Client targets are registered in `client`, including the Powers panel, stats/talent/objective UI, Backpack model, ability labels and renderers. The audit recognizes `@Mixin (` with a space; `MixinGearAttributeEvents` is a real active mixin and must remain registered.

## Update4 merge: complete change list and regression checklist

Reviewed `git diff be31e77^1 be31e77` (28 file entries, including one rename), against first parent `947d31f`; Update4 tip was `96e71c9`. These are changes **introduced by that merge**, even where this port subsequently replaced them.

| Files (Java paths abbreviated) | Change introduced by Update4 | In-game regression check |
| --- | --- | --- |
| `build.gradle`; this migration document | Switched to local VH22 prerelease 7152 and recorded migration details / the then-current barrels-config startup failure. Both are superseded by the targets and status in this document. | [ ] Launch the packaged jar with the pinned VH4/API beta versions. |
| `NovaBurnAbility`; deleted `client/MixinDamageParticleType` | Adopted the new Nova burst API, etching shares and extra-cast behavior; retired the removed damage-particle type hook. | [ ] Fire Nova damage, recasts, etchings and fire-colored damage numbers. |
| `skills/modifications/MixinFireballAbility` | Replaced removed scheduler/projectile entry points for repeat casts, including Trinity and PvP handling. | [ ] Normal/repeated/Trinity casts and PvP targets. |
| `skills/modifications/MixinIceBoltChunkAbility` | Moved Glacial Blast's prison chance to the direct-hit roll without replacing projectile damage. | [ ] Direct hit, prison chance, missed shots, damage and etchings. |
| `chain_thorns/MixinShellQuillAbility`; deleted `lucky_thorns/MixinShellQuillAbility` | Added Quillstorm extra targets and falloff; removed duplicate normal reflection now supplied upstream. | [ ] Base/extra target damage and exactly one initial reflection. |
| `armor_effects/sound/MixinAbstractSmiteAbility` | Retargeted altered Smite sound calls. | [ ] Normal and echo/extra bolt sound behavior. |
| `custom/MixinBoosterPackItem` | Passed player context into booster outcome generation through its new roll method. | [ ] Open configured booster types with player-dependent pools; outcomes and fixed Greedy Card growth remain correct. |
| `custom/MixinGearAttributeEvents`; new `custom/MixinGearClouds` | Retargeted Shocking Hit/legacy clouds; added the active cloud chance bonus to new gear clouds; respected unreducible vessel damage in blocking. | [ ] Knockback bonus, both cloud systems and unreducible damage. |
| `items/GreedTreeResetItem` | Uses native refund API with effect refresh and synchronization. | [ ] Refund points, remove learned effects, update the UI, relog; consume one reset item. |
| `configs/CrystalTraderConfig`; `container/screen/CrystalTraderScreen` | Removed unused fields/imports referring to deleted Greed quest/challenge types. Existing trades and pools remain. | [ ] Existing trader configs load; generate, buy and refresh trades; verify prices and displayed offers. |
| `client/menu/PowerPanRegion` | Uses the new skill panel constructor. | [ ] Open Powers, pan/select/learn/refund, and inspect descriptions. |
| `the_vault/MixinTalentWidget` | Adds bonus ranks to the new rank display while preserving native tooltip/build-preview handling. | [ ] Bonus ranks from gear/powers, rank cap, tooltips and saved-build previews. |
| `the_vault/MixinToolItem` | Reads cached gear data for Treasure Affinity compatibility. | [ ] Treasure blocks respond to the correct affinity, including after gear changes. |
| `custom/MixinChestElixirTask` | Adjusted the old barrel exclusion hook to count barrels for chest elixir. Replaced again in this port because objective sources moved. | [ ] Eligible barrel/chest elixir gains, correct player/type filtering and no double progress. |
| `custom/MixinCrystalWorkbenchOutputSlot` | Adapted catalyst-capacity handling to the prerelease workbench signature. Replaced again in this port. | [ ] Catalyst size refunds on pickup/shift-click and no preview rolls. |
| `the_vault/MixinPlayerVaultStatsData` | Updated expertise reset signature while retaining spent/purchased points on refund. | [ ] Earned and purchased expertise points survive reset, including Greed tier points already awarded; no point duplication. |
| `the_vault/MixinScheduledModifiers` | Honors the new vault exclusion for temporal modifiers. | [ ] Temporal modifiers apply in eligible vaults and stay absent where excluded, including rejoining. |
| New `client/MixinToolStationApplyTab`; renamed old jewel-station tile mixin to `custom/MixinJewelApplication`; new `custom/MixinToolStationContainer`; deleted `custom/MixinVaultJewelApplicationStationMessage`; `util/ToolerPrestigeApplicationContext` | Rebuilt Tooler around the server's jewel application plan with scoped player context, deterministic client preview, capacity-only bypass and preserved capacity-granting geodes. The missing JSON registrations are repaired in this port. | [ ] Full Tooler matrix in the current-port table, plus simultaneous players and repeated station openings. |
| Deleted `skillaltarfix/SkillAltarDataMixin` | Removed the null-map template workaround for a deleted saved-build persistence class. | [ ] Save/load/apply builds, including newly created and migrated builds. |

## Validation and limits

Completed checks on 2026-11-21:

- `gradlew.bat assemble --console=plain`: **passed**, including compilation, `reobfJar` and `reobfJarJar` (45 seconds). Existing deprecation warnings remain.
- Source/JSON registration comparison: **220 active mixins = 181 common + 39 client**, zero missing, stale or duplicate registrations.
- ASM audit of current VH targets: no missing target classes, shadow/overwrite methods, selected methods or checked INVOKE/FIELD injection points. This static audit does not cover every constant, local variable or non-VH dependency; the runtime check below supplements it.
- Isolated client diagnostic: **197 target classes loaded, zero failures** (`startup5.log`). This exercises mixin transformation; it does not exercise gameplay or every class initializer. Both startup guards applied without injection errors.
- Packaged `build/libs/VHTweaks-0.23.2-all.jar` checked: every registered mixin class is present, refmap and both embedded helper dependencies are included, and diagnostic / retired Potent Elixir classes are absent.
- `git -c core.safecrlf=false diff --check`: passed.

**User confirmed the game loads after adding updated configs.** The isolated diagnostic run described below predates that confirmation. After both startup fixes, the isolated profile reaches vault-generation initialization and stops with `the_vault:classic_desert does not support version v1_80` in `ThemeEntityRegistry.mapThemesToPalettes`. The same log reports missing `config/the_vault/gen/1.0/palettes/generic/spawners`; this fresh profile does not contain the modpack's generation data. Supply the updated pack's generation configs before continuing the launch check. Generation was not disabled or substituted. Missing-resource warnings from the bare development profile also need checking with the complete pack/resource packs.

Temporary decompiled references, compile logs, ASM audit and startup diagnostics are in ignored `build/vh4-migration/`. Diagnostics are excluded from normal source sets and the distributable jar. No existing world or user run config was modified. Gameplay checkboxes remain unchecked intentionally.

The `VaultStatsConfig.reset()` barrels failure recorded against prerelease 7152 also reproduced against 7209 after the tooltip fix. This port now includes its map-initialization guard. The later null `VAULT_MAP_ICONS` error was a consequence of the aborted config initialization.

A dedicated-server launch was attempted in an isolated directory and stopped at `eula=false` before mod construction. No agreement setting was changed and no existing world was loaded. Dedicated-server startup and all gameplay scenarios above still require manual verification.

## In-game follow-up fixes

- **Capes Back button:** user reported that the button rendered but did not respond. `AbstractElementScreen.children()` only exposes its element store, excluding vanilla widgets. Replaced the manually rendered vanilla button with a labeled `NineSliceButtonElement` registered through `addElement`; it now shares the screen's layout, rendering and input routing. [ ] Retest Back after opening Capes, searching/selecting a cape, and resizing/changing GUI scale; verify return to Looks and Escape behavior.
