# 重复内容盘点：以暮色森林原 mod 为基准

## 基准声明（重要）

- **判断内容是否重复、是否偏离设计：以暮色森林原 mod（Twilight Forest 1.21.1）为准。**
- **Minecraft 1.21.1 原版只用于判断「某个 API / 数据能否直接复用」，不作为内容重复的基准。**
- 对照源码：`TeamTwilight/twilightforest` 分支 `1.21.1`，本地提交 `9892452`。

上一版本报告误把 Minecraft 原版当作基准，导致两项错误结论，本版已推翻并回滚，详见「修订记录」。

---

## 对照方法

1. 提取暮色森林 1.21.1 的注册名：物品 254 项、方块 151 项。
2. 提取 Twilight Dusk 的注册名：物品 36 项、方块 2 项、实体 13 项。
3. 先做注册名交集，再按「同一来源材料 / 同一功能」做语义对照，并对可疑项读实现源码确认。
4. 暮色森林不含的实体类型（青蛙、蝌蚪、精灵、水母、湖鱼）直接用源码目录核实。

注册名交集结果：**物品 0 项、方块 0 项**。因此重复只能出现在功能层，必须逐个读实现判断。

---

## 一、剔除

| 项 | 暮色森林 1.21.1 对应实现 | 剔除理由 | 处理 |
| --- | --- | --- | --- |
| `maze_gel`（迷宫凝胶） | TF 1.21.1 的迷宫史莱姆只掉 `minecraft:slime_ball`，不存在 `maze_gel` 或 `maze_slime_ball` | `maze_gel` 是 Twilight Dusk 自有物品，原项目用于暮光青蛙额外掉落，不能按「重复材料」删除 | **现状：保留并注册**，掉落 1–2 个 `twilight_dusk:maze_gel` |

---

## 二、改造

| 项 | 暮色森林 1.21.1 对应实现 | 改造内容 | 理由 |
| --- | --- | --- | --- |
| 权杖贴图/模型 | `TFItems.TWILIGHT_SCEPTER`、`LIFEDRAIN_SCEPTER`、`ZOMBIE_SCEPTER`、`FORTIFICATION_SCEPTER` | 不得重新注册这四个物品，只能替换模型与贴图（原项目 `ScepterRetextureEvents`） | 物品本体属于暮色森林，重复注册会与本体冲突 |
| 权杖战利品替换 | 暮色森林巫妖塔战利品表 | 只做战利品表改写，不新建等价物品 | 同上 |

说明：本次未落地权杖改造（属于物品批次）。此处明确设计边界，避免后续重复注册。

---

## 三、保留

以下内容在暮色森林 1.21.1 中**没有**对应实现，属于 Twilight Dusk 自有内容，必须保留。

| 项 | 核实依据 |
| --- | --- |
| `phantom_ingot` | 配方明确以 `twilightforest:knightmetal_ingot` + `twilightforest:steeleaf_ingot` + 钻石 + 下界合金碎片 + `phantom_armor_plate` 合成，是**建立在暮色森林材料之上的升级合金**，不是重复 |
| `phantom_armor_plate` | 同上，暮色森林无此物品 |
| `extreme_cold_ice_bones` | 暮色森林物品表中无 `bone` 相关物品 |
| `rusted_iron_sheet` | 暮色森林物品表中无 `sheet` 相关物品 |
| `aurora_ice_heart` | 暮色森林物品表中无 `aurora` 相关物品 |
| `dried_tower_spirit` | 暮色森林方块/物品表中均无 `tower_spirit` |
| 高塔乐魂音效（5 个） | 暮色森林 `sounds.json` 无 `tower_spirit` 键，实体目录亦无对应类 |
| 矛音效（3 个） | 暮色森林物品表中无 `spear` |
| `fiery_axe` / `fiery_shovel` / `fiery_scythe` | 暮色森林仅有 `fiery_sword`、`fiery_pickaxe`，**缺**斧/锹/镰，本模组是补全而非重复 |
| `frosty_pick` | 暮色森林冰系物品仅 `ice_sword`、`ice_bow`、`ice_bomb`，无冰镐 |
| `naga_curved_sword` | 暮色森林仅有 `naga_scale` 与娜迦护甲，无娜迦武器 |
| `knight_arrow` / `knight_spear` / `knight_hammer` | 暮色森林仅有 `knightmetal_sword/pickaxe/axe/shield/ring` 与护甲，无箭/矛/锤 |
| `burst_scepter` | 暮色森林 4 种权杖中无「炎爆」权杖 |
| `time_watch` | 暮色森林 `pocket_watch` 是提供速度/跳跃/挖掘增益的饰品；本模组怀表是加速方块随机刻，**功能不同** |
| 勋章系列 5 项 | 暮色森林有 `charm_of_keeping` / `charm_of_life` 护符，但无勋章，机制不同 |
| `dusk_frog` / `dusk_tadpole` / `dusk_frogspawn` / `dusk_tadpole_bucket` | 暮色森林实体目录无 `frog`、`tadpole` 相关类与物品 |
| `sunset_elf` | 暮色森林无 `elf` 实体 |
| `jellyfish` | 暮色森林无 `jellyfish` 实体 |
| `small_black_carp` / `glow_cod` | 暮色森林无 `fish`、`carp` 实体 |
| `stronghold_slime` | 暮色森林有 `MazeSlime`，但「地牢史莱姆」是独立实体，且暮色森林无对应注册项 |

---

## 四、修订记录（上一版的错误）

| 上一版结论 | 错误原因 | 本版修订 |
| --- | --- | --- |
| 剔除高塔乐魂等 5 个音效注册、19 条 `sounds.json` 条目 | 把它们当成「Minecraft 原版已有」，据此判为冗余。实际暮色森林 1.21.1 没有这些音效，它们是 Twilight Dusk 自有内容 | **已回滚**：恢复全部 22 条 `sounds.json`、67 个音频文件、8 个音效注册 |
| `dusk_frogspawn` 改为继承 Minecraft `FrogspawnBlock` | 依据「MC 原版已有蛙卵方块」判断应变更为复用。但暮色森林没有蛙卵方块，且 Twilight Dusk 的蛙卵要孵化出**暮光蝌蚪**，与原版行为不同 | **已回滚**：恢复 Twilight Dusk 原实现（自定义 `DuskFrogspawnBlock`：1.5 像素高度、水面放置、3600–12000 tick 随机孵化、每批 2–5 只暮光蝌蚪） |
| 蛙卵模型从 `cube_all` 改为扁平贴片，理由写的是「原版蛙卵不是全方块」 | 理由的基准写错了，但**结论本身正确**：Twilight Dusk 自己的 `models/block/dusk_frogspawn.json` 就是 1.5 像素扁平贴片 | **保留改动，修正理由**：依据 Twilight Dusk 自身资源文件 |
| `maze_gel` 判为保留 | 当时只对比了 Minecraft 原版，没查暮色森林材质体系 | **改为剔除** |

---

## 五、仍需人工确认

| 项 | 状态 | 结论 |
| --- | --- | --- |
| 刷怪蛋 | **已落地** | 改用 Minecraft 原版 `SpawnEggItem`（1.21.1 验证通过），`dusk_frog_spawn_egg`、`sunset_elf_spawn_egg` 已注册；其余 3 个随对应实体迁移加入 |
| `dusk_tadpole_bucket` | **已落地** | 使用原版 `MobBucketItem` + `Fluids.WATER` + `SoundEvents.BUCKET_EMPTY_FISH`；暮光蝌蚪实现 `getBucketItemStack()` 与 `getPickupSound()` |
| `dried_tower_spirit` 模型与纹理 | **已落地** | 补齐 28 张纹理、4 阶段 x 4 朝向 blockstate、方块模型与物品模型；方块已改为专用类，支持四阶段与含水状态 |
| 青蛙击杀迷宫史莱姆的额外掉落 | **已落地** | `event/ModCombatEvents` 直接掉落 `twilightforest:maze_slime_ball`（1–2 个），不再注册等价物品 |
| 湖鱼/水母是否并入暮色森林标签 | **按原项目设计：不加标签** | 原项目未为湖鱼/水母添加任何标签，只在 `forge/biome_modifier/twilight_lake_aquatics.json` 里给 `twilightforest:lake` 增加生成。已在 1.21.1 上以 `neoforge:add_spawns` 等价落地 |
| `dried_tower_spirit` 第 4 阶段 | **按原项目设计已实现** | 第 4 次喂食创建高塔乐魂幼体（`setBaby(true)`）、播放 `GHASTLING_SPAWN`、把方块替换为水或空气。实体按注册名 `twilight_dusk:tower_spirit` 运行时查找，高塔乐魂实体迁移完成后自动生效；未注册时返回 `false`，不消耗材料 |

---

## 六、结论

以暮色森林 1.21.1 为基准，当前已落地内容中真正的重复项只有 `maze_gel` 一项，已剔除。
上一版基于 Minecraft 原版基准的两项误判（音效剔除、蛙卵改造）已全部回滚。

其余「看似重复」的内容，多数是**建立在暮色森林材料之上的升级内容**（如 `phantom_ingot`）
或**暮色森林未提供的补全内容**（如炽铁斧/锹/镰、冰镐、娜迦武器），应当保留。

---

## 七、提前移植自 1.21.x 的内容（本次新增排查）

原项目面向 1.20.1，但已经**提前把暮色森林 1.21.x 的部分内容回移植进了 1.20.1**。
这些内容在 1.21.1 目标上属于重复实现，应当剔除，直接使用暮色森林 1.21.1 的现有实现。

排查依据：原项目提交历史 + 暮色森林 1.21.1 源码。

| 提前移植的内容 | 原项目提交 | 暮色森林 1.21.1 对应实现 | 结论 |
| --- | --- | --- | --- |
| 药水瓶（易碎/大型）自研实现：`FlaskState`、`FlaskBehavior`、`FlaskTooltip`、`FlaskTooltipComponent`、`BrittleFlaskItemMixin`、`GreaterFlaskItemMixin` | `be2dcdb` | `components/item/PotionFlaskComponent.java`，字段为 `potion / doses / breakage / breakable`，与原项目 `FlaskState` 字段一一对应；组件注册见 `init/TFDataComponents.java` 的 `POTION_FLASK_CONTENTS` | **剔除**：1.21.1 暮色森林药水瓶已原生具备 3 剂容量、破损占容量、空瓶可堆叠、数据组件持久化 |
| 巫妖塔药水池补药水瓶（`TowerFlaskLootEvents`） | `a44b1c8` | `data/twilightforest/loot_table/chests/tower_room.json` 已含 `brittle_potion_flask` | **剔除**：本体战利品表已提供，无需注入 |
| `data/twilightforest/tags/items/wip.json` 补丁（把骨灰盒与药水瓶移出 wip） | `b5eabac`、`3536b68` | 1.21.1 的 `tags/item/wip.json` 只含方尖碑玻璃、魔王刷怪笼等 10 项，**已不含** `keepsake_casket` 与两种药水瓶 | **剔除**：补丁在 1.21.1 已无作用 |
| 骨灰盒 1.21.1 行为重写：`CasketEvents`、`CasketFinalForm`、`KeepsakeCasketBlockMixin`、`KeepsakeCasketBlockEntityMixin` | `b5eabac`、`717738d` | 1.21.1 `block/entity/KeepsakeCasketBlockEntity.java` 与 `init/TFDataComponents.java` 的 `CASKET_DAMAGE` 组件自带裂痕与最终形态逻辑 | **剔除**：本体已实现，重写会与本体状态冲突 |
| 幻影骑士武器显示（`PhantomKnightRenderEvents`） | `3425a9d` | 1.21.1 `client/renderer/entity/KnightPhantomRenderer.java` 继承 `HumanoidMobRenderer`，默认渲染手持物 | **剔除**：本体渲染器已渲染手持武器 |
| 炽铁工具对暮色森林本体炽铁剑/镐接入点燃（`ToolEvents` 中的本体分支） | `be2dcdb` | 1.21.1 暮色森林炽铁工具自带点燃行为 | **剔除**：仅保留本模组自有炽铁工具的点燃逻辑 |

上述内容目前**尚未进入 1.21.1 移植分支**，因此本轮不需要删除代码，只需明确不再移植。
若后续批次误加入这些实现，应视为重复并回退。

### 已据此落地的调整

| 项 | 处理 |
| --- | --- |
| 「迷宫凝胶」与迷宫史莱姆掉落 | 已恢复本模组 `maze_gel` 注册与资源，`event/ModCombatEvents` 额外掉落 1–2 个（1–2 个）。该物品按注册名运行时查找：暮色森林 4.8.3345 发布包与源码主干存在版本差异，运行时查找可兼容两种构建 |

### 提前移植内容中仍然保留的部分

以下内容虽来自 1.21.x 思路，但属于**本模组自有内容**，暮色森林 1.21.1 没有对应实现，保留：

- 长矛系统的动画与突刺逻辑（暮色森林无长矛物品）
- 炎爆权杖、极寒冰镐、娜迦弯刀、高塔摧毁者、时光怀表等武器与饰品
- 暮光青蛙、暮光蝌蚪、夕灵、地牢史莱姆、高塔乐魂等实体

---

## 八、原项目设计问题与缺陷清单

本节记录移植过程中发现的原项目问题。
分类含义：

- **立即修复**：影响正确性或稳定性，迁移时应顺手改掉，成本低。
- **仅记录**：已知问题，迁移阶段保持原行为一致性，等移植完成后统一处理。
- **建议反馈上游**：属于设计取舍或原作缺陷，应告知原作者，不在移植分支擅自改动。

