# 上游同步记录：2026-12-05

上游仓库：[goldblock01/Twilight-Dusk](https://github.com/goldblock01/Twilight-Dusk)（Forge 1.20.1）
同步区间：`de67182`（11-29）→ `aa2ccda`（12-05），共 5 个提交、730 文件、+14080 / −1459。

| 提交 | 说明 |
| --- | --- |
| `a9ec439` | 新增荒芜法师与荒野法师庭院，重做灵挽具与发夹系统，加入荒芜法师奖杯与废土系列装备 |
| `479ded6` | 荒芜法师对齐死灵法师动作并添加发光层、奖杯佩戴隐藏头部、庭院落到地表、补三只水生生物刷怪蛋 |
| `6ee0063` | 修复发光层与 mixin 映射警告、荒芜法师近战换手与施法节奏、荒芜崩坏者支持树篱、奖杯补 trophies 标签 |
| `51ebe9d` | 资源协议改为 CC BY-NC-SA 4.0，新增 `ASSET_LICENSE` |
| `aa2ccda` | 奖杯补发光层、荒芜法师掉落照 TF 随机抽取 |

## 已移植（本轮完成）

### 注册层

| 类型 | 新增 |
| --- | --- |
| 方块 | `wildmancer_spawner`、`deglus_trophy`、`terrorcotta_arcs/curves/lines`、`coronation_carpet`、`sinister_spawner`、`rope` |
| 方块实体 | `wildmancer_spawner`、`deglus_trophy` |
| 物品 | `wasteland_blade`、`wasteland_destroyer`、`forged_steel`、`sunset_crystal`、`thorny_hairpin`、`crystal_flower_hairpin`、`alpha_yeti_fur_harness`、`naga_scale_harness`、`deglus_trophy`、`deglus_spawn_egg`、`small_black_carp/glow_cod/jellyfish_spawn_egg` |
| 实体 | `deglus`、`wildmancer_bolt` |
| 效果 | `corrosion`（-2 护甲） |
| 配置 | `deglus_max_health`、`deglus_attack_damage`、`deglus_spell_damage` |

### 实体与行为

- `Deglus`：320 血、绿血条、两阶段（一阶段施法 + 召唤，二阶段拔剑近战 + 随机传送）、
  召唤上限 12/8、定期治疗德鲁伊、对魔法伤害 85% 抗性、Boss 箱走 `BossChestHandler`
- `WildmancerBolt`：无重力法术弹，命中附加腐蚀 + 中毒（装 Goety 时改用酸液剧毒）
- `DeglusCastGoal` / `DeglusSummonGoal`：拉扯距离、20 tick 施法节奏、360 tick 召唤冷却
- `WildmancerSpawnerBlockEntity`：非和平难度 + 9 格内有玩家时生成一次 Boss 后自毁

### 物品与战斗

- `WastelandBladeItem`（铁级 +5/-2.4）、`WastelandDestroyerItem`（荆棘/树篱 17 倍速、强制掉落）
- `WastelandDestroyerEvents`：拆荆棘强制掉本体、树篱后 1 tick 仙人掌免疫、站在树篱旁免刺伤
- 发夹：属性走 Curios 1.21 的 `CURIO_ATTRIBUTE_MODIFIERS` 组件
  （`HairpinItem` 基类 + `HairpinEvents` 魔法减伤/增伤、荆棘反弹 50%）
- 奖杯：`DeglusTrophyItem` 空手戴头、`DeglusTrophyBlock` 16 向放置、
  `DeglusTrophyRenderer` 主贴图 + 发光层、`TrophyRotation` 物品栏自转

### 世界生成

- `CourtyardStructure`（`twilight_dusk:courtyard`）：固定偏移 34 格的大型地表拼装，
  跳过地形起伏校验，避免影响 cave / grave / library
- `wildmancer_courtyard`：结构 JSON + 结构集（`twilightforest:landmark_grid`，不加
  `structure_grid_lock`）+ 模板池 + 1 个 NBT
  - 运行时验证（暮色森林维度）：`placements=1`、`LandmarkGridPlacement`、128×128 区块扫描 12 个候选块
  - 带 `structure_grid_lock` 时会被锁到专属槽位，常规范围 0 候选，故不采用
- 生物群系标签 `#twilight_dusk:has_structure/wildmancer_courtyard`

### 资源

- 纹理 102 个、模型/blockstate 全部到位，`assets/twilight_dusk` 缺失纹理 0
- 语言文件补 30 条（zh_cn）/ 32 条（en_us）
- 战利品表、配方、进度、标签按 1.21 目录（`loot_table` / `recipe` / `advancement`）落地，
  并完成 1.20.1 → 1.21.1 格式转换：
  - `result: {item:…}` → `result: {id:…}`
  - `minecraft:looting_enchant` → `minecraft:enchanted_count_increase`（补 `enchantment` 字段）
  - `forge:loot_table_id` → `neoforge:loot_table_id`
  - `forge:mod_loaded` 改为加载期条件 `neoforge:conditions`
- 新增 `data/minecraft/tags/entity_type/undead.json`（1.21 移除 `MobType`）

## 验证

| 检查 | 结果 |
| --- | --- |
| `./gradlew build` | 通过，产物 `twilight_dusk-1.3.0-neoforge.1.jar`（版本号由 1.2.0 升到 1.3.0）|
| `./gradlew runServer` | `Done (3.270s)`，0 ERROR，1781 配方 / 1880 进度加载成功 |
| `./gradlew runClient` | 启动到主菜单，0 ERROR / 0 FATAL，模型缺失 0（LWJGL 3.3.3）|
| Mixin 注入 | `CobwebSpeedMixin`→Entity、`HairpinArmorMixin`→LivingEntity、`HairpinPlayerArmorMixin`→Player 均成功 |
| 模型→纹理引用扫描 | 缺失 0 |
| blockstate→模型引用扫描 | 仅 `minecraft:block/skull`（原版）|

## 巫妖塔：确认**不需要移植**

查证结论（2026-12-05 复核）：

| 检查项 | 结果 |
| --- | --- |
| `twilightforest/world/components/structures/lichtowerrevamp/` | TF 1.21.1 自带，22 个类 |
| `data/twilightforest/structure/lich_tower/` | TF 1.21.1 自带，**182 个 NBT** |
| `data/twilightforest/worldgen/structure_set/lich_tower.json` | TF 1.21.1 自带 |
| 原项目 `world/structure/lich` 方法集 vs TF 1.21.1 | `LichTowerUtil` 等类的方法一一对应 |

即：上游 1.20.1 仓库里的 `world/structure/lich` 是把 Twilight Forest **1.21.x 的新版巫妖塔重写**
反向移植到 1.20.1（类名与 1.21.1 的 21 个类一一对应，`getFirstPiece` 逻辑逐字相同），
再靠 `LichTowerStructureMixin` 覆盖 TF 1.20.1 的旧 `TowerMainComponent` 入口。
完整证据与版本对比见 [LICH-TOWER-RESEARCH.md](LICH-TOWER-RESEARCH.md)。

移植到 1.21.1 若照搬，会与 TF 1.21.1 自带的同一套结构重复生成，且需把 5069 行
Forge API 代码改写成 NeoForge（`PieceBeardifierModifier`、`TFStructureHelper`、
`RotationUtil` 等一大批）。因此判定：**保留 TF 1.21.1 原生巫妖塔，不搬定制副本**。

如后续确实需要本模组的定制行为（例如自有塔顶战利品、解锁标记），建议做法是：
在 TF 1.21.1 的 `LichTowerStructure` 上做单个 Mixin/事件扩展，而不是整份 fork。

## 未移植（剩余）

无。原清单中的两项已在本轮补齐（见下节）。

## 第三轮补齐（同日）

### 1. 庭院魔法地图标记（替代 1.20.1 的三件套）

1.20.1 方案依赖 `TFMagicMapData.tfDecorations` + `TFMapDecoration#render` + `MapItem#inventoryTick`
三个 Mixin 点；1.21.1 的 TF 已把这些换成数据驱动体系，因此**不需要任何 Mixin**：

| 1.20.1 做法 | 1.21.1 实现 |
| --- | --- |
| `TFMapDecoration` 固定 `FEATURE_ID` + 手绘 quad | `ModMapDecorations`：注册 `MapDecorationType`（`twilight_dusk:wildmancer_courtyard`），图标走 `assets/twilight_dusk/textures/map/decorations/wildmancer_courtyard.png` |
| `TFMapDecorationMixin` 拦截渲染 | 无需 Mixin，原版地图渲染器直接读装饰类型 |
| `MagicMapInventoryTickMixin` 拦截 `MapItem#inventoryTick` | `MagicMapCourtyardEvents`：`PlayerTickEvent.Post` + 40 tick 节流 + 遍历背包找 `MagicMapItem` |
| `CourtyardMapMarkers` 按地标枚举找庭院 | 直接用结构集的 `StructurePlacement#isStructureChunk` 判定候选，再校验 `structure.biomes().contains(level.getBiome(center))`；写入用 `TFMagicMapData#addTFDecoration`（世界坐标，缩放由地图处理） |

验证：`[MAPPROBE] id=twilight_dusk:wildmancer_courtyard present=true assetId=twilight_dusk:wildmancer_courtyard`（装饰类型注册表 51 项），探针已删除。

### 2. `PhantomSpearMoveMixin`（幻影骑士持矛冲锋）

先补齐 `KnightSpearItem` 的两个公开入口（1.20.1 原项目本就是 public）：

- `public static List<Entity> sweep(LivingEntity, AttackReach, Predicate<Entity>)`（原为 private）
- `public boolean mobStab(LivingEntity attacker, Entity target, float damage)`（新增：单目标、无附魔加成、
  用 `SUPPRESSED_KNOCKBACK_TARGET` 抑制矛自身击退后手补 `KNOCKBACK_BASE`）

随后移植 `PhantomSpearMoveMixin`：`@Inject` 到 `PhantomUpdateFormationAndMoveGoal#tick` 尾部，
持矛冲锋时保持 2.2 格站位、举矛蓄力、接触或扫掠命中；冷却 20 tick。

验证：客户端日志确认 `Mixing PhantomSpearMoveMixin ... into twilightforest.entity.ai.goal.PhantomUpdateFormationAndMoveGoal`。

### 本轮验证汇总

| 检查 | 结果 |
| --- | --- |
| `./gradlew build` | 通过 |
| `./gradlew runServer` | `Done`，0 ERROR |
| `./gradlew runClient` | 到主界面，模型/纹理缺失 0，0 ERROR |
| Mixin 注入 | `PhantomSpearMoveMixin` → `PhantomUpdateFormationAndMoveGoal` 成功 |
| 地图装饰注册 | `present=true`、assetId 正确 |

已决策不做：

- **巫妖塔结构（`world/structure/lich` 40 类 + 182 NBT + `LichTowerStructureMixin` 等 5 个 Mixin）**：
  Twilight Forest 1.21.1 原生已完整包含同一套重写实现，见
  [LICH-TOWER-RESEARCH.md](LICH-TOWER-RESEARCH.md)。本模组**不保留任何巫妖塔结构的替代实现**。

已完成、不计入剩余：

- 奖杯 Curios 头饰渲染（`DeglusCuriosCompat` + `DeglusTrophyCurioRenderer` + `TrophyHeadHider`）
- `ASSET_LICENSE`（CC BY-NC-SA 4.0，已复制到仓库根目录）
- `SpawnerBlockEntityTypeMixin`（`sinister_spawner` 复用原版刷怪笼方块实体）
- `PhantomSpearGuardMixin`（幻影骑士持矛突刺）
- `CobwebSpeedMixin` / `HairpinArmorMixin` / `HairpinPlayerArmorMixin`

## 补充同步（第二轮）

- **3 个 Mixin 已移植并验证注入**：`CobwebSpeedMixin`（荒芜崩坏者蜘蛛网不减速）、
  `HairpinArmorMixin` / `HairpinPlayerArmorMixin`（荆棘发夹 15% 护甲穿透）
- **灵挽具重做**：`TowerSpirit` 生命 30 / 跟随 64 / 成年高 5.0；
  `alpha_yeti_fur_harness` 寒冷群系 +25% 速度，`naga_scale_harness` 暮色森林维度或森林群系 +25%；
  渲染层改用挽具材质名取图，16 色挽具仍保留兼容

