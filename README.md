# Twilight Dusk · NeoForge 1.21.1

[简体中文](#简体中文) | [English](#english)

[![Build](https://github.com/Kansamu216/Twilight-Dusk-NeoForge-1.21.1/actions/workflows/build.yml/badge.svg)](https://github.com/Kansamu216/Twilight-Dusk-NeoForge-1.21.1/actions/workflows/build.yml)

这是 [Twilight Dusk](https://github.com/goldblock01/Twilight-Dusk) 的 Minecraft 1.21.1 / NeoForge 移植项目。
原项目基于 Forge 1.20.1。本分支 `port/neoforge-1.21.1` 是当前 NeoForge 移植主线。

## 简体中文

### 当前状态

项目已完成主要内容迁移，当前约 **99%**，处于发布候选阶段。核心代码已经通过编译、服务器启动、客户端启动和多项运行期验证。仍有少量需要真人操作确认的功能，以及若干非阻断的外观和兼容差异。

| 项目 | 版本 / 状态 |
| --- | --- |
| Minecraft | 1.21.1 |
| NeoForge | 21.1.209 |
| Java | 21 |
| Twilight Forest | 4.7.3040（CurseMaven 文件 ID `6368480`） |
| Curios | 9.5.1+1.21.1 |
| Lootr | 1.21.1-1.11.38.127 |
| Jade | 15.10.2+neoforge（编译期可选依赖） |
| Mod ID | `twilight_dusk` |
| Mod 版本 | `1.2.0-neoforge.1` |

`twilight_dusk-1.2fix4.jar` 是原项目 Forge 1.20.1 的历史构建，不是本项目的 NeoForge 产物。原项目对应 commit 为 `677192a`，上游之后还有未发布提交。本项目的构建版本以 `gradle.properties` 和 `port/neoforge-1.21.1` 分支为准。

### 已完成内容

- NeoForge ModDevGradle 工程、Java 21 工具链和 GitHub Actions 构建
- 方块、物品、实体、效果、音效、创造模式标签页和配置注册
- 13 种实体及其属性、生成放置、客户端模型和渲染器
- 暮光青蛙、蝌蚪、夕灵、湖鱼、水母、塔灵、哥布林德鲁伊、地牢史莱姆、忠诚阿白
- 失水塔灵四阶段方块与塔灵幼体孵化
- 16 色灵挽具、染色配方、骑乘与发射器装备行为
- 骑士箭、幻影骑士箭、炎爆弹
- 骑士战锤的下落加成、范围伤害和眩晕
- 骑士长矛、幻影长矛、蓄力冲刺、击退抑制、准星距离、动画和自定义网络载荷
- 骑士箭护甲穿透、附魔穿透和幻影箭半重力
- 幻影骑士武器替换、巫妖武器替换、勋章战斗效果和死亡保留
- 5 枚勋章、时光怀表和 Curios `medal` 槽位
- Lootr Boss 宝箱、战利品填充、权杖替换和自定义 Boss 箱贴图
- Jade 高塔塔灵信息框插件
- 3 个世界结构（grave、library、cave）、结构集、模板池、NBT 和地标放置
- 6 个全局战利品修饰器和 10 条战利品配置
- 炽铁工具、极寒冰镐、高塔摧毁者、娜迦弯刀等物品行为
- 迷宫凝胶 `twilight_dusk:maze_gel`
  - 这是 Twilight Dusk 自有物品
  - TF 1.21.1 没有 `maze_gel` 或 `maze_slime_ball`
  - 暮光青蛙击杀迷宫史莱姆时额外掉落 1–2 个，TF 原生 `minecraft:slime_ball` 仍照常掉落
- 权杖 3D 模型、任意角度旋转几何加载器、GUI/世界双模型切换
- 简体中文语言文件和完整英文界面键

### 运行期验证

已实际执行并通过：

- `./gradlew compileJava --no-configuration-cache`
- `./gradlew runServer`
  - 服务器输出 `Done`
  - 0 个 ERROR
  - 0 个数据包解析错误
- `./gradlew runClient`
  - 0 个模型加载失败
  - 0 个缺失贴图
  - 22 个 Twilight Dusk Mixin 注入
- 结构定位
  - `twilight_dusk:grave`
  - `twilight_dusk:library`
  - `twilight_dusk:cave`
- Lootr Boss 箱实际生成与填充
- 箭矢护甲穿透和附魔穿透
- 幻影箭半重力
- 战锤范围伤害与眩晕
- 死亡保留完整流程
- 幻影装备熔炼链和工具修复材料
- 迷宫凝胶实际掉落

### 仍需人工确认

这些项目需要真实玩家输入或客户端观察，FakePlayer 和 RCON 无法完全替代：

- 长矛蓄力时移动、冲刺、左键突刺入口和命中反馈
- Curios 勋章佩戴后的属性面板数值
- 幻影骑士实际手持武器外观
- 真实玩家死亡重生后的保留物品观察
- 权杖在物品栏、第一人称、第三人称和掉落物中的视觉效果

### 已知差异与未迁移内容

- 药水瓶、骨灰盒、Charm 不重复迁移，因为 Twilight Forest 1.21.1 已提供原生实现
- `FreeRotationModel` 与权杖 3D 显示已经迁移，不再是阻塞项
- `CasketFinalForm` 不迁移，因为它只服务已由 TF 原生覆盖的骨灰盒逻辑
- `dusk_frog` 自定义 Brain 已迁移（`DuskFrogAi`），但生物群系变种（swamp/lake/labyrinth）仍未迁移
- `WeatherFixEvents`、`ServerAdvancementManagerMixin` 已迁移；`ConfigReloadEvents`（配置热重载）仍未迁移
- 幻影装备诅咒限制已通过 Mixin 实现（附魔台 / 铁砧 / 命令 / 直接写入四条路径）
- 部分动画纹理元数据仍缺少（`.png.mcmeta`），眩晕效果图标已补回
- 地标抽选逻辑在本模组中重建，升级 Twilight Forest 时需要同步权重表和特殊槽位规则

详细审计、验证证据和剩余风险见：

- [移植状态](docs/PORTING-STATUS.md)
- [内容审计](docs/CONTENT-AUDIT.md)
- [提交约定](docs/COMMIT-CONVENTION.md)

### 构建与运行

需要 JDK 21。

```bash
./gradlew build
./gradlew compileJava
./gradlew runClient
./gradlew runServer
./gradlew runData
```

开发运行时若需要下载依赖，可以清空失效代理参数：

```bash
./gradlew runServer -Dhttp.proxyHost= -Dhttps.proxyHost=
```

构建产物位于 `build/libs/`。

### 目录结构

```text
src/main/java/github/gold_block/
├── TwilightDusk.java          主入口和注册
├── Config.java                NeoForge 配置
├── entity/                    实体
├── item/                      物品
├── event/                     NeoForge 事件
├── mixin/                     Mixin 注入
├── network/                   NeoForge 自定义载荷
├── registry/                  注册表
├── twilightlootr/             Lootr 联动
└── worldgen/                  世界生成

src/main/resources/
├── assets/twilight_dusk/      模型、纹理、音效、语言
├── data/twilight_dusk/        配方、战利品、标签、结构数据
├── data/curios/               Curios 标签
├── data/lootr/                Lootr 标签
└── META-INF/                  NeoForge 元数据模板
```

### 开发约定

提交信息使用中文，格式为「类别：动作 + 范围」。

```text
移植：迁移骑士长矛
修复：修正幻影箭重力
资源：补充权杖三维模型
文档：更新迁移状态
构建：升级 NeoForge 版本
```

完整规则见 [docs/COMMIT-CONVENTION.md](docs/COMMIT-CONVENTION.md)。

### 许可证

- Twilight Dusk 代码和元数据沿用原项目 MIT License，见 [LICENSE](LICENSE)
- NeoForge MDK 模板文件保留原始许可，见 [TEMPLATE_LICENSE.txt](TEMPLATE_LICENSE.txt)
- Minecraft、NeoForge、Twilight Forest、Curios、Lootr、Jade 及其他依赖归各自作者所有

---

## English

Twilight Dusk is a Minecraft 1.21.1 / NeoForge port of the original Forge 1.20.1 project.

### Current status

The port is at approximately **99% completion** and is in release-candidate condition. The core content has been migrated and verified through Java compilation, dedicated-server startup, client startup, data loading, structure location, Lootr container generation, arrow damage tests, and world-generation checks.

| Component | Version / status |
| --- | --- |
| Minecraft | 1.21.1 |
| NeoForge | 21.1.209 |
| Java | 21 |
| Twilight Forest | 4.7.3040, CurseMaven file `6368480` |
| Curios | 9.5.1+1.21.1 |
| Lootr | 1.21.1-1.11.38.127 |
| Jade | 15.10.2+neoforge, compile-time optional |
| Mod ID | `twilight_dusk` |
| Mod version | `1.2.0-neoforge.1` |

The file `twilight_dusk-1.2fix4.jar` is the original Forge 1.20.1 build from upstream commit `677192a`. It is not a NeoForge 1.21.1 build. This branch is the authoritative NeoForge port.

### Implemented

- NeoForge ModDevGradle project with Java 21 and GitHub Actions
- Blocks, items, entities, effects, sounds, creative tab and configuration
- Entity attributes, spawn placements, client models and renderers
- Tower Spirit, Dusk Frog, Dusk Tadpole, Sunset Elf, lake aquatics, Goblin Druid, Stronghold Slime and Loyal Abai
- Knight Hammer, Knight Spear, Phantom Knight Spear, Knight Arrows and Burst Bolt
- Spear networking, charging, movement, hit feedback and rendering
- Arrow armor/enchantment penetration and Phantom Arrow half gravity
- Medal combat effects, Curios slots, Time Watch and death preservation
- Lootr Boss Chests and custom Boss Chest rendering
- Jade Tower Spirit integration
- Three world structures with structure sets, template pools and NBT templates
- Global loot modifiers and NeoForge data-driven loot configuration
- Fiery tools, Frosty Pick, Tower Destroyer and Naga weapon behavior
- Twilight Dusk's own `maze_gel` item and frog kill drop
- Chinese localization and the `free_rotation` 3D model loader

### Verification

The following checks have been run successfully:

```text
./gradlew compileJava --no-configuration-cache    BUILD SUCCESSFUL
./gradlew runServer                              Done, 0 ERROR
./gradlew runClient                              0 model errors, 0 missing textures
JSON validation                                  all files valid
GitHub Actions                                   passing
```

The three Twilight Dusk structures were located in the Twilight Forest dimension. Lootr Boss Chest contents were observed at runtime, including the Burst Scepter replacement. Arrow armor penetration, enchantment penetration, Phantom Arrow gravity, Hammer area damage and stun, death preservation, and Maze Gel drops were tested through server-side runtime commands.

### Remaining manual checks

The remaining checks require a real client and player input:

- Charging and attacking with the Knight Spear
- Wearing medals and observing Curios attribute values
- Observing Phantom Knight weapon replacement
- Observing death preservation with a real player
- Visually checking the 3D scepters in GUI, first person, third person and as dropped items

### Build

Use JDK 21:

```bash
./gradlew build
./gradlew runClient
./gradlew runServer
```

### License

Twilight Dusk code and metadata use the original project's [MIT License](LICENSE). MDK template files retain [TEMPLATE_LICENSE.txt](TEMPLATE_LICENSE.txt).