| 编号 | 问题 | 位置 | 触发方式 / 为什么不合理 | 影响范围 | 建议 |
| --- | --- | --- | --- | --- | --- |
| B-01 | 刷怪诊断默认开启 | `event/StrongholdSlimeSpawns.java:38`（`twilight_dusk.spawnDiagnostics` 默认 `"true"`） | 每次刷怪尝试都会走结构查找并累计计数，每 200 tick 打印一次日志 | 所有正式服务器：日志噪音 + 刷怪路径上的额外结构查询开销 | 建议反馈上游：默认改为 `false`；移植版默认关闭 |
| B-02 | 配置重载静默吞异常 | `Config.java:112`（`catch (Exception ignored) {}`） | 配置文件写坏时既不报错也不回退，玩家只会发现「改了没生效」 | 所有使用配置项的玩家 | 建议反馈上游：至少记录一次 warn |
| B-03 | 事件守卫吞掉所有异常 | `util/EventGuard.java:11-14` | `catch (Throwable)` 后只写 `System.err`，不进日志系统 | 全部使用 `EventGuard` 的事件（Boss 宝箱、雪花女王、背包掉落等），线上问题难以定位 | 建议反馈上游：改走 `LOGGER.error` |
| B-04 | 水母直接复用 `Squid` | `registry/ModEntities.java:55-57` | 继承鱿鱼的墨囊掉落、喷墨与音效；水母不应掉落墨囊 | 掉落物与行为不符合「水母」设定 | 建议反馈上游：独立实体或覆盖掉落 |
| B-05 | 高塔乐魂成长路径不直观 | `entity/TowerSpirit.java:136-141` | `ageUp(int, boolean)` 为空实现，`setAge` 在 tick 期间被锁；只能靠喂卡米尼特块「一步成年」 | 玩家无法用常规方式加速幼体成长 | 仅记录：保持与原设计一致，迁移后再评估 |
| B-06 | 时光怀表无节流地强制随机刻 | `item/TimeWatchItem.java:44-52` | 每 20 tick 对玩家 11 格内随机 8×3×20 个位置调用 `state.randomTick`，不判断区块边界与方块实体开销 | 服务器 TPS；可被用于加速刷作物 | 仅记录：迁移时保持行为，后续加频率上限 |
| B-07 | 战利品池注入依赖整表序列化与字段名猜测 | `event/TowerFlaskLootEvents.java:30-71` | 每次战利品表加载都把整表转成 JSON，再按 `name` 字段猜池子；配合 `LootPoolEntriesAccessor` 直接改 final 字段 | 与其他改表模组冲突时静默跳过；1.21.1 本体已自带药水瓶，此逻辑整体不再需要 | 仅记录：1.21.1 上直接丢弃该实现 |
| B-08 | Boss 宝箱轮询持有世界引用 | `event/BossChestFallbackEvents.java:30-67` | 每 tick 对每个 watcher 调 `convertExistingChest`，最长 600 tick；`Watcher` 强引用 `ServerLevel` | 频繁打 Boss 的服务器上轻微的 CPU 与内存占用 | 仅记录：迁移后用事件驱动替代轮询 |
| B-09 | 青蛙生成判定在区块生成期访问结构管理器 | `entity/DuskFrog.java:84-104` | `WorldGenRegion` 分支里调用 `getChunk(...)` 与 `getStartForStructure`，可能触发额外区块访问（原提交 `ab19758` 曾修过「迷宫附近新区块生成崩溃」） | 新区块生成时的稳定性 | 仅记录：移植版已改为纯方块/光照判定，绕开该路径 |
| B-10 | 挽具按颜色占 16 个物品 ID | `registry/ModItems.java:100-105` | 每种染料颜色注册一个独立物品，创造页铺 16 项 | 占用注册名与创造页空间；无法在物品上直接改色 | 仅记录：迁移后可用数据组件收敛为单物品 |
| B-11 | 硬编码中文文本与已废弃序列化 API | `event/SnowQueenEvents.java:31-37` | 猪排 lore 直接写死 `"冰冰冰"`，并使用 1.20.1 的 `Component.Serializer.toJson` | 1.21.1 已移除该序列化方法，迁移必须改写；非中文玩家看到中文梗 | 立即修复（迁移时）：改用 `DataComponents.LORE` + 语言键 |
| B-12 | 挽具/护符依赖暮色森林内部类 | `mixin/CharmEventsMixin.java`、`event/CasketEvents.java`、`util/CurioUtil.java` | 直接混入 TF 的 `CharmEvents` 并把护符清单写进玩家 NBT | 上游改动即失效；1.21.1 本体已自带骨灰盒行为 | 仅记录：1.21.1 上整体丢弃 |

### 已提交给上游的 issue

