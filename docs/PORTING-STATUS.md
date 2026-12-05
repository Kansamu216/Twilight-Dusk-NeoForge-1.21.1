# Twilight-Dusk 1.21.1 NeoForge 移植状态

最后更新：随仓库提交同步维护

## 基线

| 项目 | 值 |
| --- | --- |
| Minecraft | 1.21.1 |
| NeoForge | 21.1.209 |
| Java | 21 |
| Twilight Forest | 实际运行基线 4.7.3040（`[4.7,5)`） |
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
| 物品 | 5 枚勋章、时光怀表、上述两方块物品 + 幻影剑/镐/斧、役法之刃、娜迦弯刀、炎爆权杖、极寒冰镐、高塔摧毁者、骑士箭、幻影骑士箭、16 色灵挽具 + `tower_spirit_spawn_egg` + `phantom_ingot`、`phantom_armor_plate`、`extreme_cold_ice_bones`、`rusted_iron_sheet`、`aurora_ice_heart` + `dusk_frog_spawn_egg`、`sunset_elf_spawn_egg`、`dusk_tadpole_bucket` |
| 实体 | `dusk_frog`、`dusk_tadpole`、`small_black_carp`、`glow_cod`、`jellyfish`、`sunset_elf`、`tower_spirit`、`stronghold_slime`、`loyal_abai`、`goblin_druid`、`knight_arrow`、`phantom_knight_arrow`、`burst_bolt` |
| 音效 | 21 个音效事件（矛 3、高塔乐魂 5、失水方块 8、幽魂幼体 4 等），配套 67 个音频文件 |
| 创造模式标签 | `main` |
| 配置 | `twilight_lootr_enabled`、`fix_weather_command`、`phantom_knight_tools`、`scepter_retexture` |

### 实体

- `DuskFrog`：继承原版 `Frog`；已注册属性、自有生成判定，并通过 `spawnChildFromBreeding` 繁殖出暮光蝌蚪。Brain 仍为原版实现，自定义 AI 待迁移
- `DuskTadpole`：继承原版 `Tadpole`；已实现自定义成长计时（24000 tick）并转换为 `DuskFrog`，Brain/AI 已迁移（CORE/IDLE 活动、受惊、注视、游动、受引诱）
- `LakeFish.BlackCarp` / `LakeFish.GlowCod`：继承原版 `Cod`，禁用水桶交互与掉落水桶
- `Jellyfish`：沿用原版 `Squid` 行为
- `SunsetElf`：继承原版 `Allay`，禁用物品交互/拾取，四种外观变种，NBT 越界编号取模收敛
- 属性注册：`EntityAttributeCreationEvent`（6 种）
- 生成放置：`RegisterSpawnPlacementsEvent`
- 生成判定：青蛙要求 `#minecraft:frogs_spawnable_on` 且光照 > 4；蝌蚪/湖鱼/水母要求位置为水；夕灵要求 `#minecraft:animals_spawnable_on` 且光照 > 8

### 资源

- 6 个基础材料物品模型与纹理
- `dusk_frogspawn` 方块状态、1.5 像素扁平贴片模型、纹理（自定义孵化逻辑，孵化暮光蝌蚪）
- `dried_tower_spirit` 完整资源：28 张纹理、4 阶段 × 4 朝向 blockstate、方块模型与物品模型
- 67 个音频文件与完整 `sounds.json`（22 条，与音频文件一一对应，无悬空引用）

### 重复内容整理

见 [CONTENT-AUDIT.md](CONTENT-AUDIT.md)。摘要：

- 基准：暮色森林 1.21.1（Minecraft 1.21.1 仅用于判断 API 复用）
- 保留：`maze_gel`（TF 1.21.1 不提供 `maze_gel` 或 `maze_slime_ball`，由暮光青蛙额外掉落）
- 保留：`phantom_ingot` 系列（以暮色森林材料合成的升级合金）、炽铁斧/锹/镰、冰镐、娜迦武器、勋章、全部实体、高塔乐魂与矛音效
- 已回滚：上一版按 Minecraft 原版基准误删的音效与蛙卵改造
- 已收敛：刷怪蛋改用原版 `SpawnEggItem`、蝌蚪桶用原版 `MobBucketItem`、`dried_tower_spirit` 资源与方块逻辑补齐
- 提前移植排查：药水瓶、骨灰盒行为、幻影骑士武器显示、炽铁本体点燃、wip 标签补丁均判定为重复，不再移植（详见 CONTENT-AUDIT 第七节）
- 已落地：暮光青蛙击杀迷宫史莱姆额外掉落 `twilight_dusk:maze_gel`（1–2 个）
- 按原项目设计补齐 4 个生物群系生成修饰器：青蛙（swamp/lake）、夕灵（enchanted_forest）、暮光深湖水生生物（lake）
- 湖鱼与水母已加入实体标签（按需求变更，不再是「不加标签」）：
  - `#minecraft:aquatic`：黑鲤、荧光鳕、水母
  - `#minecraft:axolotl_hunt_targets`：黑鲤、荧光鳕
  - `#twilight_dusk:lake_aquatics`：三者，本模组自有分组
