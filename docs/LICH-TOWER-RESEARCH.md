# 调研：暮色森林巫妖塔（1.20.1 vs 1.21.1），以及本模组是否需要移植

调研日期：2026-12-05
调研对象：TeamTwilight/twilightforest（1.20.1 / 1.21.1 分支）、Twilight Forest 4.7.3040（1.21.1 发布 jar）、goldblock01/Twilight-Dusk（1.20.1 上游）

## 一、结论

1. **暮色森林 1.21.1 官方本来就完整包含巫妖塔**，且是"重写版（lichtower revamp）"：
   21 个拼装类 + 42 个模板目录 / 182 个 NBT + 独立结构集，`LichTowerStructure#getFirstPiece`
   直接返回 `LichTowerFoyer`，属于正式启用状态。
2. **1.20.1 官方只有半成品**：`lichtowerrevamp` 仅 8 个类（`BossRoom`、`CentralTowerSegment`、
   `TowerFoyer`…，与 1.21.1 的类名完全不同），且 `LichTowerStructure#getFirstPiece` 仍返回旧版
   `TowerMainComponent`，revamp 的 `TowerFoyer` 那行**被注释掉**、没有 `LichTowerPieces` 注册，
   模型只有 6 项旧模板 —— 即**未接入、不可运行**。
3. **本模组 1.20.1 上游（goldblock01）的 `world/structure/lich` 是"把 1.21.x 新版巫妖塔反向移植到
   1.20.1"**，属于提前实现/预移植，不是它自己原创的内容。证据见第二节。
4. **因此 1.21.1 移植版完全不需要搬这部分**：目标平台已有同一套且更新的实现。

## 二、证据

### 2.1 类清单对应关系

| 版本 | 类名（节选） | 数量 |
| --- | --- | --- |
| TF 1.20.1 `lichtowerrevamp` | BossRoom、CentralTowerSegment、CentralTowerAttachment、SideTowerRoom、SideTowerCover、TowerFoyer、LichTowerUtil | 8 |
| TF 1.21.1 `lichtowerrevamp` | LichBossRoom、LichBossRoof、LichTowerBase、LichTowerFoyer、LichTowerSegment、LichTowerWingRoom、LichYardBox、LichYardGrave、LichYardLights、LichPerimeterFence、LichTowerPieces、StructureTemplateDefinitions… | 21 |
| goldblock01 1.20.1 `world/structure/lich` | LichBossRoom、LichBossRoof、LichTowerBase、LichTowerFoyer、LichTowerSegment、LichTowerWingRoom、LichYardBox、LichYardGrave、LichYardLights、LichPerimeterFence、LichTowerPieces、StructureTemplateDefinitions… | 21 + 自有封装 19 |

goldblock01 的类名与 **1.21.1** 一一对应，而与 1.20.1 的 8 个类名**没有一个相同**。

### 2.2 入口代码逐字对应

TF 1.21.1 `LichTowerStructure#getFirstPiece`：

```java
Direction direction = Rotation.getRandom(random).rotate(Direction.SOUTH);
BlockPos placePos = new BlockPos(x, y, z).relative(direction, 24);
FrontAndTop oriented = FrontAndTop.fromFrontAndTop(Direction.UP, direction);
JigsawPlaceContext placeContext = JigsawPlaceContext.pickPlaceableJunction(placePos, BlockPos.ZERO, oriented,
        context.structureTemplateManager(), TwilightForestMod.prefix("lich_tower/tower_foyer"),
        "twilightforest:lich_tower/vestibule", random);
return placeContext == null ? null : new LichTowerFoyer(context.structureTemplateManager(), placeContext, true, random.nextBoolean());
```

goldblock01 `mixin/LichTowerStructureMixin`（目标类 = `twilightforest...LichTowerStructure`）：

```java
Direction direction = Rotation.getRandom(random).rotate(Direction.SOUTH);
BlockPos placePos = new BlockPos(x, LichTowerUtil.adjustForTerrain(context, x, z, 32, 4), z).relative(direction, 24);
FrontAndTop oriented = FrontAndTop.fromFrontAndTop(Direction.UP, direction);
JigsawPlaceContext placeContext = JigsawPlaceContext.pickPlaceableJunction(placePos, BlockPos.ZERO, oriented,
        context.structureTemplateManager(), TwilightDusk.prefix("lich_tower/tower_foyer"),
        "twilightforest:lich_tower/vestibule", random);
cir.setReturnValue(placeContext == null ? null : new LichTowerFoyer(...));
```

差异只有：命名空间前缀、`adjustForTerrain` 高度修正、以及"用 Mixin 覆盖而非直接改类"。
连 `"twilightforest:lich_tower/vestibule"` 这个 TF 内部 junction 名都原样保留 —— 说明是按 1.21.1 源码改造的。

### 2.3 资源对比