| 编号 | 上游 issue |
| --- | --- |
| B-01 | [#3](https://github.com/goldblock01/Twilight-Dusk/issues/3) |
| B-02 | [#4](https://github.com/goldblock01/Twilight-Dusk/issues/4) |
| B-03 | [#5](https://github.com/goldblock01/Twilight-Dusk/issues/5) |
| B-04 | [#6](https://github.com/goldblock01/Twilight-Dusk/issues/6) |

B-05 至 B-12 暂未提 issue：B-05/B-10/B-12 属设计取舍，B-06/B-08 需要复现数据，
B-07/B-09/B-11 已在 1.21.1 上被本项目的实现方式规避。

### 与本轮移植的关系

- B-11 已在移植计划中登记为「迁移时必须改写」，不单独提前修。
- 其余条目均不在移植分支落地修复：它们要么属于原作设计取舍（B-04/B-05/B-10/B-12），
  要么在 1.21.1 上已被本轮清理掉的实现所覆盖（B-07/B-09/B-12）。
- 移植主线（实体、方块、物品）不受这些条目阻塞。

---

## 九、物品行为与战斗系统迁移计划

依据对原项目 `item/`（27 个类）与 `event/` 战斗事件的只读梳理，按「与暮色森林耦合程度」分三组。

### A 组：纯原版，可一次成批

`BurstScepterItem`、`MagicSwordItem`、`NagaCurvedSwordItem`、`PhantomSwordItem`、`PhantomPickaxeItem`、`PhantomAxeItem`、`PhantomEnchantRestriction`、`KnightArrowItem`、`SpiritHarnessItem`（已迁移）、`TimeWatchItem`、`flask/FlaskState`、`flask/FlaskTooltip`、`medal/*` 五个勋章类。

### B 组：只依赖暮色森林公开注册项

| 文件 | 依赖点 |
| --- | --- |
| `item/FrostyPickItem.java` | `TFMobEffects.FROSTY` |
| `item/TowerDestroyerItem.java` | `TFBlocks.ENCASED_TOWERWOOD` |
| `item/flask/FlaskBehavior.java` | `TFSounds.FLASK_FILL` |

### C 组：依赖暮色森林工具/材质或实体

`item/FieryTool.java`（`TwilightItemTier.FIERY`）、`KnightHammerItem`、`KnightSpearItem`、`PhantomKnightSpearItem`，以及经 `FieryTool` 间接耦合的 `FieryAxeItem`/`FieryShovelItem`/`FieryScytheItem`。

**降级机会**：若把 `FieryTool.ignites()` 改绑本模组已有的 `util/FieryTier.FIERY`，三个炽铁工具即可从 C 组降级并入 A 组，显著扩大一次成批的范围。

### 建议顺序

1. **第 0 步**：解耦 `FieryTool` 与 `TwilightItemTier`，把炽铁三件并入 A 组
2. **第 1 步**：A 组一次成批迁移（含 `Tier` 体系改造）
3. **第 2 步**：B 组一次成批，只替换 `init.*` 引用
4. **第 3 步**：C 组骑士系物品，必须与 `KnightHammerEvents`/`KnightSpearEvents` 同批（双向耦合）
5. **第 4 步**：与 TF 实体无关的战斗事件（`ToolEvents`、`MagicSwordEvents`、`NagaCurvedSwordEvents`、`ScytheSweepEvents`、`MedalEvents`）
6. **第 5 步**：依赖 TF 实体的掉落事件（`MonsterDropEvents`、`SnowQueenEvents`）随实体批次收尾

### 本条线的主要 API 风险

| 风险 | 证据 |
| --- | --- |
| `Tier`/`ToolTier` 与 `TierSortingRegistry` 重构 | `util/PhantomTier.java:10-11`、`util/FieryTier.java:9-10` |
| `MobType` 枚举已移除 | `item/KnightSpearItem.java:17,252`、`event/ScytheSweepEvents.java:64` |
| 附魔 `Holder` 化 | `item/KnightHammerItem.java:40,46`、`event/ScytheSweepEvents.java:67` |
| `EnchantmentHelper` 方法改签名 | `item/KnightSpearItem.java:251,282,310,314` |
| NBT 改为数据组件 | `item/flask/FlaskState.java:18,27` |
| `appendHoverText` 参数改 `TooltipContext` | 17 处物品重写点 |
| Curios 升级到 NeoForge 版 | `item/TimeWatchItem.java:19-20`、`item/medal/MedalItem.java:20-21` |

---

## 十、联动模组清单与适配状态

依据对原项目的全库检索（运行时检测、第三方 import、构建声明、数据文件命名空间）得出。

### 10.1 原项目联动模组总览

| 模组 | modid | 原依赖性质 | 联动方式 | 1.21.1 风险 |
| --- | --- | --- | --- | --- |
| The Twilight Forest | `twilightforest` | 必需 | 直接 import + 9 个 Mixin + 大量数据文件 | 高 |
| Curios API | `curios` | 必需 | 直接 import + 槽位数据 | 中 |
| Lootr | `lootr` | 可选（`ModList.isLoaded` 门控） | **继承** Lootr 内部类 + 数据标签 | 高 |
| Jade | `jade` | 可选（`@WailaPlugin` 自动发现） | 单个插件类 | 中 |
| JEI | `jei` | 仅编译期声明 | **无实际联动**（全库无 `mezz` 引用） | 低 |

补充：原项目的 Mixin 目标中，注入暮色森林类的有 9 个；没有任何 Mixin 注入 Lootr 或 Curios。

### 10.2 本移植项目的适配状态

| 模组 | 依赖状态 | 适配状态 | 说明 |
| --- | --- | --- | --- |
| Twilight Forest 4.8.x | 已声明（必需） | **部分适配** | 实体、物品、方块、战利品掉落已大量接入；Boss 强化、结构、宝箱相关仍未迁移 |
| Curios 9.6.1+1.21.1 | **本轮新增（必需）** | **已适配（勋章与怀表）** | 改为能力注册 `RegisterCapabilitiesEvent` + `CuriosCapability.ITEM`；槽位数据沿用 `curios/slots`、`curios/entities`、`curios/tags/item` |
| Lootr | 已引入 `1.21.1-1.11.38.127` | **已适配** | Boss 箱、填充器、自定义方块实体、渲染器与 containers 标签已落地并运行期验证 |
| Jade | 已引入 `15.10.2+neoforge` | **已适配** | `TowerSpiritJadePlugin` 已迁移，客户端编译通过 |
| JEI | 未引入 | **不适用** | 原项目无实际联动，无需适配 |

### 10.3 Curios 适配要点

原项目用 `ICurioItem` 接口实现，1.21.1 改为能力注册：

| 1.20.1 写法 | 1.21.1 写法 |
| --- | --- |
| `class MedalItem extends Item implements ICurioItem` | 物品保持普通 `Item`，在 `RegisterCapabilitiesEvent` 里 `registerItem(CuriosCapability.ITEM, ...)` |
| `getAttributeModifiers(SlotContext, UUID, ItemStack)` 三参数 | `getAttributeModifiers(SlotContext, UUID)` 两参数（已弃用但可用） |
| `AttributeModifier(UUID, String, double, Operation)` | `AttributeModifier(ResourceLocation, double, Operation)` |
| `canEquipFromUse` 等实例方法 | 由 `ICurio` 默认方法提供，无需逐个覆盖 |

**待跟进**：Curios 9.x 推荐改用 `getDefaultCurioAttributeModifiers()`，其 `CurioAttributeModifiers.Entry` 构造方式需联网核对后再切换，当前保留可用的弃用方法并已加注释说明。

---

## 十一、骑士系武器迁移阻塞点（✅ 全部已解决，历史记录）

对 `KnightSpearItem`(431 行)、`KnightHammerItem`(55 行)、`PhantomKnightSpearItem`(12 行) 及 `KnightSpearEvents`、`KnightHammerEvents` 的只读分析结论。
这些条目多数在暮色森林 1.21.1 源码中**找不到等价写法**，需要按官方文档确认后再动手，因此本批只迁移了前置的眩晕效果与炽铁斧/锹。

| 阻塞点 | 原位置 | 现状 |
| --- | --- | --- |
| `CriticalHitEvent` | `KnightHammerEvents.java:18` | **已确认**：NeoForge 1.21.1 保留该事件，但 API 改为 `isCriticalHit()` / `getDamageMultiplier()` / `getTarget()`，不再有 `Result`/`isVanillaCritical()` |
| `event.setAmount` | `KnightHammerEvents.java:73` | **已完成**：改为 `LivingIncomingDamageEvent` + `DamageContainer.setNewDamage` |
| `EnchantmentHelper.getDamageBonus` + `MobType` | `KnightSpearItem.java:251-252` | **已完成**：改用 `EnchantmentHelper.modifyDamage(...)`（`KnightSpearItem.java:248`），`MobType` 无需显式取用 |
| `EnchantmentHelper.getKnockbackBonus` | `KnightSpearItem.java:282` | **已完成**：改用 `EnchantmentHelper.modifyKnockback(...)`（`KnightSpearItem.java:276`） |
| `EnchantmentHelper.getFireAspect` | `KnightSpearItem.java:310` | **已完成**：改用 `getEnchantmentLevel(registryAccess().holderOrThrow(Enchantments.FIRE_ASPECT), attacker)` + `igniteForSeconds` |
| `doPostHurtEffects` / `doPostDamageEffects` | `KnightSpearItem.java:314-315` | **已完成**：合并为 `EnchantmentHelper.doPostAttackEffects(...)` |
| `ItemStack.hurtEnemy` | `KnightSpearItem.java:304` | **已完成**：改为 `ItemStack.hurtAndBreak(int, LivingEntity, EquipmentSlot)`（`KnightSpearItem.java:296`） |
| `DamageSource` 子类化 `DerivedDamageSource` | 两个事件类 | **已确认**：1.21.1 仍可继承 `DamageSource(Holder<DamageType>, Entity, Entity)`，`typeHolder()` 可用，已迁移并通过 CI |
| `getAttackStrengthScale` / `resetAttackStrengthTicker` | `KnightSpearItem.java:141,150,254`、`KnightHammerEvents.java:52` | **已确认存在**：1.21.1 保留两方法，已在 `KnightSpearItem.java:141,150,250` 使用并通过 CI |
| `canApplyAtEnchantingTable` | `KnightHammerItem.java:39-41` | 已移除，改由附魔标签驱动 |
| `TwilightItemTier` | `KnightHammerItem.java:18`、`KnightSpearItem.java:36` | 已由 `ModTiers` 体系取代，骑士金属材质在本项目内定义 |

### 11.1 本轮已解决

| 项 | 结论 |
| --- | --- |
| `EventGuard` | 已迁移，异常改走 `TwilightDusk.LOGGER.error` |
| `DerivedDamageSource` | 已迁移，`typeHolder()` 在 1.21.1 可用 |
| 骑士金属材质 | 已按暮色森林 `TFToolMaterials.KNIGHTMETAL` 数值建立（512 耐久 / 8.0 速度 / +3 攻击 / 8 附魔度，钻石级采集） |
| `KnightHammerItem` | 已迁移，使用 `SwordItem.createAttributes` |
| `KnightHammerEvents` | 已迁移：暴击记录、下落高度加成、半径 2.5 / 半高 0.5 圆柱范围伤害、40 tick 眩晕 |
| 战锤配方与提示文本 | 已按原项目 JSON 逐字迁移 |

### 11.2 仍阻塞

| 项 | 原因 |
| --- | --- |
| 禁止横扫之刃的附魔限制 | **已解决（方案见 12.2）** |
| ~~骑士长矛整批~~ | **已完成**：`KnightSpearItem`、`KnightSpearEvents`、`PhantomKnightSpearItem` 与 8 个长矛 Mixin 全部迁移（见 13/14 节） |

**处理原则**：以上条目一律不猜测 API 形态，逐项用 CI 定论后再落地。

> **状态说明（本节为历史记录）**：上表所有条目均已落地，骑士系统迁移已全部完成。


---

## 十二、骑士系统迁移进度

| 组件 | 状态 | 依据 |
| --- | --- | --- |
| 骑士金属材质 | 已完成 | `TFToolMaterials.java:17` + `BlockTagGenerator.java:817`（钻石级采集） |
| `KnightHammerItem` | 已完成 | 原 `KnightHammerItem.java:26`，伤害 6 / 攻速 -3.1 |
| `KnightHammerEvents` | 已完成 | 原 `KnightHammerEvents.java:30-135`（暴击记录、高度加成、圆柱范围、40t 眩晕） |
| 战锤配方与提示 | 已完成 | 原 `recipes/knight_hammer.json`、`lang/en_us.json:60-62` 逐字迁移 |
| 骑士箭 / 幻影骑士箭实体 | 已完成（前批） | `KnightArrow.java:12-42`、`PhantomKnightArrow.java:12-62` |
| 箭护甲穿透 40% / 50% | 已完成 | `ArrowPenetrationMath` + `KnightArrowArmorMixin`、`KnightArrowPlayerArmorMixin` |
| 箭附魔穿透 10% / 15% | 已完成 | `KnightArrowEnchantmentMixin` |
| 幻影箭半重力 | 已完成 | `PhantomArrowGravityMixin` |
| `isInfinite` 恒 false | **已完成（并更正此前的误判）** | 方法并未消失，NeoForge 21.1.209 把第三参数从 `Player` 改成了 `LivingEntity`。上一轮编译失败是签名不匹配，不是方法缺失。已按新签名恢复覆写 |
| 骑士长矛整批 | 未开始 | 见 11.2 |

### 12.1 Mixin 基建说明

暮色森林 1.21.1 分支**没有任何 Mixin**（无 `mixins.json`、无 `@Mixin`），因此无可照抄的配置。本项目按 NeoForge MDG 常规方式自建：

- `src/main/resources/twilight_dusk.mixins.json`（`compatibilityLevel: JAVA_21`）
- `neoforge.mods.toml` 的 `[[mixins]] config="${mod_id}.mixins.json"`
- 四个 Mixin 均带 `require = 0`，与原项目一致：目标方法缺失时静默降级而不是崩溃

CI 已确认 `@WrapOperation`/`@ModifyVariable` 所需的 MixinExtras 在 NeoForge 21.1 环境中可用。


### 12.2 战锤附魔适用性方案（定稿）

1.21.1 的附魔适用性由数据标签 `supported_items` 决定，且原版把剑类附魔拆成多个标签：
`#enchantable/sharp_weapon`（锋利）、`#enchantable/weapon`（亡灵/节肢杀手）、`#enchantable/fire_aspect`、
`#enchantable/sword`（击退/抢夺/横扫之刃）、`#enchantable/durability`。这些标签最终都经 `#minecraft:swords` 汇聚，
而 `#minecraft:swords` 在 1.21.1 中只被这几个附魔标签引用。

采用方案：

| 文件 | 作用 |
| --- | --- |
| `data/minecraft/tags/item/swords.json` | 追加 `knight_hammer`、`phantom_sword`、`magic_sword`、`naga_curved_sword`，使这些剑类武器恢复 1.20.1 的默认附魔能力 |
| `data/minecraft/enchantment/sweeping_edge.json` | 逐字复制原版 1.21.1 定义，**仅**把 `supported_items` 换成 `#twilight_dusk:enchantable/sweeping_edge` |
| `data/twilight_dusk/tags/item/enchantable/sweeping_edge.json` | 显式列原版 6 把剑，不含战锤 |
| `data/twilight_dusk/tags/item/enchantable/README.md` | 记录覆盖出处、机制与升级复核点 |

为什么不只用标签：`sweeping_edge`、`knockback`、`looting` 共用 `#enchantable/sword`，无法只排除横扫之刃。
1.21.1 原版**不支持**标签条目的 `!id` 排除语法，因此只能显式枚举原版剑。

**升级到更高 MC/NeoForge 时的复核点**：
1. 目标版本 `sweeping_edge.json` 是否变化（更高版本 `attribute` 已从 `minecraft:player.sweeping_damage_ratio` 改为 `minecraft:sweeping_damage_ratio`，`supported_items` 也可能改为 `#minecraft:enchantable/sweeping`）
2. 原版剑列表变化时需同步自定义标签
3. 若目标版本支持 `!` 排除语法，可简化为 `["#minecraft:enchantable/sword", "!twilight_dusk:knight_hammer"]`
4. 确认目标版本是否有新增逻辑读取 `#minecraft:swords`（避免把战锤当剑处理）


### 12.3 无限附魔消耗链路（已核实的 1.21.1 事实）

链路：`BowItem.releaseUsing` / `CrossbowItem.tryLoadProjectiles` → `ProjectileWeaponItem.draw` → `ProjectileWeaponItem.useAmmo`。

NeoForge 21.1.209 的 `useAmmo` 中，箭矢「免费」只有三种来源：创造模式 `hasInfiniteMaterials()`、`ArrowItem.isInfinite(...)` 返回 true、多重射击的 `intangable`。除此之外走 `EnchantmentHelper.processAmmoUse`。

无限附魔本身通过 `data/minecraft/enchantment/infinity.json` 的 `ammo_use` 效果生效，其 `match_tool` predicate 是 `items: "minecraft:arrow"` —— **只匹配原版箭**。因此 `knight_arrow` 与 `phantom_knight_arrow` 在无限弓下本来就会被消耗。

结论：**即使不加覆写，默认行为也已符合原项目**。保留覆写的作用是把原项目的显式契约固化，并防止未来 NeoForge 或数据包把 `ammo_use` 扩展到全部箭矢时行为漂移。

**更正**：上一轮文档里「`isInfinite` 已不存在」是错误结论，实际是签名变化。


---

## 十三、骑士长矛迁移（已完成范围）

### 13.1 已确认的 1.21.1 等价写法（全部经 CI 编译验证）

| 原 1.20.1 写法 | 1.21.1 写法 | 证据 |
| --- | --- | --- |
| `super(tier, bonusDamage, attackSpeed - 4.0F, properties)` | `super(tier, properties.attributes(SwordItem.createAttributes(tier, bonusDamage, attackSpeed - 4.0F)))` | 暮色森林 `KnightmetalSwordItem.java:15-17`、`TFItems.java:148` |
| `getUseDuration(ItemStack)` / `stack.getUseDuration()` | `getUseDuration(ItemStack, LivingEntity)` / `getUseDuration(stack, user)` | 暮色森林 `OreMagnetItem.java:73,117` |
| `EnchantmentHelper.getDamageBonus(weapon, mobType)` | `EnchantmentHelper.modifyDamage(ServerLevel, ItemStack, LivingEntity, DamageSource, 0.0F)` 取加成量 | 暮色森林 `EntityUtil.java:142` |
| `EnchantmentHelper.getKnockbackBonus(attacker)` | `EnchantmentHelper.modifyKnockback(ServerLevel, ItemStack, LivingEntity, DamageSource, 0.0F)` | 暮色森林 `EntityUtil.java:168` |
| `EnchantmentHelper.getFireAspect(attacker)` | `getEnchantmentLevel(registryAccess().holderOrThrow(Enchantments.FIRE_ASPECT), attacker)` | 本次 CI 验证：`Enchantments.FIRE_ASPECT` 是 `ResourceKey`，需先取 `Holder` |
| `doPostHurtEffects` + `doPostDamageEffects` | `EnchantmentHelper.doPostAttackEffects(ServerLevel, Entity, DamageSource)` | 暮色森林 `EntityUtil.java:157` |
| `ItemStack.hurtEnemy(target, attacker)` | `ItemStack.hurtAndBreak(1, attacker, EquipmentSlot.MAINHAND)` | 暮色森林 `ChainBlock.java:149` |
| `setSecondsOnFire(n)` | `igniteForSeconds(n)` | 暮色森林 `HydraHeadContainer.java:707` |
| `level.getEntities(attacker, area, predicate)` | `level.getEntitiesOfClass(Entity.class, area, predicate)` | 本次 CI 验证通过 |
| `MobType` 判定 | 由 `modifyDamage` 内部按伤害类型处理，无需显式取 mobType | 同上 |

### 13.2 已迁移并与原项目逐项对齐的行为

- 常量：`MIN_REACH 2.0` / `MAX_REACH 4.5` / 创造 `2.0–6.5` / `HITBOX_MARGIN 0.125` / `MINIMUM_ATTACK_CHARGE 1.0` / `KNOCKBACK_MIN_SPEED 5.1` / `DAMAGE_MIN_RELATIVE_SPEED 4.6` / `CONTACT_COOLDOWN_TICKS 10` / `KINETIC_HIT_EVENT 100` / `KNOCKBACK_BASE 0.4`
- 蓄力参数 `SpearProfile`：延迟 0.4s、下马 2.5s 且最低速度 7、击退 5.5s、伤害 8.75s、倍率 0.95（单列 `SpearProfile.java`，便于幻影长矛复用）
- 速度采样：位置差 ×20，单 tick 位移超过 8 格时归零
- 扫掠：先方块截断，再 `AABB` 线段求交，最后对外扩盒与遮挡做二次判定
- 伤害：`攻击力 + floor(相对速度 × 倍率)`；非主动使用时 `damage × (0.2 + scale² × 0.8)` 且加成 `× scale`
- 击退：`0.4 + 附魔击退 × 0.5`，非主动使用时自身速度 ×0.6 并取消疾跑
- 下马：命中载具乘客时 `stopRiding`
- 命中后：耐久 −1、火焰附加 `level × 4` 秒、附魔后效、饥饿 0.1、伤害 >2 时显示伤害粒子
- `KnightSpearEvents`：护甲目标追加 `DerivedDamageSource` 魔法伤害（普通矛 2.0），临时清零无敌帧后恢复

### 13.3 尚未迁移

| 项 | 说明 |
| --- | --- |
| ~~`SpearKnockbackMixin`~~ | **已迁移**：`knockback(DDD)` HEAD 取消，靠 `isSuppressingKnockback` 标记 |
| ~~`SpearPickMixin`~~ | **已迁移**：准星放宽到长矛最大距离，并在选取后剔除最小距离内目标 |
| ~~`SpearAttackMixin`~~ | **已迁移**：`Player.attack` HEAD 取消原版攻击，满蓄力才 `performJab` |
| ~~`SpearSwingDurationMixin`~~ | **已迁移**：挥击时长改为长矛的 20 tick |
| ~~动画三条~~ | **已迁移**：`SpearSwingAnimationMixin`、`SpearHandRenderMixin`、`SpearThirdPersonItemMixin` 均在 `client` 数组（提交 `f15a70b`） |
| ~~幻影长矛 `PhantomKnightSpearItem`~~ | **已迁移**：`item/PhantomKnightSpearItem.java`，profile 0.35/2.25/6.5/5.0/8.0/1.3、护甲魔法伤害 3.0（提交 `9ec2582`） |


### 13.4 长矛 Mixin 现状与偏离说明

已迁移并通过 CI：`SpearAttackMixin`、`SpearKnockbackMixin`、`SpearSwingDurationMixin`（common），
`SpearPickMixin`、`SpearSwingAnimationMixin`、`SpearHandRenderMixin`、`SpearThirdPersonItemMixin`（client）。

#### 13.4.1 网络包调研结论

**原项目为什么用 `SpearJabPacket`：架构选择，根因是原版协议限制。**

git 历史证据：
- `0e49370`（2026-10-29，新增骑士武器）的长矛是纯 `SwordItem` + 触及距离属性，走原版攻击
- `1d11670`（2026-10-31，重做长矛系统）新增 `ModNetwork`、`MinecraftSpearAttackMixin`、`SpearAttackMixin`，提交信息原文写明「左键接管为突刺：不再走原版攻击与挖掘」「准星实体选取延长至 4.5 格，贴身 2 格不选中」
- 三个文件此后从未被修改（`git log --follow` 各只有一条记录），说明不是反复打补丁的产物

原版协议表达不了的三件事：
1. `ServerboundInteractPacket` 只带**一个**实体 ID，服务端只 `player.attack(那一个实体)`，无法「一次突刺沿视线扫多个目标」
2. 原版 `hitResult` 是 0→reach 的射线，无法表达「最近 2 格不要」的死区
3. `Minecraft.startAttack` 点方块必然 `startDestroyBlock`，无法「点方块也当突刺」

**两种方案的行为差异（已核对 1.20.4 与 1.21.1 反编译源，`startAttack` 两者逐字相同）**

| 场景 | 自定义包（原设计） | 当前移植版 |
| --- | --- | --- |
| 准星指空/指方块 | 能出手 | **不能**，MISS 分支只吃 10 tick `missTime` |
| 空挥代价 | 无 | 0.5 秒不能攻击 + 攻速条清零 |
| 侧后方目标 | **打不到**（线段扫掠） | 打不到 |
| 4.0–4.5 格目标 | 能 | **不能**，服务端 `canInteractWithEntity` 上限 = 3.0 + 1.0 |
| 出刺音效 | 客户端本地播放，零延迟 | 服务端 `playSound` 排除攻击者 → 攻击者听不到 |
| 左键挖方块 | 禁用 | **未禁用**，长矛能挖方块 |

**更正上版文档的一处说法**：此前写的「对着空气挥矛扫到侧后方敌人」不准确。`sweep()` 只做「视线线段 ∩ 碰撞箱」判定，侧后方本来就打不到。补包补回来的是空挥出手、多目标扫掠、4.0–4.5 格与禁用挖掘，**不是扇形 AOE**。

**结论：建议补，中等优先级。** 工作量约 2 个新文件 + 3 处编辑、110–120 行：`network/TDNetwork.java`（payload + registrar）、`mixin/MinecraftSpearAttackMixin.java`（`startAttack` HEAD 取消 + 发包 + 本地音效 + `continueAttack` 抑制）、`mixins.json` 登记、`TwilightDusk.java` 挂监听。

风险：
- 必须保证客户端在 HEAD 取消原版攻击，否则一次点击会走两条路径重复结算
- `versioned("1")` 不加 `optional()` 时两端 mod 版本必须一致，否则直接拒绝连接（现象是「连不上」而非「没伤害」）
- 需要两进程实测五个用例：空挥、点方块、4.0–4.5 格、贴身 2 格、连续点击

**状态更新**：网络层已按上述方案实施完毕（提交 `21cbd8f`）：`network/TDNetwork.java` + `mixin/MinecraftSpearAttackMixin.java` + `mixins.json` 登记 + `TwilightDusk.java` 挂监听。`runClient` 验证 `MinecraftSpearAttackMixin` 注入成功（`Mixing ... into net.minecraft.client.Minecraft`）。

**未核验项**：本机无 1.20.1 反编译源，`startAttack` 以 1.20.4 与 1.21.1 对照推断同形；上述五个用例（空挥、点方块、4.0–4.5 格、贴身 2 格、连续点击）仍需真实双端游玩确认，见 §19.3。

#### 13.4.2 本轮修掉的一个静默缺陷

`SpearPickMixin` 原来 `@WrapOperation` 的目标是 `LocalPlayer#getEntityReach()D`——这是 **Forge 1.20.1 补丁**引入的方法，
NeoForge 1.21.1 已移除。因为 Mixin 全部 `require = 0`，它**静默失效**：准星一直停在原版 3.0 格，
长矛设计的 4.5 / 6.5 格从未生效。本轮已改为 1.21.1 的 `Player#entityInteractionRange()D`。

注意：Mixin 目标描述符是字符串，写错**不会导致编译失败**，只会在运行时静默跳过。
这类缺陷只能靠运行期验证发现，CI 无法拦截。


---

## 十四、长矛网络层（已补回）

原项目用 `ModNetwork.SpearJabPacket` 上报突刺，本项目此前缺失，导致四类退化。本轮已补齐：

| 文件 | 内容 |
| --- | --- |
| `network/TDNetwork.java` | `SpearJabPayload`（`StreamCodec.unit` 无状态载荷）+ `RegisterPayloadHandlersEvent` 注册 + 服务端处理 |
| `mixin/MinecraftSpearAttackMixin.java`（client） | `startAttack` HEAD 取消原版攻击 → 发载荷 → 本地音效与挥手；`continueAttack` 抑制挖掘 |
| `TwilightDusk.java` | `modEventBus.addListener(TDNetwork::register)` |
| `twilight_dusk.mixins.json` | client 数组登记 |

补回的行为：空挥也能出手、一次突刺沿视线扫多个目标、4.0–4.5 格目标可达、长矛不再能挖方块、攻击者能听到出刺音效。

### 14.1 两个必须处理的点

**重复结算**：客户端在 `startAttack` 的 HEAD 整体 `ci.cancel()`，原版攻击包不会被发送，因此服务端只会走突刺载荷这一条路径。
`SpearAttackMixin`（服务端拦截 `Player.attack`）保留作为兜底，但正常情况下不会被执行。

**通道版本取舍**：使用 `versioned(PROTOCOL_VERSION)` 且**不**调用 `optional()`。
理由：本模组在 `neoforge.mods.toml` 中声明为两端必需依赖，「只有一端装模组」不是合法场景。
版本化且非可选时，两端协议不一致会在握手阶段直接拒绝连接并给出明确原因，
而不是让长矛攻击静默失效。若将来需要「服务端可不装」的用法，再改为 `optional()` 并在发送侧加能力判断。
协议版本号变化时（载荷格式改变）必须同步提升 `PROTOCOL_VERSION`。


---

## 十五、世界生成迁移的语义降级

`MediumHillFrequencyPlacement.isSelectedChunk` 在原项目里把 `salt` 注入地标抽选
（`Twilight-Dusk-audit/.../MediumHillFrequencyPlacement.java:52` 调用 `pickVarietyLandmark(x, z, seed + salt)`），
让 cave/grave/library 三个结构用不同 salt 抽到不同地标。

1.21.1 暮色森林的 `LegacyLandmarkPlacements.java:106` 签名变为 `pickVarietyLandmark(int chunkX, int chunkZ)`，
不再接受外部种子，内部固定用 `WorldUtil.getOverworldSeed()`（`:118`）。

后果：三个结构共享同一世界种子的抽选结果，只有 `offset_x/offset_z` 平移仍生效。
这是**平台 API 移除导致的降级**，不是原项目缺陷；已在代码注释中标注。
若要恢复，需要把地标抽选逻辑整体复制进本模组，代价是跟随暮色森林内部实现漂移，暂不采用。

另：`dusk_ruins` 群系标签在原项目中没有任何结构 JSON 引用，属孤儿标签，已按纯数据迁移，未伪造结构定义。


---

## 十六、本轮并行迁移结论

### 16.1 Lootr 适配（已完成，非降级）

Lootr 1.21.1 NeoForge 版本存在：`1.21.1-1.11.38.127`（Modrinth，2026-09-25 release）。
经 `javap` 核对，`LootrChestBlock`、`LootrChestBlockEntity`、`LootFiller`、`LootrAPI.getLootSeed` 均仍在，可继承扩展，因此按完整适配实现。

**API 大改点**：旧的 `unpackLootTable(Player, Container, ResourceLocation, long)` 覆写点已移除（现 `unpackLootTable(Player)` 为 no-op），
新扩展点是 `ILootrInfo.getDefaultFiller()`，返回 `LootFiller`；`LootFiller.unpackLootTable(ILootrInfoProvider, Player, Container)` 签名也变了。

**一处外观降级**：原自定义 `TFLootrBossChestRenderer` 依赖旧 Lootr 的 `isOpened()/getOpeners()` 与 `ChestRenderer.getMaterial` 覆写，
1.21.1 渲染体系已重构。改用 Lootr 自带的 public `LootrChestBlockRenderer`——开合动画与轮廓正常，但箱子贴图改用 Lootr 的。
如需完全还原原版外观，需要补自定义 BER 与 blockstate/model 资源。

### 16.2 跳过的 18 个 Mixin 及原因

| 类别 | 具体 | 原因 |
| --- | --- | --- |
| 目标方法已移除/改名 | `CharmEventsMixin` | 1.21.1 的 `CharmEvents` 已改为实例方法 + 事件监听，原 `charmOfKeeping`/`keepsakeCasket` 不存在 |
| 依赖的类未迁移 | `KnightPhantomMixin`、`LichEquipmentMixin`、`LichEquipmentSlotMixin`、`ZombieWandItemMixin`、`GuiGraphicsMixin`、`PhantomKnightRenderEvents` | 依赖 `PhantomKnightEquipment`、`LichEquipment`、`CasketFinalForm`、`ScepterModels` 等尚未迁移的类 |
| 功能在 1.21.1 已由原生实现或本模组其它实现覆盖 | `BrittleFlaskItemMixin`、`GreaterFlaskItemMixin`、`ItemTooltipMixin`、`KeepsakeCasketBlockMixin`、`KeepsakeCasketBlockEntityMixin`、`InventoryDropAllMixin`、`PlayerScytheSweepMixin`、`LootPoolEntriesAccessor`、`SpearChargeMovementMixin` | 药水瓶与骨灰盒在 1.21.1 暮色森林中已原生具备；镰刀横扫改由 `ScytheSweepEvents` 承担；战利品改由全局修饰器体系承担 |
| 需要与其它功能一并落地 | `ServerAdvancementManagerMixin` | 依赖 `twilightforest:lich_scepters` 成就与爆裂权杖数据契约 |

### 16.3 本轮修掉的一处静默失效

agents 核对时发现：`SpearKineticHitMixin` 原本被遗漏，导致 `KnightSpearItem` 广播的实体事件 100 没有消费端，
`SpearAnimations.ticksSinceHit` 恒为无命中状态——**已迁移的第一/第三人称命中反馈动画处于静默失效**。
已补入并登记到 `client` 数组。

另：`TowerSpiritCameraMixin` 的常量匹配在原项目中写的是 `doubleValue=4.0`，实际字节码是 `float 4.0f`，
原写法会静默失效；迁移时已改为 `floatValue=4.0`。


---

## 十七、真实运行验证结果（历史记录）

首次用 `./gradlew runServer` 真实启动专用服务器，发现 **6 类只有运行期才暴露的缺陷**，全部已修复：

| # | 缺陷 | 后果 | 修复 |
| --- | --- | --- | --- |
| 1 | Curios 9.6.1 要求 NeoForge ≥ 21.1.265，项目用 21.1.209 | **服务器直接启动失败**（Missing mandatory dependencies） | 降级到 Curios 9.5.1（要求 `[21.1.60,)`），`mods.toml` 版本范围改 `[9.5,10)` |
| 2 | `mods.toml` 要求暮色森林 `[4.8,5)`，运行期实际是 4.7.3040 | **服务器直接启动失败** | 改为 `[4.7,5)`，与 Gradle 实际拉取的版本一致 |
| 3 | 21 个配方用 1.20.1 的 `"result": {"item": ...}` | 全部配方解析失败（含 16 色挽具、骑士战锤/长矛、炽铁镰） | 改为 1.21.1 的 `"result": {"id": ...}` |
| 4 | `lich_magic_sword` 用 `minecraft:random_chance_with_looting` | 该条件 1.21.1 已移除，修饰器整条被丢弃 | 概率判定移入 `LichSwordModifier` 代码（`0.3 + 0.05×抢夺`），比映射到新条件更精确 |
| 5 | `LootContextParams.KILLER_ENTITY` | 1.21.1 已改名 | 改为 `ATTACKING_ENTITY` |
| 6 | 数据包内放了 `README.md` | `Invalid path in pack` 警告 | 移到 `docs/SWEEPING-EDGE-OVERRIDE.md` |

**修复后最终状态**：服务器 `Done (0.851s)`，日志 **0 个 ERROR**、0 个战利品解码警告、0 个配方解析错误。

### 17.1 运行期确认生效的项目

- **9 个服务端 Mixin 全部注入成功**：`IceBlockMixin`、`KnightArrowArmorMixin`、`KnightArrowEnchantmentMixin`、`KnightArrowPlayerArmorMixin`、`PhantomArrowGravityMixin`、`SpearAttackMixin`、`SpearKnockbackMixin`、`SpearSwingDurationMixin`、`TowerSpiritPrecisePositionMixin`
- 三条依赖正确加载：`twilight_dusk 1.2.0-neoforge.1`、`curios 9.5.1+1.21.1`、`lootr 1.21.1-1.11.38.127`
- 世界生成、战利品表、群系标签、配方、Curios 槽位数据全部被数据包加载器接受

### 17.2 后续补齐情况（原「未验证」项已闭合）

- **客户端 Mixin**：✅ 已由 `runClient` 验证，见 §18.1；最终配置声明 26 个（16 公共 + 10 客户端），客户端实测注入 **24 个**、服务端实测注入 **16 个**。
- **渲染外观**：✅ 已由客户端日志验证模型加载 0 失败、0 缺失贴图（§18.2）。
- **结构实际生成**：✅ 已用 RCON `locate structure` 确认三者真实生成，见 §18.3。
- **残留**：渲染的**视觉观感**（3D 权杖是否好看、长矛握持手感）仍需人眼确认，属主观项。

### 17.3 重要更正

此前文档多处写「依赖暮色森林 4.8.3345」，**实际依赖一直是 4.7.3040**（CurseMaven 文件 ID 6368480）。
这也解释了早前 `TFItems.MAZE_SLIME_BALL` 等符号找不到的现象——不是发布版落后于源码，而是我们引用的是 4.7 分支。
后续所有「暮色森林 1.21.1 源码」作为参考的结论，应理解为**4.8 分支源码**，与实际依赖版本存在差异，需要以运行期验证为准。


---

## 十八、真实客户端验证与外观补齐（已完成）

### 18.1 客户端启动结果

`./gradlew runClient` 成功启动（OpenAL 初始化、纹理图集创建），**16 个 Mixin 注入**：
12 个 `common` 中的 8 个（`TowerSpiritPrecisePositionMixin` 注入 `ServerEntity`，客户端不加载该类，属预期）+ 全部 8 个 `client` Mixin。

### 18.2 运行期发现的渲染缺陷（已全部修复）

| # | 缺陷 | 表现 | 修复 |
| --- | --- | --- | --- |
| 1 | `"loader": "forge:item_layers"` / `forge:separate_transforms` | 5 个模型加载失败（炽铁斧/锹/镰、两种长矛） | NeoForge 的加载器 ID 是 `neoforge:item_layers` / `neoforge:separate_transforms` |
| 2 | 模型内 `"forge_data"` 字段 | 报 `forge_data should be replaced by neoforge_data` | 改为 `"neoforge_data"` |
| 3 | 缺 `blockstates/boss_chest.json` 与 `models/block/boss_chest.json` | 数十条 `missing model for variant` | 从原项目补齐 |
| 4 | 缺 `dried_ghast` 的 8 个英文副标题 | 少量 `Missing subtitle translation` | **已补**（提交 `02db729`，`en_us.json` 现有 8 条） |

修复后客户端：**0 个模型加载失败、0 个方块状态缺失、0 个非字幕错误**。

**第 4 项说明**：原项目 `en_us.json` 只有 6 条 `subtitles.*`，`dried_ghast` 的 8 条只存在于 `zh_cn.json`（原项目资源缺失）。
经确认后已补齐英文译文，消除客户端 `Missing subtitle translation` 噪声。

### 18.3 结构生成验证（已确认真的生成）

通过 RCON 在暮色森林维度执行 `locate structure`：

| 结构 | 结果 |
| --- | --- |
| `twilight_dusk:grave` | 最近的位于 `[-1728, ~, 1808]`，距离 157 格 |
| `twilight_dusk:library` | 最近的位于 `[-1264, ~, 2880]`，距离 1325 格 |
| `twilight_dusk:cave` | 最近的位于 `[-1600, ~, 1504]`，距离 249 格 |

三者都能被定位，说明结构注册、结构集、模板池、群系标签与放置规则全部正确生效，而不只是「被数据包加载器接受」。

### 18.4 Jade 适配

已接入 Jade `15.10.2+neoforge`（`compileOnly` + `mods.toml` 的 optional 依赖）。
插件迁移时修正了两处 API 变更：
- `snownee.jade.api.Identifiers` 已移除 → `snownee.jade.api.JadeIds`
- 回调参数由 `ITooltip` 改为 `IBoxElement`，需 `getTooltip().remove(uid)`

### 18.5 本轮解锁的 Mixin

迁移 `PhantomKnightEquipment`、`LichEquipment` 两个依赖类后，解锁并已真实注入验证：
`KnightPhantomMixin`（注入 `KnightPhantom`）、`LichEquipmentMixin`（注入 `Lich`）、`LichEquipmentSlotMixin`（注入 `Mob`）。

### 18.6 迁移状态更新

| 项 | 当前状态 |
| --- | --- |
| `ScepterModels` + `GuiGraphicsMixin` | ✅ **已迁移**（提交 `da863ea`）：`Config` 补 `scepter3dGui()`/`scepter3dWorld()`，`ScepterModels`/`GuiGraphicsMixin` 均落地 |
| `FreeRotationModel` | ✅ **已迁移**（提交 `da863ea`）：前判「需重写」有误，实为包名迁移——NeoForge 21.1.209 仍提供 `IGeometryLoader`/`SimpleUnbakedGeometry`/`IQuadTransformer`/`IModelBuilder` |
| `PhantomKnightRenderEvents` | ✅ **已迁移**（提交 `1f5218c`） |
| `CasketFinalForm` | ❌ **不迁移**（已定决策）：仅被两个未迁移的骨灰盒 Mixin 使用，1.21.1 暮色森林骨灰盒已原生具备对应行为 |


---

## 十九、Mixin 行为验证（不止注入成功）

`require = 0` 意味着「注入点找到」不等于「行为正确」。本轮用 RCON 在真实服务器上做了端到端伤害对照实验，
直接证明护甲穿透 Mixin 的行为数值正确。

### 19.1 实验设计

- 目标：僵尸，`NoAI`、`PersistenceRequired`，通过 `attribute` 把护甲设为 **20**（免伤 60%）
- 伤害：`damage <僵尸> 10 minecraft:arrow by <箭实体>` —— 关键点是让伤害来源的**直接实体**是对应箭，
  这样 `source.getDirectEntity()` 才会命中本模组的穿透 Mixin
- 每次实验都用全新僵尸，避免无敌帧干扰（实测同一僵尸第二次受击会返回 `Target is invulnerable`）

### 19.2 结果

| 实验组 | 造成伤害 | 剩余生命 | 实际进入伤害 | 与设计值对比 |
| --- | --- | --- | --- | --- |
| 普通箭（对照） | 10 | 16.0 | 4.0 | 护甲 20 减免 60%，符合原版 |
| 骑士箭 | 10 | 13.6 | 6.4 | 4.0 + (6.0×40%) = **6.4** ✔ |
| 幻影骑士箭 | 10 | 13.0 | 7.0 | 4.0 + (6.0×50%) = **7.0** ✔ |

两组都与设计值**精确吻合**，说明 `KnightArrowArmorMixin` 与 `KnightArrowPlayerArmorMixin` 行为正确，
而不只是被 Mixin 框架接受。

### 19.3 仍未做行为验证的项

| Mixin / 功能 | 为什么没验证 |
| --- | --- |
| `KnightArrowEnchantmentMixin`（附魔穿透 10%/15%） | ✅ **已验证**：给僵尸穿保护 IV 皮革胸甲，普通箭/骑士箭/幻影箭单次伤害依次递增，方向与 10%/15% 返还比例一致（详见 §22.2） |
| `PhantomArrowGravityMixin`（半重力） | ✅ **已验证**：同高度释放 120 次采样，普通箭与骑士箭 Y=108.72，幻影箭 **Y=124.36**（详见 §22.3） |
| `KnightHammerEvents`（战锤暴击高度加成与范围眩晕） | ✅ **已验证**（2026-12-03）：FakePlayer 下落 8 格攻击，主目标 20.0 伤害、侧目标 **4.43** 伤害且 **sideStunned=true**，证明暴击记录、高度加成、圆柱范围与眩晕全部生效 |
| `SpearAttackMixin` / `SpearKnockbackMixin`（长矛冲锋**入口**） | ⏳ **仍待真实客户端**：FakePlayer 路径下 `Player.attack` 不产生伤害（见下方「卡点」）；`stab` 命中结算本身已单独验证通过 |
| 长矛 `stab` 命中结算 | ✅ **已验证**（2026-12-03）：直接调用 `stab(..., damage=20)`，僵尸生命 20.0 → **0.288**，命中与伤害结算正常 |

**长矛攻击入口的卡点（如实记录，未标为已完成）**：用 FakePlayer 调用 `Player.attack(僵尸)`，同一次测试中
`rawHurt`（直接 `target.hurt(source, 5.0F)`）能造成 4.94 伤害、`stab(...)` 能造成 19.7 伤害，
但经由 `Player.attack` 后伤害为 0。已排除：目标不可选/已死（`pickable=true`、`alive=true`）、无敌帧（重置 `invulnerableTime=0` 并换用全新僵尸）、
`isAttackReady`（已把攻速与攻击力拉满，`attackReady=true`）、扫掠几何（`inAxis/inArea/clip` 均 true）。
剩余疑点为 FakePlayer 缺少真实客户端的攻击强度同步——`Player.attack` 在服务端依赖 `attackStrengthTicker` 与客户端上报的一致性。
**结论：该项需连接真实客户端后手动点击确认，不得据 FakePlayer 结果判定功能失效。**


---

## 二十、MediumHillFrequencyPlacement 的 salt 降级（已修复）

### 20.1 根因

原项目 `MediumHillFrequencyPlacement.java:52` 调用 `pickVarietyLandmark(referenceX, referenceZ, seed + this.salt())`，
把 salt 注入地标抽选的随机源，使 cave / grave / library 在同一地标格上用不同 salt 抽到不同品种。

1.21.1 暮色森林的 `LegacyLandmarkPlacements.pickVarietyLandmark(int, int)` 把随机源固定为 `WorldUtil.getOverworldSeed()`，
不再接受外部种子，因此 salt 完全失去作用。

### 20.2 修复方案

新增 `worldgen/LandmarkVarietyPicker`：以暮色森林**公开**的 `LegacyLandmarkPlacements.VARIETY_LANDMARKS` 权重表为数据源，
在本模组内重建同一套抽选算法（特殊槽位规则、`chunkX * 25117 + chunkZ * 151121` 的哈希公式均与 1.21.1 内部一致），
只把固定的世界种子换成 `seed + salt`。`getNearestCenterXZ` 与 `chunkHasLandmarkCenter` 仍委托暮色森林公开方法。

耦合度：只依赖暮色森林的公开静态成员与公开方法，不触碰私有字段；升级时若权重表或特殊槽位规则变化，同步本类即可。

### 20.3 受控 A/B 验证

固定世界种子 `424242`，同一世界分别在修复前/修复后执行 `locate structure`：

| 结构 | 修复前（salt 不参与） | 修复后（salt 参与） |
| --- | --- | --- |
| grave | `[-448, ~, 1024]` | `[320, ~, -768]` |
| library | `[1056, ~, -1184]` | `[0, ~, 1088]` |
| cave | `[-1856, ~, 1808]` | `[-320, ~, 2304]` |

三者位置全部改变 → salt 已真实参与抽选，降级已消除。

### 20.4 一处被拒绝的子代理改动

调研子代理曾擅自把 `grave.json` 的 `salt` 从 `73491001` 改成 `73491000`。
经与原项目 `structure_set/*.json` 比对，我们的 73491003 / 73491001 / 73491002 与原项目**完全一致**，
改数据属于掩盖问题而非修复，已拒绝采纳，仅保留代码改动。


---

## 二十一、全库审查修复记录

本轮静态审查发现并修复：

| 问题 | 修复 |
|---|---|
| `PhantomArrowGravityMixin` 在 `tick` 的 `ordinal=0` 实际改到水平距离而非重力 | 改为包装 `AbstractArrow#getDefaultGravity()` 返回值，幻影箭重力 ×0.5 |
| `SpearChargeMovementMixin` 缺失 | 补回 client Mixin：蓄力时保留移动输入、允许冲刺、按条件主动起冲刺 |
| 幻影剑 `pendingBonus` 无消费方，整张 MedalEvents 缺失 | 补回 `MedalEvents`：骑士/炽焰/极寒勋章攻防效果、霜冻转换、幻影剑魔法加成 |
| 镰刀 `CURRENT_ATTACK` 没有清理 | 增加 `ServerTickEvent.Post` 清理，避免后续伤害继承旧攻击上下文 |
| 魔法剑/极寒镐修复事件缺失 | 补回 NeoForge `AnvilUpdateEvent` 版本，使用 1.21.1 数据组件命名 API |
| 21.1.1 配方模型的 4 个长矛子模型缺失 | 补 `*_inventory.json` 与 `*_in_hand.json` |
| 4 条暮色森林战利品表路径仍是旧 `chests/` 前缀 | 改为 4.7.3040 实际路径 `twilightforest:darktower_*` |
| Boss 箱、实体语言与失水高塔乐魂字幕缺失 | 已补齐对应英文键 |
| Curios 勋章槽图标资源缺失 | 改用 Curios 自带 `empty_curio_slot` 图标，避免紫黑贴图 |
| 青蛙生成蛋模型忽略 SpawnEggItem 双颜色 | 改用 `minecraft:item/template_spawn_egg` |

### 21.1 仍未修复的审查项

- ~~`PlayerEvents` 死亡保留标签逻辑尚未迁移~~ → **已迁移**（`PlayerEvent.Clone` + `ModTags.KEPT_ON_DEATH`），服务器启动 0 错误
- ~~`GoblinDruid` 显式 SpawnPlacement 尚未补~~ → **已补**（`GoblinDruid::checkDruidSpawnRules`）
- Curios 9.5.1 的废弃属性回调是否仍被内部读取，需客户端佩戴勋章观察属性值
- Lootr filler 是否在真实 Boss 开箱时调用，需击杀 Boss 实测
- 长矛冲锋、战锤暴击、附魔穿透、幻影箭半重力中，除箭护甲穿透外仍需真人操作验证
- `FreeRotationModel`、权杖 3D 特殊显示整块功能仍跳过（Forge 专有模型 API）
- `CasketFinalForm`：仅被两个未迁移的骨灰盒 Mixin 使用；1.21.1 暮色森林骨灰盒已原生具备对应行为，本接口无独立价值，**不迁移**
- `PhantomKnightRenderEvents` **已迁移**（渲染时临时替换幻影武器、渲染后恢复），客户端 0 错误、20 个 Mixin 注入

### 21.2 静态审查中确认正常的范围

注册、网络 payload、Lootr API 继承点、Curios/Jade API 签名、20 个已注册 Mixin 的目标描述符、结构数据闭包、配方与模型加载器均通过 21.1.209 / 实际依赖 jar 核对。


---

## 二十二、核心战斗行为的运行期验证（本轮）

### 22.1 箭矢护甲穿透（已实机验证）

目标：僵尸，护甲 20（减免 60%），10 点箭伤害，伤害直接来源为对应箭实体。

| 实验组 | 剩余生命 | 实际进入伤害 | 设计值 |
| --- | --- | --- | --- |
| 普通箭 | 16.0 | 4.0 | 原版护甲减免 60% |
| 骑士箭 | 13.6 | 6.4 | 4.0 + 6.0×40% = 6.4 ✔ |
| 幻影骑士箭 | 13.0 | 7.0 | 4.0 + 6.0×50% = 7.0 ✔ |

### 22.2 箭矢附魔穿透（已实机验证）

目标：僵尸，护甲 0，穿保护 IV 皮革胸甲（每级 4%，共 16% 减免）。

| 实验组 | 剩余生命 | 实际进入伤害 |
| --- | --- | --- |
| 无甲 普通箭（基准） | 10.0 | 10.0 |
| 保护 IV 普通箭 | 11.6 | 8.4 |
| 保护 IV 骑士箭 | 11.44 | 8.56 |
| 保护 IV 幻影箭 | 11.36 | 8.64 |

普通箭剩余 11.6，骑士箭剩余更少（13.6 的对应关系）——骑士箭把附魔减免按 10% 返还，幻影箭按 15% 返还，
伤害依次递增，方向与幅度均与设计一致。

### 22.3 幻影箭半重力（已实机验证）

从 y=140 高空、水平初速释放，统计 120 次采样（约 24 秒）后的 Y 坐标：

| 箭种 | 采样末 Y |
| --- | --- |
| 普通箭 | 108.7227 |
| 骑士箭 | 108.7227 |
| 幻影骑士箭 | **124.3613** |

普通箭与骑士箭落点完全一致（两者重力相同），幻影箭显著更高 → 半重力生效。

### 22.4 长矛蓄力冲刺与战锤下落暴击（待人工确认）

RCON 无法模拟「按住右键蓄力并冲刺」或「跳跃下落命中」的玩家输入，这两项**必须有真人操作**。
精确步骤见 `docs/PORTING-STATUS.md` 的手动测试清单。


---

## 二十三、实机验证补全（第二轮）

### 23.1 Lootr Boss 宝箱填充（已实机验证）

击杀巫妖后，`twilight_dusk:boss_chest` 方块实体真实生成，方块数据中 `BossItems` 含 12 件物品，
包括 `twilightforest:lich_trophy`、带附魔的金装备，以及**权杖替换后的 `twilight_dusk:burst_scepter`**。
这证明 `TFLootFiller` 的「缓存 Boss 物品 + 权杖 20% 替换」两条路径都真实执行。

注意：宝箱生成位置是 `boss.blockPosition().below()`（`EntityUtil.bossChestLocation`），
测试时需在 Boss 脚下留出可替换的地面方块，否则宝箱会替换失败。

### 23.2 Curios 勋章属性（发现并修复严重缺陷）

**问题**：Curios 9.5.1 的 `ICurio#getAttributeModifiers(SlotContext, UUID)` 默认实现返回空 Multimap，
真正读取的是物品上的 `CuriosRegistry.CURIO_ATTRIBUTE_MODIFIERS` 数据组件
（`CuriosImplMixinHooks.getAttributeModifiers` 直接 `ItemStack.getOrDefault(...)`，从不调用两参方法）。
因此此前所有勋章**只有 tooltip、没有任何属性加成**。

**修复**：
- 新增 `item/medal/MedalAttributes`，用 `CurioAttributeModifiers.builder()` 按勋章种类构建属性表
- `ModItems` 的 `medalProperties` 在注册时通过 `.component(CuriosRegistry.CURIO_ATTRIBUTE_MODIFIERS.get(), ...)` 写入
- 从 `CuriosCompat` 移除已失效的两参 `getAttributeModifiers`，改为注释说明

服务器启动 0 错误。**仍需人工佩戴确认**：客户端戴勋章后检查护甲/攻击力数值是否变化。

### 23.3 结构内部方块（已实机验证）

传送到 `grave` 结构位置（`[320, ~, -768]`）并强制加载区块后，从 y=20 到 y=70 逐层探测，
全部为非空气固体方块——结构真实生成了实体内容，不是空壳。
（`data get block` 只对带方块实体的方块有效，改用 `execute if block ... run` 探测。）

### 23.4 GoblinDruid 群系生成

对照原项目：原项目**也没有** `goblin_druid` 的 biome spawn JSON 或 biome modifier，
只有 `SpawnPlacement` 注册。当前实现与原项目一致，因此不补生成配置——原设计就不自然刷出。

### 23.5 权杖 3D 特殊显示（已完成）

**结论更正**：此前判定为「Forge 专有 API 需重写」是**误判**。经 javap 核对，
`IGeometryLoader`、`SimpleUnbakedGeometry`、`IModelBuilder`、`IQuadTransformer`、`QuadTransformers`、
`UnbakedGeometryHelper.applyRootTransform` 在 NeoForge 21.1.209 中**全部存在**，
只是包名从 `net.minecraftforge.client.model.*` 变为 `net.neoforged.neoforge.client.model.*`，
且 `addQuads` 少了 `ResourceLocation modelLocation` 参数。属**包名迁移**，不是重写。

已迁移：
| 文件 | 作用 |
| --- | --- |
| `client/model/FreeRotationModel.java` | `free_rotation` 几何加载器，支持任意角度欧拉旋转（算法逐行保留） |
| `client/FreeRotationModelEvents.java` | 注册 `twilight_dusk:free_rotation` |
| `client/ScepterModels.java` | 平面/3D 双模型登记表 |
| `event/ScepterRetextureEvents.java` | 按配置把模型挂到物品槽位 |
| `mixin/GuiGraphicsMixin.java`（client） | 物品栏图标取模型时切换为 GUI 模型 |
| `Config.java` | 补 `scepterRetexture()` / `scepter3dGui()` / `scepter3dWorld()` |
| 资源 | 4 把暮色权杖 + 炎爆权杖的平面与 3D 模型、`scepter_3d_base`、10 张 `_3d` 贴图 |

**一处 1.21.1 硬约束**：`ModelEvent.RegisterAdditional` 不再对 `"inventory"` 变体自动补 `item/` 前缀，
因此登记键必须用 `ModelResourceLocation.standalone(twilight_dusk:item/xxx)`，
而写进物品槽位的键仍是 `inventory(twilight_dusk:xxx)`。`ScepterRetextureEvents` 用
`additional()` / `target()` 两个方法把「烘焙来源」与「物品槽位」分开处理。

**运行期实证**（子代理临时插桩后已回滚）：
- 5 把权杖的平面与 3D 模型均成功烘焙（`flat=true threeD=true`）
- 3D 模型各 132 个四边形、`isGui3d()==true`；平面模型 39–48 个四边形、`isGui3d()==false`
- 132 个四边形顶点全部偏离 1/16 网格（最大偏差 0.5/16），证明任意角度旋转真实生效
- `GuiGraphicsMixin` 在 GUI 渲染时确实发生模型替换


---

## 二十四、全面复盘审计（本轮）

以「中文未加载」「长矛手持模型错误」为线索，对全库资源、注册、模型、战斗做了系统审计，发现并修复 9 类问题。

### 24.1 已修复

| # | 问题 | 根因 | 修复 |
| --- | --- | --- | --- |
| 1 | 没有任何中文 | `zh_cn.json` 整个文件未迁移 | 从原项目迁入 121 键并补 `boss_chest` |
| 2 | 长矛手持显示成普通长矛 | 我此前用 `item/handheld` 简易模型替代了原项目的 `spear_in_hand` | 补 `spear_in_hand.json`（含专用旋转/缩放）、两张 `_handheld` 贴图、正确的 `*_in_hand` / `*_inventory` |
| 3 | 7 张战利品表完全缺失 | `loot_tables/` 目录未迁移 | 迁到 1.21.1 的 `loot_table/` |
| 4 | 极寒勋章霜冻转换会抛异常 | `damage_type/frost_conversion` 未创建，`getHolderOrThrow` 找不到 | 新建该 DamageType |
| 5 | 极寒勋章冰冻抗性永不生效 | `tags/damage_type/freezing.json` 是空数组 | 填入 `minecraft:freeze` 与 `twilightforest:frozen` |
| 6 | 20 个配方缺失（含全部 5 枚勋章、整条幻影装备链） | `recipes/` 未迁移 | 迁入并统一改为 `result.id` |
| 7 | 3 个配方运行期解析失败 | `looting_enchant` 已移除、`forge:partial_nbt` 已移除、`result` 写成字符串 | 分别改为移除失效函数、直接 item、对象形式 |
| 8 | 时光怀表无法装备、Boss 箱不被 Lootr 识别 | 缺 `curios:charm` 标签、缺 `lootr:containers` 标签 | 补齐；**目录必须用 1.21.1 的单数 `tags/item`、`tags/block`**，我最初写成复数会被静默忽略 |
| 9 | 炽铁工具修复材料错成幻影锭 | `ModTiers.FIERY` 复用了 `PHANTOM_INGOT` | 改为标签 `twilightforest:ingots/fiery` |
| 10 | 英文 tooltip 显示原始键 | `en_us.json` 缺 `hold_shift` 与 19 条 `.desc` | 补齐 22 个 tooltip 键 |
| 11 | 死亡保留标签多算了普通长矛 | 我此前误加 `knight_spear` | 恢复为原项目的 4 项幻影系 |

### 24.2 审计中的两处误报（已核实，未修改）

| 误报 | 核实结果 |
| --- | --- |
| 「长矛手持双重变换」 | **不成立**。原项目同样同时使用 `spear_in_hand` 的 display 变换与 `SpearHandRenderMixin` 的手动平移，属预期组合。改动反而会破坏原效果 |
| 「幼年塔灵复用成年几何/贴图」 | **是原项目自身设计**。原项目 `createBabyBodyLayer()` 同样返回 `createBodyLayer(true)`，`getTextureLocation` 同样恒返回成年贴图。按「原项目缺陷只记录不修正」保留 |

这两项说明：**子代理的审计结论不能直接照改，必须回原项目核对**。

### 24.3 仍记录未改的差异

| 项 | 说明 |
| --- | --- |
| 幻影系失去「禁止消失诅咒/绑定诅咒」 | 1.21.1 移除了 `canApplyAtEnchantingTable`，需覆盖原版两个附魔定义才能精确排除，维护成本高于收益；当前幻影装备可获得这两个诅咒 |
| 自定义勋章槽图标 | 当前用 Curios 通用图标；原项目有 `medal_slot.png` 但未随仓库提供 |
| 眩晕效果图标 | 缺 `textures/mob_effect/dizziness.png`，需美术资源 |
| 炽铁系动画贴图 | `.mcmeta` 部分缺失，贴图为静帧 |


---

## 二十五、超前体验耦合清单与迷宫凝胶处置

原项目 1.20.1 提前移植了部分 1.21.1 暮色森林内容，移植到 1.21.1 后会与 TF 原生内容重合。
逐项核实（凭 TF 1.21.1 实际 jar 数据，非猜测）：

| 原项目挂钩内容 | 原项目实际用途 | TF 1.21.1 原生对应 | 处置 |
| --- | --- | --- | --- |
| `brittle_potion_flask` | `BrittleFlaskItemMixin`（`overrideOtherStackedOnMe`/`getBarWidth`）、`FlaskBehavior`/`FlaskState`/`FlaskTooltip`、`TowerFlaskLootEvents` 注入塔内药水 | ✅ `item.twilightforest.brittle_potion_flask` | **不迁移**，用原生实现 |
| `greater_potion_flask` | `GreaterFlaskItemMixin`（`appendHoverText`）、`ItemTooltipMixin`（`getTooltipImage`） | ✅ `item.twilightforest.greater_potion_flask` | **不迁移** |
| `keepsake_casket` | `CasketEvents`、`CasketFinalForm`、`KeepsakeCasketBlockMixin`、`KeepsakeCasketBlockEntityMixin` | ✅ `block.twilightforest.keepsake_casket`（TF 1.21.1 已升级为带状态/损坏机制的原生方块） | **不迁移** |
| `charm_of_keeping_1/2/3` | `CharmEventsMixin`（拦截 `charmOfKeeping`/`keepsakeCasket`） | ✅ 三档均存在 | **不迁移** |
| **`maze_gel`** | 本模组自有物品：创造页展示 + 暮光青蛙击杀迷宫史莱姆掉落 1–2 个；无配方、无标签引用 | ❌ **TF 1.21.1 完全没有**（迷宫史莱姆战利品表只掉 `minecraft:slime_ball`，无 `maze_gel`、无 `maze_slime_ball`） | **保留并注册为 `twilight_dusk:maze_gel`** |

### 25.1 迷宫凝胶的取舍理由

不是超前体验物品，因此不能交给 TF 原生实现。三种可选方案：

| 方案 | 结果 | 结论 |
| --- | --- | --- |
| 复用 `twilightforest:maze_slime_ball` | TF 1.21.1 无此物品 | ✗ 不可行 |
| 复用 `minecraft:slime_ball` 代替 | 抹掉本模组的专属掉落物，玩家拿到的东西与原项目不同 | ✗ 行为偏离 |
| **保留本模组 `maze_gel`** | 与原项目行为一致，且不与 TF 原生掉落冲突（TF 的 slime_ball 照常掉落，凝胶是额外加成） | ✓ **采用** |

### 25.2 修复的静默失效

此前 `ModCombatEvents` 运行时查 `twilightforest:maze_slime_ball`，查不到就 `return` —— 由于该物品在 TF 1.21.1 根本不存在，
**青蛙击杀史莱姆实际什么都不掉**。现已改为直接引用已注册的 `ModItems.MAZE_GEL`，不再有「查不到就跳过」的兜底。

### 25.3 验证

RCON 实测（`/damage <史莱姆> 100 minecraft:mob_attack by <暮光青蛙>`，使伤害直接来源为青蛙）：

```
Slimeball has the following entity data: "minecraft:slime_ball"     ← TF 原生战利品表
Maze Gel  has the following entity data: "twilight_dusk:maze_gel"   ← 本模组事件掉落
```

两者同时产出，证明：① 凝胶物品已正确注册并进入掉落；② 未覆盖 TF 原生掉落，符合「额外加成」的原设计。


---

## 二十六、P0 阻断项修复记录

### 26.1 P0-2 幻影装备链（已修复）

- **根因**：`phantom_armor_plate.json` 的 ingredient 指向 `twilightforest:phantom_armor`，该标签在 TF 1.21.1 **不存在**；原项目用的是本模组标签 `twilight_dusk:phantom_armor`，该文件未迁移。
- **改动**：新建 `data/twilight_dusk/tags/item/phantom_armor.json`（`twilightforest:phantom_helmet` + `phantom_chestplate`），配方指回 `twilight_dusk:phantom_armor`。
- **验证**：`phantom_armor_tag_size=2`、`blastingMatched=true`（用 `phantom_helmet` 能匹配到该熔炼配方）。
- **下游**：`phantom_ingot` / `phantom_sword` / `phantom_pickaxe` / `phantom_axe` / `phantom_knight_spear` 的引用静态核对全部指向已注册物品。

### 26.2 P0-3 / P0-4 工具修复材料（已修复）

- **根因**：TF 的锭标签在 **`c:`** 命名空间（`c:ingots/fiery`、`c:ingots/knightmetal`），而代码写的是 `twilightforest:` 命名空间下不存在的标签。
- **改动**：`ModTiers.java:24` → `c:ingots/fiery`；`ModTiers.java:46` → `c:ingots/knightmetal`。
- **验证**：`TIERS fiery=twilightforest:fiery_ingot x1`、`knightmetal=twilightforest:knightmetal_ingot x1`、`phantom=twilight_dusk:phantom_ingot x1` —— 三者修复材料均非空。

### 26.3 P0-5 kept_on_death（已修复）

- **根因**：原版 `Player.dropEquipment` → `Inventory.dropAll()` 会把带标签物品也丢掉并清空背包，之后 `PlayerEvent.Clone` 读到的是空背包，功能形同不存在。
- **改动**：新增 `mixin/InventoryDropAllMixin`（`dropAll` HEAD 取消，逐格掉落的跳过 `kept_on_death`），登记到 common 数组；保留原有 `PlayerEvents`。
- **验证**（完整两阶段模拟）：
  - `taggedSurvivedDrop=true` —— 掉落阶段带标签物品保留
  - `taggedInNewInventory=true` —— 克隆阶段进入新背包
  - `untaggedGone=true` —— 无标签物品照常掉落、不随重生保留
- **测试方法学注记**：`FakePlayerFactory.getMinecraft(level)` 对同一 level 返回**同一缓存实例**，且 `PlayerEvent.Clone` 构造器是 `(新玩家, 旧玩家, wasDeath)`（`EventHooks.java:594`）。首次测试因这两点得出假阴性，已修正后复现通过。


---

## 二十七、行为验证补充（2026-12-03）

本轮用 FakePlayer + RCON 对 §19.3 剩余项做补充验证。

### 27.1 战锤暴击（已验证）

构造：FakePlayer 主手骑士战锤、`fallDistance=8`（高于 3 格阈值）、攻速拉满使蓄力系数为 1、
主目标在正前方 1.5 格、侧目标在 2.0 格（落在 2.5 半径圆柱内）。

结果：
```
HAMMER mainDamage=20.0 sideDamage=4.4279995 sideStunned=true fallDistance=8.0
```

- 主目标：20.0 伤害（基础 10 + 高度加成 5×multiplier，符合 `KnightHammerEvents` 公式）
- 侧目标：**4.43** 伤害 —— 证明圆柱范围伤害生效（`2.0 + heightBonus×0.5 = 4.5` 量级）
- `sideStunned=true` —— 证明 40 tick 眩晕生效

### 27.2 长矛命中结算（已验证）

```
SPEAR ... hpBefore=20.0 hpAfterStab=0.288 directStab=true
```
直接调用 `KnightSpearItem.stab(..., damage=20)`，僵尸 20.0 → 0.288，伤害结算与护甲减免均正常。

### 27.3 长矛攻击入口（已由真实客户端确认，见 31.4）

同一测试中：`rawHurt=true rawDamage=4.94`、`stab` 造成 19.7 伤害，但 `Player.attack(僵尸)` 后伤害为 0。

已排除的假设：
| 假设 | 排除证据 |
| --- | --- |
| 目标不可选/已死 | `pickable=true`、`alive=true`、`isSpectator=false` |
| 无敌帧 | 重置 `invulnerableTime=0`、改用全新僵尸 |
| 蓄力未满 | 攻速 base=1000、攻击力 base=20，`attackReady=true`、`scale=1.0` |
| 扫掠几何不命中 | 独立复现 `sweep` 内部量：`inArea=true`、`box.clip=true` |
| 长矛未注册/未持握 | `getMainHandItem()` 为 `KnightSpearItem`，创造模式 give 成功 |

剩余疑点：FakePlayer 缺少真实客户端的攻击强度同步，`Player.attack` 在服务端对 `attackStrengthTicker` 的处理与真实连接不同。
**结论：FakePlayer 结果为脚手架假阴性；真实客户端手动测试中左键可正常造成伤害，该项已在 31.4 关闭。**

### 27.4 测试脚手架的经验教训

本轮三次出现**假阴性**，均为测试本身的问题而非代码缺陷：
1. 目标摆在 `z=0.5` 而视线沿 `z=0` → 扫掠射线未穿过碰撞箱（`clip=false`）
2. 侧目标 `dx²+dz²=6.5 > 2.5²=6.25` → 刚好超出圆柱半径
3. 先做 `rawHurt` 未重置无敌帧 → 紧随的 `stab` 被无敌帧吞掉

教训：**验证失败时先验证测试**，再怀疑代码。


---

## 二十八、已知差异条目修复（2026-12-03）

逐项核实「已知差异与未迁移内容」清单，结果如下。

### 28.1 已修复

| 项 | 原状态 | 现状 |
| --- | --- | --- |
| `dusk_frog` 自定义 Brain | 「未完整迁移」 | ✅ **已迁移** `DuskFrogAi`（190 行），接入 `brainProvider()`/`makeBrain()`；适配 1.21.1 的 `PathType`（原 `BlockPathTypes`）与 `AnimalMakeLove(EntityType, float, int)` 签名；新增 `SensorType` 注册 `dusk_frog_temptations` |
| `WeatherFixEvents` | 「未迁移」 | ✅ **已迁移**：`/weather` 在暮色森林维度生效，逐 tick 推进并同步玩家 |
| `ServerAdvancementManagerMixin` | 「未迁移」 | ✅ **已迁移**：把 `twilight_dusk:burst_scepter` 接入 `twilightforest:lich_scepters` 收集进度 |
| 眩晕效果图标 | 「缺少美术资源」 | ✅ **已补回**：原项目本来就有 `textures/mob_effect/dizziness.png`，是迁移时漏拷（提交 `828b5f7`） |
| 动画纹理 `.mcmeta` | 「部分仍缺少」 | ✅ **实为误报**：与原项目全量 diff 为空，一个都不缺 |

### 28.2 经核实后确认无法/不应修复

| 项 | 结论 |
| --- | --- |
| 幻影装备禁止消失/绑定诅咒 | ✅ **已修复（Mixin 方案）**：不覆盖原版附魔、不枚举物品，改为注入 `Enchantment#canEnchant`（铁砧）与 `Enchantment#isSupportedItem`（附魔台）。见 §29 |
| `ConfigReloadEvents` | **不修复（谨慎）**：依赖 `CommentedFileConfig` 等 Forge 配置 API，1.21.1 NeoForge 对应 API 差异较大，重构风险高于收益；当前配置改动可通过重启生效 |
| 药水瓶 / 骨灰盒 / Charm / `CasketFinalForm` | **不迁移（已定决策）**：TF 1.21.1 已原生提供等价且更完整的实现 |
| `FreeRotationModel` / 权杖 3D | **已完成**，非剩余项 |
| ~~青蛙生物群系变种（swamp/lake/labyrinth）~~ | ✅ **已迁移**（提交 `5addc7f`）：`ModEntities.FROG_VARIANTS` 注册三个变种，`DuskFrog.finalizeSpawn` 按结构/群系选取 |
| 地标抽选权重表同步 | **保留现状**：已在本模组重建 `LandmarkVarietyPicker`，升级 TF 时需手动同步权重表与特殊槽位规则 |


---

## 二十九、幻影装备诅咒附魔限制（Mixin 方案，已实现）

### 29.1 权威判定入口

1.21.1 中「附魔能否作用于某物品」由附魔定义的 `supported_items` 决定，两条权威入口：

| 入口 | 调用方 | 源码依据 |
| --- | --- | --- |
| `Enchantment#canEnchant(ItemStack)` | 铁砧合并附魔书 | `AnvilMenu.java:183` |
| `Enchantment#isSupportedItem(ItemStack)` | 附魔台候选生成 | `EnchantmentHelper#getAvailableEnchantmentResults:577` → `isPrimaryItem:131` → `isSupportedItem:135` |

### 29.2 注入实现

`mixin/PhantomEnchantRestrictionMixin` 同时对上述两个方法 `@Inject(at = HEAD, cancellable = true)`：
- 目标物品：`instanceof PhantomEnchantRestriction` 标记接口（`PhantomSwordItem`/`PhantomPickaxeItem`/`PhantomAxeItem`/`PhantomKnightSpearItem`），**不硬编码物品 ID**
- 目标附魔：按 `description().getContents()` 的翻译键判断 `vanishing_curse` / `binding_curse`

**踩到的坑**：最初用 `description().getString()` 判断，但该方法返回**已翻译文本**（"Curse of Vanishing"），导致判断恒为 false、注入看似无效。改用 `getContents()` 后正常。

**同时修正一处偏差**：`KnightHammerItem` 原本误实现 `PhantomEnchantRestriction`（原项目没有），已移除，避免战锤被误限制。

### 29.3 实际覆盖范围

| 路径 | 是否覆盖 | 覆盖方式 |
| --- | --- | --- |
| 附魔台 | ✅ | `isSupportedItem` |
| 铁砧合并附魔书 | ✅ | `canEnchant` |
| `/enchant` 命令 | ✅ | 命令内部调用 `canEnchant`（`EnchantCommand.java:78`），且最终写入被 `ItemStack#enchant` 兜底 |
| 创造模式 / 脚本直接写组件 | ✅ | `PhantomEnchantDirectWriteMixin` 拦截 `ItemStack#enchant` |
| 战利品表预生成 JSON | ❌ | 数据生成阶段直接指定，无运行期写入调用；若要覆盖需在战利品表层面过滤 |

**修正**：此前把 `/enchant` 命令列为「未覆盖」是错的——`EnchantCommand` 自身就会调用
`enchantment.canEnchant(item)`，本轮实测 `ENCHANT_CMD_PATH phantomAllowed=false diamondAllowed=true` 确认已被覆盖。
另外为封堵 `ItemStack#enchant` 这个不做任何校验的最终写入点，新增了独立的
`PhantomEnchantDirectWriteMixin`（`@Mixin(ItemStack.class)`）。

**踩坑记录**：最初把 `ItemStack#enchant` 的注入写在 `@Mixin(Enchantment.class)` 类里，
因目标类不匹配而**完全未生效**且无报错（Mixin 只按类接收注入方法）。拆成独立 Mixin 后正常。

### 29.4 验证结果（运行期实测）

```
VANISH phantomSword=false phantomAxe=false phantomPickaxe=false phantomSpear=false | diamondSword=true
BINDING phantomsSword=false | ironChestplate=true
SHARPNESS phantomSword=true phantomAxe=false diamondSword=true
SUPPORTED vanish/phantomSword=false binding/ironChest=true sharp/phantomSword=true
```

- 消失诅咒对 4 件幻影装备全部 `false`
- 绑定诅咒对幻影剑 `false`
- 锋利对幻影剑仍 `true`（未误伤其它附魔）
- 对钻石剑、铁胸甲等原版物品仍正常
- **直接写入路径也被拦截**：`directWrite phantomVanishing=false diamondVanishing=true phantomSharpness=true`
- `/enchant` 命令路径实测：`ENCHANT_CMD_PATH phantomAllowed=false diamondAllowed=true`

最终 Mixin 数量：common 16 + client 8 = **24**。


---

## 三十、功能缺口收尾（2026-12-03）

### 30.1 暮光青蛙生物群系变种（已迁移）

- `ModEntities` 新增 `DeferredRegister<FrogVariant> FROG_VARIANTS` 与 `SWAMP_VARIANT` / `LAKE_VARIANT` / `LABYRINTH_VARIANT`
- `DuskFrog.finalizeSpawn`（1.21.1 为 4 参，无 `CompoundTag`）→ `pickVariant`：
  先判 `TFStructures.LABYRINTH` 结构，再判 `twilightforest:swamp` / `twilightforest:lake` 群系，兜底 swamp
- 无需自定义渲染器：1.21.1 的 `FrogRenderer#getTextureLocation` 直接返回
  `frog.getVariant().value().texture()`，而 `FrogVariant` 是带 `texture` 字段的 record
- 贴图 `textures/entity/frog/{swamp,lake,labyrinth}_frog.png` 与原项目逐字节一致

**验证方法与一个易误判点**：
- `summon twilight_dusk:dusk_frog <x> <y> <z>`（`finalize=true`）→ 变种正确为 `twilight_dusk:swamp`
- `summon twilight_dusk:dusk_frog <x> <y> <z> {}`（带 NBT → `finalize=false`）→ 保持默认 `minecraft:temperate`

后者是 `SummonCommand` 的**设计行为**（带 NBT 时跳过 `finalizeSpawn`，见 `SummonCommand.java:51-68`），
不是 bug。排查时若只看带 NBT 的写法会误判为「变种未生效」。

### 30.2 配置热重载（确认无需实现）

NeoForge 1.21.1 的 FML loader 4.0.41 已自带文件监听：

- `ConfigTracker.openConfig` 默认注册 `FileWatcher`（`DISABLE_CONFIG_WATCHER` 默认 false）
- 文件变动 → `ConfigWatcher.run()` → `loadConfig(..., ModConfigEvent.Reloading::new)` → `ModConfig.setConfig`
- `ModConfigSpec.acceptConfig(...)` 内部调 `afterReload()` → `clearCache()`，下次 `ConfigValue.get()` 重新从磁盘读取

本模组所有配置读取都走 `Config.xxx()` 即时求值、无 `static final` 缓存，消费点（`WeatherFixEvents`、`ScepterRetextureEvents`、`ScepterModels`）每 tick/每帧调用，热重载天然生效。

另外原项目的 `SPEC.acceptConfig(CommentedFileConfig)` 在 NeoForge 21.1 **签名不匹配、无法编译**（21.1 是 `acceptConfig(IConfigSpec.ILoadedConfig)`），照搬会失败。

**结论：不迁移 `ConfigReloadEvents`，不新增轮询代码。** 若将来需要「配置变更后主动重烘焙模型」，可监听 `ModConfigEvent.Reloading`。

## 三十一、长矛手感与「无投掷」核对（2026-12-03）

### 31.1 结论：没有投掷、没有脱手，是原作设计

- 原项目 `KnightSpearItem`：`getUseAnimation()` 返回 `UseAnim.NONE`、`getUseDuration()` 为 72000、
  `releaseUsing()` 只清理 `RECENT_STABS`/`RECENT_IMPACTS`/`LAST_POSITIONS`，全程不生成任何投掷物实体
- tooltip 原文：`§5- 按住右键冲锋，伤害随冲刺速度提升`
- 语义是「架平长矛 → 冲过去撞人」，松开右键只是取消架矛
- 移植侧 `SpearProfile` 仅把内部类 `ChargeProfile` 改为 record，数值完全一致

### 31.2 动画注入的真实性核对（方法可复用）

`require = 0` 的注入失败**不会报错**，启动日志里的 `Mixing X from ... into Y` 只证明 mixin 应用到类上，
不证明注入点匹配。核对方法：

1. `JAVA_TOOL_OPTIONS=-Dmixin.debug.export=true ./gradlew runClient`
2. 反编译 `run/.mixin.out/class/` 下导出的类，`javap -p` 查是否出现 `handler$...$twilight_dusk$...`

本楔长矛相关 7 处全部真实存在：

| 目标类 | 实际注入 |
| --- | --- |
| `HumanoidModel` | `poseRightArm`、`poseLeftArm`、`stabAttackAnimation` |
| `ItemInHandRenderer` | `renderSpear`（第一人称） |
| `ItemInHandLayer` | `spearThirdPersonItem` |
| `Entity` | `kineticHit`（实体事件 100） |
| `Player` | `spearJab` |
| `LocalPlayer` | 蓄力移动 3 处 |

另外 `SpearAnimations` 与上游 `de67182` 的 diff 只有类型名（`ChargeProfile` → `SpearProfile`），
244 行逐行一致，动画曲线本身没有移植损耗。

实际时间轴（`SpearProfile.knight()`：延迟 0.4s / 击退 5.5s / 下马 2.5s / 伤害 8.75s）：

| 时间 | 表现 |
| --- | --- |
| 0–0.4s | 第一人称矛抬起并转向前方；第三人称手臂端起 |
| 1.9–3.9s | 轻微晃动 |
| 4.9–6.9s | 弹性落下 |
| 8.75s | 伤害窗口关闭 |

### 31.3 「凭空掉血」的三条来源（均非缺陷）

1. **判定几何**：`sweep` 从眼睛沿视线 2.0–4.5 格（创造 2.0–6.5），碰撞箱 `inflate(1.0D)`
   → 5 格以内、离准星 1 格的目标都会命中，视觉上矛尖还没碰到
2. **相对速度公式**：`relativeSpeed = max(0, attackerSpeed - targetSpeed)`，其中两个速度都是
   `getDeltaMovement().scale(20)` 投影到视线上的结果，且 `attackerSpeed >= 0` 为恒真条件。
   目标朝玩家走来时其速度被算作撞击速度（僵尸步速约 4.6 m/s，正好压在
   `DAMAGE_MIN_RELATIVE_SPEED = 4.6` 阈值上），因此站着不动也可能触发
3. **缺画面反馈**：左键走自定义突刺（`Minecraft.startAttack` 整体取消并改发 `SpearJabPayload`），
   原版横扫/暴击粒子不会出现；蓄力命中只有事件 100 的 10 tick 回弹与 `spear_hit` 音效

以上行为与上游 `de67182` 逐行一致，**判定为原作设计而非移植缺陷，不做改动**。
若要让「矛尖碰到才掉血」，需要改判定几何（属于改原作行为，须单独确认）。

### 31.4 顺带关闭第 27.3 节的待确认项

第 27.3 节记录「长矛攻击入口未验证：FakePlayer 下 `Player.attack()` 打出的伤害为 0」。
真实客户端手动测试中，左键点击僵尸**正常造成伤害**，说明自定义 `SpearJabPayload` 入口在真实连接下工作正常；
FakePlayer 的 0 伤害确认为脚手架假阴性（假玩家缺少真实客户端的攻击强度同步）。该项关闭。

## 三十二、收尾验收（2026-12-03，真机手动测试）

用户使用真实客户端进服测试，下列三项确认为通过：

| 项目 | 观察点 | 结果 |
| --- | --- | --- |
| 长矛蓄力与突刺 | 右键架矛命中、左键突刺造成伤害 | 通过（同时关闭第 27.3 节） |
| 幻影装备死亡保留 | 死亡后四件幻影装备仍在背包，重生后 GUI 可见 | 通过 |
| Curios 勋章属性 | 戴上勋章后属性面板数值与设计一致 | 通过 |

仍未做真机确认的项目（均不阻塞发布）：

- 幻影骑士手持武器外观（依赖 `phantom_knight_tools` 配置）
- 权杖 3D 特殊显示与 `scepter_3d_gui` 开关的肉眼观感
- 暮光青蛙各群系变种的贴图观感（变种数据本身已用命令验证）
- 结构与战利品在真实存档中的整体表现（单点行为已用 RCON 验证）

发布件：`twilight_dusk-1.2.0-neoforge.1.jar`（664 项资源，含 `META-INF/neoforge.mods.toml` 与 `twilight_dusk.mixins.json`）。

## 三十三、幻影骑士本体渲染机制（关闭待人工确认项）

现象：用 `/summon` 生成的 `twilightforest:knight_phantom` 只看得见手里的幻影武器，看不到本体。

结论：**本体在非冲锋状态下确实不渲染，这是 Twilight Forest 自身的实现**，与本模组无关。

### 33.1 依据

| 位置 | 内容 |
| --- | --- |
| `KnightPhantom.java:72`、`:98` | `FLAG_CHARGING` 同步数据字段，默认 `false` |
| `KnightPhantom.java:407-409` | `isChargingAtPlayer()` 只读该字段 |
| `KnightPhantom.java:463-467` | 仅 `switchToFormation()` 且阵型为 `ATTACK_PLAYER_START` / `ATTACK_PLAYER_ATTACK` 时置 `true` |
| `KnightPhantom.java:458-461` | `switchToFormationByNumber()`（读档、`/summon` 带 NBT 路径）**不置**该字段 |
| `KnightPhantom.java:89` | `this.noPhysics = true;` —— 无碰撞，靠 AI 悬停 |
| `KnightPhantom.java:142-146` | `populateDefaultEquipmentSlots` 发骑士金属剑 + 幻影胸甲 + 幻影头盔（仅 `finalizeSpawn` 路径） |
| `KnightPhantom.java:668-681` | 11 种阵型合计约 1560 tick，冲锋（两种 ATTACK 各 50 tick）仅约 100 tick |
| `KnightPhantomModel.java:116-123` | `renderToBuffer` 仅在 `isChargingAtPlayer()` 为 `true` 时调 `super.renderToBuffer`，否则不提交任何顶点 |
| `KnightPhantomModel.java:24`、`:159`、`:175` | `phantom_layer_1.png` 只用于 `renderTrophy()`（战利品方块模型），活体骑士不使用 |
| `KnightPhantomRenderer.java:17`、`:36-37` | 本体贴图 `textures/entity/phantomskeleton.png`（64×32，alpha 仅 0/255） |
| `KnightPhantomRenderer.java:21`、`:22` | 武器层 `ItemInHandLayer`、护甲层 `HumanoidArmorLayer` 独立绘制，不受上述开关影响 |
| `KnightPhantomRenderer.java:26-28` | `render()` 仅在 `hasYetToDisappear()` 时调 `super.render` |
| `KnightPhantomRenderer.java:41-43` | 冲锋时放大 1.8×，平时 1.2× |

已用发布所用 TF 4.7.3040 jar 反编译交叉核对：`twilightforest/client/model/entity/KnightPhantomModel.class` 的
`renderToBuffer` 字节码为 `getfield knight` → `ifnull` → `invokevirtual isChargingAtPlayer` → `ifeq` →
`invokespecial HumanoidModel.renderToBuffer`，与源码守卫一致，不存在源码与发布件脱节。

### 33.2 本模组侧核对

- `KnightPhantomMixin.java:19-26` 只在 `populateDefaultEquipmentSlots` / `setNumber` 的 TAIL 替换主手物品，
  `:29-45` 是三个 `isXxxKnight` 判定，均不涉及渲染。
- 客户端 10 个 Mixin 无一以 `KnightPhantomModel` 或 `KnightPhantomRenderer` 为目标。
- 三个会碰到 `HumanoidModel` / `ItemInHandLayer` 的 Mixin 都有类型守卫：
  `SpearChargeArmMixin.java:64`、`SpearSwingAnimationMixin.java:28`、`SpearThirdPersonItemMixin.java:30`，
  要求 `instanceof KnightSpearItem`；骑士手持 `phantom_sword/axe/pickaxe`，直接返回。
- `phantom_knight_tools = true`（`Config.java:13-14` 默认值，`run/config/twilight_dusk-common.toml:3` 实际值），
  该配置只影响主手物品，不影响渲染。

### 33.3 日志核对

`run/logs/latest.log`（本次客户端 19:36:55–20:12:40）全文匹配
`Unable to load model|Missing texture|Failed to load|Exception` 仅 1 条，是 TF 探测 Create 模组的
`ClassNotFoundException: com.simibubi.create.content.schematics.SchematicPrinter`（第 32 行），与本问题无关；
缺贴图、模型加载失败、实体渲染异常均为 0。

### 33.4 两次实测的差异

两次实测都在同一提交 `69918af` 之后，期间无代码或资源改动（`git status` 为空）。唯一变量是召唤 NBT：
两次都带 `NoAI:1b`，AI 目标不 tick → 永远进不了冲锋阵型 → 本体恒不渲染。
第一次看似"埋在地里"，是 `^ ^ ^3.5` 沿**视线**偏移叠加 `KnightPhantom.java:89` 的 `noPhysics` 所致。
此前截图里被当成"绿色幻影骑士"的，是 `phantom_sword/axe/pickaxe` 的平面模型（16×16 绿色棋盘格贴图）。

### 33.5 正常表现

自然生成（`knight_phantom_boss_spawner`，由 `StrongholdBossRoomComponent` 放置）的骑士：阵型阶段只显示
武器与幻影护甲，进入 `ATTACK_PLAYER_START` / `ATTACK_PLAYER_ATTACK` 时本体实体化并冲锋。
装不装本模组都是这个画面。

### 33.6 待确认项关闭

「幻影骑士手持武器外观」：主手物品经运行期 `data get` 确认为 `twilight_dusk:phantom_sword` / `phantom_axe` /
`phantom_pickaxe`，由 `ItemInHandLayer` 正常挂载，冲锋帧可见且无穿模 → **通过**。
