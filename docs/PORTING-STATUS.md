# Twilight-Dusk 1.21.1 NeoForge 移植状态

最后更新：随仓库提交同步维护

## 基线

| 项目 | 值 |
| --- | --- |
| Minecraft | 1.21.1 |
| NeoForge | 21.1.209 |
| Java | 21 |
| Twilight Forest | 4.8.x（`[4.8,5)`） |
| 构建插件 | ModDevGradle 2.0.149 |
| 上游源码 | Forge 1.20.1，commit `de671826` |
| CI | GitHub Actions，`./gradlew build` 已通过 |

## 已完成模块

### 构建与元数据

- ModDevGradle 工程、Gradle 8 Wrapper、Java 21 工具链
- `neoforge.mods.toml` 模板化生成
- MIT 许可、原作者署名
- GitHub Actions 编译流水线

### 注册

| 注册表 | 内容 |
| --- | --- |
| 方块 | `dried_tower_spirit`、`dusk_frogspawn` |
| 物品 | 上述两方块物品 + `phantom_ingot`、`phantom_armor_plate`、`maze_gel`、`extreme_cold_ice_bones`、`rusted_iron_sheet`、`aurora_ice_heart` |
| 实体 | `dusk_frog`、`dusk_tadpole` |
| 音效 | 8 个音效事件（矛 3 个、高塔乐魂 5 个） |
| 创造模式标签 | `main` |
| 配置 | `twilight_lootr_enabled`、`fix_weather_command`、`phantom_knight_tools`、`scepter_retexture` |

### 实体

- `DuskFrog`：继承原版 `Frog`，已注册属性与自有生成判定，Brain 行为尚未迁移
- `DuskTadpole`：继承原版 `Tadpole`，已实现自定义成长计时（24000 tick）并转换为 `DuskFrog`
- 属性注册：`EntityAttributeCreationEvent`
- 生成放置：`RegisterSpawnPlacementsEvent`
- 生成判定：青蛙要求脚下方块属于 `#minecraft:frogs_spawnable_on` 且光照 > 4；蝌蚪要求所在位置为水

### 资源

- 6 个基础材料物品模型与纹理
- `dusk_frogspawn` 方块状态、模型、纹理
- `dried_tower_spirit` 方块状态与临时模型（沿用原版石头模型，待专用模型）
- 6 个矛音效文件与 `sounds.json`

## 待迁移模块

按计划顺序：

1. **实体 AI**：青蛙/蝌蚪 Brain、行为、记忆模块
2. **青蛙变种**：swamp / lake / labyrinth，需要 Twilight Forest 生物群系与结构判定
3. **其余实体**：地牢史莱姆、哥布林德鲁伊、夕灵、高塔乐魂、忠诚阿白、水生生物
4. **投射物**：骑士箭、幻影骑士箭、炎爆弹
5. **物品行为**：工具、武器、权杖、勋章、怀表、Sprit Harness
6. **战斗系统**：伤害事件、护甲穿透、眩晕效果
7. **Boss 联动**：巫妖、幻影骑士、雪女王
8. **结构与世界生成**
9. **Loot 系统**：Forge Global Loot Modifier 需改写为数据包或 NeoForge 方案
10. **客户端**：渲染器、模型、GUI、动画
11. **Mixin**：约 30 个，需逐个核对 1.21.1 目标签名
12. **兼容层**：Lootr、Curios、Jade、JEI

## 已知差异与风险

| 项 | 说明 |
| --- | --- |
| `finalizeSpawn` | 1.21.1 为 4 参数，已移除 1.20.1 的 `CompoundTag` 参数 |
| Tadpole 包路径 | 1.21.1 为 `net.minecraft.world.entity.animal.frog.Tadpole` |
| `Frog.checkFrogSpawnRules` | 与子类同擦除签名冲突，改用自有判定 `checkDuskFrogSpawnRules` |
| Curios | 1.21.1 使用 Curios 9.x，接口与 5.x 不同 |
| Forge 事件 | 全部改为 `net.neoforged.neoforge.event.*` |
| 数据组件 | 1.21.1 使用 `DataComponentType` 替代部分 NBT |

## 验证记录

| 检查 | 结果 |
| --- | --- |
| `./gradlew build`（GitHub Actions, ubuntu + JDK 21） | 通过 |
| JSON 资源语法 | 通过 |
| Forge / 旧 Twilight Forest / Curios / Lootr / Mixin 残留 import 扫描 | 无 |
| 客户端启动 | 未验证 |
| 专用服务端启动 | 未验证 |
| 联机与存档 | 未验证 |