- 失水方块第 4 阶段已按原设计实现，高塔乐魂实体已迁移，孵化闭环接通
- 高塔乐魂：飞行 AI、四座挽具骑乘、幼体成长、雪球诱引、自愈
- 灵挽具：16 色物品 + 染色配方 `spirit_harness_dye` + 发射器装备行为
- 地牢史莱姆：生命值放大体型、只在骑士要塞内自然生成
- 忠诚的阿白：霜冻攻击、误伤反击（原作者豁免），召唤改用 NeoForge 右键事件而非 Mixin
- 哥布林德鲁伊：铁木锄施法、自然弹远程、去亡灵日晒与主动索敌
- 骑士箭 / 幻影骑士箭：护甲与附魔穿透比例、幻影箭额外穿透两目标、可拾取还原
- 炎爆弹：命中方块或生物爆炸，爆炸期间保护周围掉落物
- **实体迁移已全部完成（13 种）**
- **物品 A 组已迁移**：幻影剑/镐/斧、役法之刃、娜迦弯刀、炎爆权杖（含 1.21.1 `Tier` 体系改造）
- **物品 B 组已迁移**：极寒冰镐（`TFMobEffects`）、高塔摧毁者（`TFBlocks`）
- **炽铁斧 / 炽铁锹已迁移**，眩晕效果 `dizziness` 已注册
- **骑士战锤已完整迁移**：物品、骑士金属材质、暴击高度加成、范围伤害与 40t 眩晕、配方与提示文本
- **骑士长矛本体已迁移**：攻击距离、速度采样、蓄力窗口、伤害/击退/下马、耐久 1240、护甲追加魔法伤害
- **骑士长矛已可实战**：攻击入口、原版击退抑制、准星距离延伸、20 tick 挥击时长
- **幻影骑士长矛已迁移**：更早蓄力窗口（0.35s）、更高倍率（1.3）与护甲魔法伤害（3.0）
- **长矛第一/第三人称动画已迁移**：第一人称手持、第三人称抬臂与物品变换
- **战斗事件已迁移**：ToolEvents、MagicSwordEvents、NagaCurvedSwordEvents、ScytheSweepEvents、MonsterDropEvents、SnowQueenEvents
- **长矛网络层已补**：`TDNetwork` + 自定义突刺载荷 + 客户端左键接管
- **世界生成已迁移**：3 个结构（cave/grave/library）+ 结构集 + 模板池 + 群系标签 + 放置规则
- **炽铁镰已迁移**
- **客户端渲染已迁移**：19 个渲染器/模型/图层（含手绘水生生物几何）、模型层与渲染器注册
- **Mixin 已迁移 17 个**：新增冰方块保冰、长矛蓄力抬臂、乐魂相机与精确坐标、长矛命中反馈
- **死亡保留与德鲁伊生成已恢复**：`kept_on_death` 标签 + `PlayerEvent.Clone`，`GoblinDruid` SpawnPlacement
- **权杖 3D 显示已迁移**：`free_rotation` 几何加载器、平面/3D 双模型、GUI 模型切换
- **幻影骑士渲染联动已迁移**
- **Lootr 已适配**：Boss 宝箱回填、Lootr 箱子方块与方块实体、战利品填充器（Lootr 1.21.1-1.11.38.127）
- **全局战利品修饰器已迁移**：6 个修饰器（追加物品、雪原冰骨、巫妖之刃、高塔摧毁器替换、炽铁熔炼、极寒冰镐保冰）+ 10 条战利品配置
- **骑士箭穿透系统已迁移**：护甲 40%/50%、附魔 10%/15%、幻影箭半重力（4 个 Mixin），Mixin 基建建立
- **Curios 已正式接入**（9.5.1+1.21.1，9.6.1 要求 NeoForge ≥21.1.265 与本项目不兼容），勋章 5 枚与时光怀表迁移完成，`medal` 自定义槽位生效