| 项目 | TF 1.20.1 | TF 1.21.1 |
| --- | --- | --- |
| `structure/lich_tower` | 6 项（`boss_room.nbt`、`central_tower.nbt`、`foyer.nbt`、attachments、side_tower_covers、side_tower_rooms） | 42 项（3x3/5x5/7x7/9x9 四套房间 + 桥/屋顶/胡须/庭院，共 182 个 NBT） |
| 结构集 placement | `twilightforest:forced_landmark` + `landmark_set: lich_tower` + `scan_elevation: 256` | `twilightforest:landmark_grid` + `structure_grid_lock: twilightforest:lich_tower` |
| 刷怪配置字段 | `labelled_monster_spawns` / `ambient_spawns` 平铺 | 收进 `controlled_spawns`，并新增 `twilightforest:rising_zombie` |
| 其他 | `chunk_clearance_radius: 1` | `chunk_clearance_radius: 0.0`、`structure_icon`、`hint_item` 改用 1.21 组件格式、`water_spawns` |

goldblock01 侧：182 个 NBT 复制到 `twilight_dusk` 命名空间，结构 JSON 仍写
`"type": "twilight_dusk:ruins"`-style 自定义类型，结构集用 1.20.1 的 `forced_landmark`。

### 2.4 实体与功能完整性

| 维度 | TF 1.21.1 | TF 1.20.1 | 说明 |
| --- | --- | --- | --- |
| 塔体拼装 | `LichTowerPieces` 注册全部 jigsaw 块 + `StructureTemplateDefinitions` 读 JSON 定义 | 旧 `TowerMainComponent`（单体大塔） | 1.21.1 是"由房间块拼装"的新体系 |
| 庭院 | `LichYardBox` / `LichYardGrave` / `LichYardLights` / `LichPerimeterFence` | 无 | 新版才有围墙与庭院装饰 |
| Boss 房 | `LichBossRoom` + `LichBossRoof` | 旧 `BossRoom` | 新版带屋顶与结构件 |
| Boss 实体 | `Lich`、`LichMinion`、`DeathTome`、`RisingZombie` | `Lich`、`LichMinion`、`DeathTome` | 1.21.1 刷怪表新增 rising_zombie |
| 进度门槛 / 提示物 / 强制刷怪 | 全部由 `ConquerableStructure` 承载（`advancements_required: progress_naga`、`hint_item`、`hint_mob: kobold`、`controlled_spawns`） | 同结构、字段布局更旧 | 两版语义一致，1.21.1 更完整 |

## 三、对本项目的影响

- **不必移植**：目标平台（TF 1.21.1）里这套结构、实体、配置、模板全都在，且是官方持续维护的版本；
  搬一份 `twilight_dusk` 命名空间的副本会造成两套巫妖塔结构集并存、结构重叠、刷怪叠加。
- 原先列在"未移植"里的 5 个 Mixin（`LichTowerStructure`、`LegacyLandmarkPlacements`、
  `StructurePiecesBuilder`、`SpawnerBlockEntityType`(部分)、`ChunkGeneratorSurface`）也随之失去必要性；
  其中 `SpawnerBlockEntityType` 已按本模组 `sinister_spawner` 的实际需要单独移植。
- 成本对比：goldblock01 侧共 40 个类 / 5069 行 + 182 NBT；若照搬到 NeoForge 还需改写
  `PieceBeardifierModifier`（NeoForge 为 `IBeardifierModifier`）、`TFStructureHelper`、`RotationUtil`
  等 Forge 专有 API，属于高风险零收益。

## 四、建议

1. **保持现状：直接使用 TF 1.21.1 原生巫妖塔。**
2. 若日后确实需要本模组行为（例如塔顶换成本模组战利品、进度联动、专属刷怪），推荐做法：
   - 单点事件/Mixin 扩展 `LichTowerStructure` 或 `LichBossRoom` 的产物，而不是 fork 整套拼装器；
   - 需要新增房间时，在 `data/twilight_dusk/structure/lich_tower/...` 放增量 NBT，并在模板池追加，
     而不是复制 182 个。
3. 若未来 TF 官方升级巫妖塔，本模组无需跟随 —— 这是不再维护该副本的额外收益。

## 五、附：本次验证记录（与本调研无关但同期完成）

- 庭院结构 `twilight_dusk:wildmancer_courtyard` 在**暮色森林维度**验证通过：
  `placements=1`、`LandmarkGridPlacement`、128×128 区块范围 12 个候选块。
  （在**主世界**维度探测为 0 是正常的：`ChunkGeneratorStructureState` 只登记
  "结构生物群系与当前维度生物群系有交集"的结构集。）
- 结论：不需要 `structure_grid_lock`；带上它会锁到专属槽位，常规扫描范围内 0 候选，故最终采用
  无 lock 的 `twilightforest:landmark_grid`。
