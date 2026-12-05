# Twilight Dusk · NeoForge 1.21.1

[简体中文](#简体中文) | [English](#english)

[![Build](https://github.com/Kansamu216/Twilight-Dusk-NeoForge-1.21.1/actions/workflows/build.yml/badge.svg)](https://github.com/Kansamu216/Twilight-Dusk-NeoForge-1.21.1/actions/workflows/build.yml)

Twilight Dusk 是一个基于 Twilight Forest 的内容扩展项目。本仓库是 Minecraft 1.21.1 / NeoForge 移植版本。

## 简体中文

### 当前状态

核心内容已经迁移完成，并通过构建、专用服务端启动、客户端启动、数据加载、结构生成与多项战斗行为的运行期验证。
当前版本 `1.3.1-neoforge.1` 已发布，可在 [Releases](https://github.com/Kansamu216/Twilight-Dusk-NeoForge-1.21.1/releases/tag/v1.3.1-neoforge.1) 下载。

| 项目 | 版本 |
| --- | --- |
| Minecraft | 1.21.1 |
| NeoForge | 21.1.209 |
| Java | 21 |
| Twilight Forest | 4.7.3040 |
| Curios | 9.5.1+1.21.1 |
| Lootr | 1.21.1-1.11.38.127 |
| Jade | 15.10.2+neoforge |
| Mod ID | `twilight_dusk` |
| Mod 版本 | `1.3.1-neoforge.1` |

### 主要内容

- 暮光青蛙、蝌蚪、夕灵、湖鱼、水母、塔灵、哥布林德鲁伊、地牢史莱姆、忠诚阿白
- 13 种实体、实体生成、客户端模型和渲染器
- 骑士长矛、幻影长矛、骑士战锤、骑士箭、幻影骑士箭和炎爆弹
- 长矛蓄力、冲刺、击退、范围判定、客户端动画和自定义网络载荷
- 箭矢护甲穿透、附魔穿透和幻影箭半重力
- 5 枚勋章、时光怀表和 Curios 饰品槽
- Lootr Boss 宝箱与战利品填充
- Jade 高塔塔灵信息框插件
- 四个世界结构及其结构集、模板池和 NBT 模板（含荒野法师庭院与荒芜法师 Boss）
- 3D 权杖模型和任意角度模型加载器
- 炽铁工具、极寒冰镐、高塔摧毁者、娜迦弯刀、灵挽具和迷宫凝胶
- 荒芜法师、荒野弹、腐蚀效果与可佩戴的荒芜法师奖杯
- 废土之刃、荒芜崩坏者、锻铁、夕光水晶与两种材质灵挽具
- 荆棘发夹、水晶花发夹（魔法减伤/增伤与护甲穿透）
- 恐怖陶瓦、加冕地毯、绳索与邪恶刷怪笼等庭院方块
- 简体中文和英文语言文件

### 依赖

- The Twilight Forest
- Curios API
- Lootr（可选）
- Jade（可选）

药水瓶、骨灰盒和 Charm 使用 Twilight Forest 1.21.1 的原生实现，没有重复迁移。
巫妖塔同样直接使用 Twilight Forest 1.21.1 的原生重写版，本模组不提供巫妖塔结构副本。

### 安装

1. 安装 Minecraft 1.21.1 与 NeoForge 21.1.209（或更高版本）
2. 把 The Twilight Forest 和 Curios API 放入 `mods/`
3. 从 [Releases](https://github.com/Kansamu216/Twilight-Dusk-NeoForge-1.21.1/releases/tag/v1.3.1-neoforge.1) 下载 `twilight_dusk-1.3.1-neoforge.1.jar` 放入 `mods/`
4. 可选：放入 Lootr（Boss 宝箱独立掉落）或 Jade（塔灵信息框）

### 构建与运行

需要 JDK 21。

```bash
./gradlew build
./gradlew runClient
./gradlew runServer
```

构建产物位于 `build/libs/`。

### 1.3.1 修复

- **修复**：娜迦鳞片挽具在暮色森林维度不生效（维度判断误用了本模组命名空间）
- **修复**：塔灵飞行 AI 的自主移动漏乘挽具速度倍率；骑乘速度不再重复放大
- **修复**：魔法地图的庭院标记每 40 tick 重复写入，现仅在缺失时写入

### 1.3.0 更新

同步上游 Twilight Dusk（Forge 1.20.1）2026-12-05 的 5 个提交：

- **荒芜法师**：两阶段 Boss（施法/召唤 → 拔剑近战 + 随机传送），320 生命、魔法抗性、召唤上限、Boss 宝箱；配套荒野弹与腐蚀效果
- **荒野法师庭院**：新的暮色森林结构，含 16 向恐怖陶瓦、加冕地毯、绳索、邪恶刷怪笼等庭园方块；魔法地图上会标注庭院图标
- **发夹系统**：荆棘发夹（15% 护甲穿透）与水晶花发夹（魔法减伤/增伤、荆棘反伤），走 Curios 饰品槽
- **废土系列**：废土之刃、荒芜崩坏者（荆棘/树篱高速挖掘、蜘蛛网不减速）、锻铁、夕光水晶
- **荒芜法师奖杯**：可放置、可佩戴（头盔槽与 Curios 头饰槽），佩戴时隐藏原版头部
- **灵挽具重做**：雪原雪怪毛皮挽具在寒冷群系 +25% 速度，娜迦鳞片挽具在暮色森林/森林群系 +25%，塔灵生命与跟随范围同步上调
- **幻影骑士持矛**：新增持矛冲锋与近距离突刺行为

### 当前已知事项

- 长矛蓄力与突刺、幻影装备死亡保留、Curios 勋章属性已由真实客户端回归通过
- 幻影骑士平时只显示手中的武器，冲锋时才现出本体（Twilight Forest 自身行为，非本模组改动）
- 青蛙在 Twilight Forest 特定生物群系中的变种已经支持，需在游戏内观察贴图表现
- 权杖 3D 模型、结构生成（含荒野法师庭院）、Lootr Boss 宝箱和箭矢穿透已经完成运行期验证
- 巫妖塔直接使用 Twilight Forest 1.21.1 的原生重写版，本模组不提供替代实现
- 少量外围功能和非核心外观仍有版本差异

详细信息见 [docs/PORTING-STATUS.md](docs/PORTING-STATUS.md) 和 [docs/CONTENT-AUDIT.md](docs/CONTENT-AUDIT.md)。

### 许可证

Twilight Dusk 代码和元数据使用原项目的 [MIT License](LICENSE)。NeoForge 模板文件保留 [TEMPLATE_LICENSE.txt](TEMPLATE_LICENSE.txt) 中的许可说明。

---

## English

Twilight Dusk is an expansion project for Twilight Forest. This repository contains the Minecraft 1.21.1 / NeoForge port.

### Status

The core content has been migrated and verified through compilation, dedicated-server startup, client startup, data loading, structure generation checks, Lootr container tests, and combat runtime tests.

Version `1.3.1-neoforge.1` is released and available on [Releases](https://github.com/Kansamu216/Twilight-Dusk-NeoForge-1.21.1/releases/tag/v1.3.1-neoforge.1).

| Component | Version |
| --- | --- |
| Minecraft | 1.21.1 |
| NeoForge | 21.1.209 |
| Java | 21 |
| Twilight Forest | 4.7.3040 |
| Curios | 9.5.1+1.21.1 |
| Lootr | 1.21.1-1.11.38.127 |
| Jade | 15.10.2+neoforge |
| Mod ID | `twilight_dusk` |
| Mod version | `1.3.1-neoforge.1` |

### Included

- Dusk Frog, Dusk Tadpole, Sunset Elf, lake aquatics, Tower Spirit, Goblin Druid, Stronghold Slime and Loyal Abai
- Knight Spear, Phantom Knight Spear, Knight Hammer, Knight Arrows, Phantom Knight Arrows and Burst Bolt
- Spear charging, movement, attack range, knockback, client animations and custom networking
- Arrow armor penetration, enchantment penetration and Phantom Arrow half gravity
- Five medals, Time Watch and Curios integration
- Lootr Boss Chests and custom loot filling
- Jade integration for Tower Spirit information
- Four world structures with structure sets, template pools and NBT templates (including the Wildmancer Courtyard and its Deglus boss)
- 3D scepter models with arbitrary-angle geometry support
- Fiery tools, Frosty Pick, Tower Destroyer, Naga weapon, Spirit Harness and Maze Gel
- Deglus, Wildmancer Bolt, Corrosion effect and the wearable Deglus Trophy
- Wasteland Blade, Wasteland Destroyer, Forged Steel, Sunset Crystal and two material harnesses
- Thorny and Crystal Flower hairpins (magic resistance, magic damage bonus, armor penetration)
- Terrorcotta, Coronation Carpet, Rope and Sinister Spawner courtyard blocks
- Chinese and English localization

### Dependencies

- The Twilight Forest
- Curios API
- Lootr (optional)
- Jade (optional)

Potion flasks, keepsake caskets and charms use the native Twilight Forest 1.21.1 implementations.
The Lich Tower likewise uses the native Twilight Forest 1.21.1 revamp; this mod ships no duplicate tower structure.

### Installation

1. Install Minecraft 1.21.1 and NeoForge 21.1.209 (or newer)
2. Put The Twilight Forest and Curios API into `mods/`
3. Download `twilight_dusk-1.3.1-neoforge.1.jar` from [Releases](https://github.com/Kansamu216/Twilight-Dusk-NeoForge-1.21.1/releases/tag/v1.3.1-neoforge.1) and put it into `mods/`
4. Optional: add Lootr (independent Boss chest loot) or Jade (Tower Spirit info box)

### Build and run

Requires JDK 21.

```bash
./gradlew build
./gradlew runClient
./gradlew runServer
```

Build outputs are written to `build/libs/`.

### 1.3.1 Fixes

- **Fixed**: the Naga Scale harness had no speed bonus in the Twilight Forest (dimension check used this mod's namespace)
- **Fixed**: Tower Spirit flight AI ignored the harness speed multiplier; ridden speed is no longer double-scaled
- **Fixed**: the courtyard magic-map marker was rewritten every 40 ticks; it is now only written when missing

### 1.3.0 Changes

Syncs the five upstream Twilight Dusk (Forge 1.20.1) commits from 2026-12-05:

- **Deglus**: two-phase boss (casting/summoning → sword melee with random teleport), 320 HP, magic resistance, summon caps and a Boss chest; adds Wildmancer Bolt and the Corrosion effect
- **Wildmancer Courtyard**: a new Twilight Forest structure with 16-way terrorcotta, Coronation Carpet, Rope and Sinister Spawner decor; marked with its own icon on the magic map
- **Hairpins**: Thorny (15% armor penetration) and Crystal Flower (magic resistance, magic damage bonus, thorns), equipped through Curios
- **Wasteland set**: Wasteland Blade, Wasteland Destroyer (fast thorns/hedge breaking, no cobweb slowdown), Forged Steel, Sunset Crystal
- **Deglus Trophy**: placeable and wearable (helmet slot and Curios head slot), hides the vanilla head model while worn
- **Spirit Harness rework**: Alpha Yeti Fur harness gives +25% speed in cold biomes, Naga Scale harness in the Twilight Forest or forests; Tower Spirit health and follow range raised
- **Phantom Knight spear**: charge and close-range thrust behaviors

### Known items

- Spear charging and jab attacks, phantom equipment death retention and Curios medal attributes have been regression-tested on a real client
- Phantom Knights only show their held weapon while idle and reveal their body when charging (Twilight Forest behavior, not a port change)
- Dusk Frog variants are implemented for Twilight Forest biomes and should be visually checked in game
- 3D scepters, structure generation (including the Wildmancer Courtyard), Lootr Boss Chests and arrow penetration have been verified at runtime
- The Lich Tower uses the native Twilight Forest 1.21.1 revamp; this mod ships no replacement
- A small number of peripheral behaviors and visual details still differ across versions

See [docs/PORTING-STATUS.md](docs/PORTING-STATUS.md) and [docs/CONTENT-AUDIT.md](docs/CONTENT-AUDIT.md) for details.

### License

Twilight Dusk code and metadata use the original project's [MIT License](LICENSE). NeoForge template files retain the license in [TEMPLATE_LICENSE.txt](TEMPLATE_LICENSE.txt).