## 待迁移模块

无。以下两项已补齐（2026-12-05 第三轮）：

- **庭院魔法地图标记**：改用 1.21.1 数据驱动的 `MapDecorationType`（`twilight_dusk:wildmancer_courtyard`
  + `textures/map/decorations/wildmancer_courtyard.png`）与 `PlayerTickEvent.Post` 节流扫描，
  **不再需要** `TFMapDecorationMixin` / `MagicMapInventoryTickMixin` 两件套
- **`PhantomSpearMoveMixin`**：已把 `KnightSpearItem#sweep` 提升为 public 并新增 `mobStab`，
  幻影骑士持矛冲锋逻辑移植完成并验证注入

已决策不做：

- **巫妖塔结构**：Twilight Forest 1.21.1 原生已完整包含重写版巫妖塔（21 类 / 182 NBT / 结构集），
  本模组**不提供任何替代实现**，也不迁移原项目 `world/structure/lich` 的副本。
  证据与版本对比见 [LICH-TOWER-RESEARCH.md](LICH-TOWER-RESEARCH.md)。

## 已知差异与风险

| 项 | 说明 |
| --- | --- |
| 巫妖塔 | 直接使用 Twilight Forest 1.21.1 原生结构；不要在本仓库新增 `lich_tower` 结构集或模板副本，否则会与其结构重复生成 |
| --- | --- |
| `finalizeSpawn` | 1.21.1 为 4 参数，已移除 1.20.1 的 `CompoundTag` 参数 |
| `Animal` 包路径 | 1.21.1 为 `net.minecraft.world.entity.animal.Animal`，不再位于 `world.entity` |
| `Tadpole` 类型 | 1.21.1 的 `Tadpole` **不是** `AgeableMob`，没有 `setAge`/`ageBoundaryReached`，成长必须自定义计数 |
| `Tadpole` Brain | `brainProvider()` 与 `getBrain()` 为 `final`，Brain 泛型固定为 `Brain<Tadpole>`，AI 需按 `Tadpole` 编写 |
| `defineSynchedData` | 1.21.1 签名为 `defineSynchedData(SynchedEntityData.Builder)` |
| 方块编解码 | 1.21.1 自定义方块必须实现 `codec()`，否则 `HorizontalDirectionalBlock` 为抽象类 |
| 方块交互 | 1.21.1 物品点击方块走 `useItemOn(ItemStack, BlockState, Level, BlockPos, Player, InteractionHand, BlockHitResult)`，返回 `ItemInteractionResult`；不再覆盖旧 `use` |
| `Frog.checkFrogSpawnRules` | 与子类同擦除签名冲突，改用自有判定 `checkDuskFrogSpawnRules` |
| 繁殖钩子 | `spawnChildFromBreeding(ServerLevel, Animal)` 与 `finalizeSpawnChildFromBreeding(ServerLevel, Animal, AgeableMob)` 已由 CI 验证 |
| Curios | 1.21.1 使用 Curios 9.x，接口与 5.x 不同 |
| Forge 事件 | 全部改为 `net.neoforged.neoforge.event.*` |
| 数据组件 | 1.21.1 使用 `DataComponentType` 替代部分 NBT |

## 验证记录

| 检查 | 结果 |
| --- | --- |
| `./gradlew build`（GitHub Actions, ubuntu + JDK 21） | 通过 |
| 青蛙繁殖钩子签名试探（故意失败一次以取得真实签名） | 已确认 `spawnChildFromBreeding(ServerLevel, Animal)` |
| 蝌蚪 Brain 泛型试探 | 已确认 `brainProvider()`/`getBrain()` 为 final，Brain 固定 `Brain<Tadpole>` |
| JSON 资源语法 | 通过 |
| Forge / 旧 Twilight Forest / Curios / Lootr / Mixin 残留 import 扫描 | 无 |
| 客户端启动 | 未验证 |
| 专用服务端启动 | 未验证 |
| 联机与存档 | 未验证 |
| 运行时行为（繁殖、成长、生成） | 未验证，需真实客户端测试 |


## 运行验证

**客户端**：`runClient` 启动成功，16 个 Mixin 注入；修复 5 个模型加载器、`neoforge_data` 字段、Boss 箱方块状态后，渲染错误清零。
**结构**：`locate structure` 在暮色森林维度确认 grave / library / cave 三者均真实生成。
**Mixin 行为**：护甲穿透经端到端伤害对照实验证实——普通箭进 4.0、骑士箭进 6.4、幻影箭进 7.0，与 40%/50% 设计值精确吻合。
**Boss 箱外观**：继承 Lootr 渲染器并覆写 `getMaterial` 恢复本模组贴图，补齐 chest 图集声明。
**Jade**：已接入 15.10.2，插件迁移完成（`Identifiers` → `JadeIds`，回调改 `IBoxElement`）。
**幻影骑士 / 巫妖**：`PhantomKnightEquipment`、`LichEquipment` 已迁移，对应 3 个 Mixin 已真实注入验证。

已通过 `./gradlew runServer` 真实启动验证：服务器 `Done (0.851s)`，0 ERROR，9 个服务端 Mixin 全部注入成功。
客户端 Mixin（12 个）与渲染外观尚未验证，需要 `runClient`。


## 手动测试清单（待人工确认）

以下功能无法用命令模拟，需要真人操作。每项标注观察点与预期结果。

### 1. 长矛蓄力冲刺

1. 生存模式，主手装备「骑士长矛」
2. 按住右键蓄力（应听到 `spear_use` 音效，手臂保持蓄力姿势）
3. 保持按住右键，按 W 前进并按住冲刺键
4. **预期**：蓄力期间不被使用物品减速；能进入冲刺
5. 冲刺中松开右键或撞向生物
6. **预期**：命中瞬间播放 `spear_hit` 音效；目标被击退；伤害明显高于普通攻击；
   高速撞到的目标会被击退更远，骑乘中的目标会被打下坐骑
7. 观察点：`SpearChargeMovementMixin`（蓄力移动）、`SpearKnockbackMixin`（击退不叠加）、
   `SpearAttackMixin`/`MinecraftSpearAttackMixin`（攻击入口）、`SpearKineticHitMixin`（命中动画）

### 2. 战锤下落暴击

1. 生存模式，主手装备「骑士战锤」
2. 从至少 4 格高的平台跳下，在下落过程中攻击地面生物
3. **预期**：产生暴击粒子；命中伤害高于平地攻击；目标周围 5 格直径、1 格高的圆柱范围内
   其它生物也受到伤害并被施加 2 秒眩晕（移动/攻击明显变慢）
4. 对比：站立不动攻击时，不应触发范围伤害
5. 观察点：`KnightHammerEvents` 的暴击记录、高度加成、圆柱范围与眩晕

### 3. 附魔穿透（已由命令验证，可选复测）

用保护 IV 装备的僵尸对比三种箭，骑士箭与幻影箭应比普通箭造成更多伤害。

### 4. 幻影箭半重力（已由命令验证，可选复测）

高空平行射击，幻影箭应飞得更远、下坠更慢。


## 权杖 3D 显示的视觉验收步骤

1. 启动客户端，进入创造模式物品栏
2. 搜索 `twilight_dusk:burst_scepter`，**物品栏图标应为平面 2D 贴图**（`scepter_3d_gui` 默认 false）
3. 拿在手上，**第一/第三人称应显示有厚度的 3D 权杖**（`scepter_3d_world` 默认 true）
4. 丢到地上，掉落物应同样是 3D 模型
5. 打开 `config/twilight_dusk-common.toml`，把 `scepter_3d_gui` 改为 `true` 并重启客户端
6. 再次查看物品栏图标，**应变成 3D 模型**（不再是平面贴图）
7. 同样方式检查四把暮色权杖（`fortification_scepter` / `twilight_scepter` / `zombie_scepter` / `lifedrain_scepter`），需在暮色森林战利品中获取
8. 若 `scepter_retexture` 为 false，暮色权杖应保持暮色森林原版外观


## 审计修复（2026-12-03）

本轮以中文与长矛模型问题为线索做了全库复盘，修复了：中文本地化、长矛手持模型与贴图、7 张战利品表、`frost_conversion` 伤害类型、`freezing` 标签、20 个配方、3 个运行期解析失败的配方、Curios charm 与 Lootr containers 标签目录、炽铁修复材料、英文 tooltip、死亡保留标签。

验证：`runServer` 0 ERROR 且无数据解析错误；`runClient` 0 模型加载失败、0 缺失贴图、21 个 Mixin 注入。


## 当前验收状态

- P0 阻断项：已清零。
- `runServer`：真实启动通过，0 ERROR，数据解析错误为 0。
- `runClient`：模型加载失败为 0、缺失贴图为 0；`twilight_dusk.mixins.json` 声明 32 个 Mixin（22 公共 + 10 客户端），声明与文件一一对应（无悬空、无遗漏）。
- 结构：grave/library/cave 已在暮色森林维度用 RCON 定位，结构内部已探测到实体方块；`wildmancer_courtyard` 已通过运行时探针确认注册与放置（`placements=1`、`LandmarkGridPlacement`），探针随后删除。
- Lootr：Boss 箱已实机生成，`BossItems` 填充与权杖替换已验证。
- Curios：勋章属性已改用 9.5.1 的 `CURIO_ATTRIBUTE_MODIFIERS` 数据组件，佩戴后的属性面板已由真机确认正确。
- 长矛已由真实客户端确认：左键突刺有伤害、右键架矛可蓄力命中；「无投掷/无脱手」为原作设计（见 CONTENT-AUDIT 31）。
- 幻影装备死亡保留已由真机确认：死亡后四件装备留在背包，重生后 GUI 可见。
- 幻影骑士：手持武器外观已确认（主手为 `twilight_dusk:phantom_sword/axe/pickaxe`，`ItemInHandLayer` 正常挂载）；本体仅在冲锋阵型渲染属暮色森林自身行为，见 CONTENT-AUDIT 33。
- 发布：`v1.3.1-neoforge.1`（[Release](https://github.com/Kansamu216/Twilight-Dusk-NeoForge-1.21.1/releases/tag/v1.3.1-neoforge.1)），产物 `twilight_dusk-1.3.1-neoforge.1.jar`（sha256 `4897c31564f7d1a06aa1b8a39d1060e178799b6f5985e53cd787306a91578052`）。1.3.1 为 bug 修复版：娜迦鳞片挽具维度判断、塔灵飞行 AI 挽具倍率、庭院地图标记重复写入，详见 [UPSTREAM-FOLLOWUP-2026-12-05-BUGFIX.md](UPSTREAM-FOLLOWUP-2026-12-05-BUGFIX.md)。
- 上一版：`v1.3.0-neoforge.1`（[Release](https://github.com/Kansamu216/Twilight-Dusk-NeoForge-1.21.1/releases/tag/v1.3.0-neoforge.1)，sha256 `7f08a599e663c1d3860eaf129564598e93a8db5e6b174231a53fd353a9a23f45`）含荒芜法师、荒野法师庭院、发夹/废土/奖杯系统与庭院地图标记；`v1.2.0-neoforge.1` 见 [Release](https://github.com/Kansamu216/Twilight-Dusk-NeoForge-1.21.1/releases/tag/v1.2.0-neoforge.1)。
- 明确不迁移：药水瓶、骨灰盒、Charm（TF 1.21.1 已原生具备）、巫妖塔（TF 1.21.1 原生重写版，证据见 [LICH-TOWER-RESEARCH.md](LICH-TOWER-RESEARCH.md)）。


## 已知差异条目修复（2026-12-03）

- **已修复**：`dusk_frog` 自定义 Brain（`DuskFrogAi` + `dusk_frog_temptations` Sensor）、`WeatherFixEvents`、`ServerAdvancementManagerMixin`、眩晕效果图标、动画纹理 `.mcmeta`（实为误报，无缺失）
- **已修复**：幻影装备禁止消失/绑定诅咒（Mixin 拦截 `Enchantment#canEnchant` 与 `#isSupportedItem`，不覆盖原版附魔、不枚举物品）、`ConfigReloadEvents`（Forge 配置 API 差异大）
- **不迁移**：药水瓶、骨灰盒、Charm、`CasketFinalForm`（TF 原生已具备）
- **已迁移**：青蛙生物群系变种（`5addc7f`）
- **确认无需实现**：`ConfigReloadEvents`（NeoForge 1.21.1 自带 FileWatcher + ModConfigEvent.Reloading）
- **已迁移**：`DuskFrogAi`、`WeatherFixEvents`、`ServerAdvancementManagerMixin`、幻影装备诅咒限制（Mixin）

验证：`runServer` 0 ERROR、0 数据解析错误；`runClient` 0 模型失败、0 缺失贴图、22 个 Mixin 注入；青蛙携带自定义 Brain 可正常召唤（`Test passed, count: 2`）。
