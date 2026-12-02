# 暮色森林：黄昏 · NeoForge 1.21.1 移植

[English](#english) | 简体中文

> Twilight Dusk 的 Minecraft 1.21.1 / NeoForge 移植工作仓库。
> 原项目：[goldblock01/Twilight-Dusk](https://github.com/goldblock01/Twilight-Dusk)（Forge 1.20.1）

[![Build](https://github.com/Kansamu216/Twilight-Dusk-NeoForge-1.21.1/actions/workflows/build.yml/badge.svg)](https://github.com/Kansamu216/Twilight-Dusk-NeoForge-1.21.1/actions/workflows/build.yml)

---

## 项目状态

**当前处于移植开发早期，不是可发布版本。**

本仓库正在把原 Forge 1.20.1 项目逐模块迁移到 Minecraft 1.21.1 NeoForge。
迁移采用「先骨架、再内容、最后深度联动」的顺序，每个批次都必须通过 CI 编译验证。

| 项目 | 版本 |
| --- | --- |
| Minecraft | 1.21.1 |
| NeoForge | 21.1.209 |
| Java | 21 |
| Twilight Forest | 4.8.x |
| Mod ID | `twilight_dusk` |
| Mod 版本 | `1.2.0-neoforge.1` |

## 已完成

- NeoForge ModDevGradle 工程、Gradle Wrapper、Java 21 工具链
- `neoforge.mods.toml` 元数据、MIT 许可与原作者署名
- 主入口与 NeoForge 事件总线注册
- 配置骨架
- 基础方块注册：`dried_tower_spirit`、`dusk_frogspawn`
- 基础物品注册：6 种材料/掉落物
- 基础音效注册与 6 个矛音效资源
- 创造模式标签页
- 基础资源：物品模型、方块状态、方块模型、物品纹理
- 重复内容整理：剔除与暮色森林 `maze_slime_ball` 重复的 `maze_gel`；蛙卵保持 Twilight Dusk 自有孵化逻辑
- 刷怪蛋与原版 `SpawnEggItem`、蝌蚪桶与原版 `MobBucketItem` 落地
- `dried_tower_spirit` 四阶段方块逻辑与完整资源（28 纹理 / 4 阶段模型）
- 暮光青蛙击杀迷宫史莱姆掉落暮色森林迷宫史莱姆球
- 已排查并排除对暮色森林 1.21.1 内容的重复实现（药水瓶、骨灰盒、幻影骑士渲染、炽铁点燃、wip 标签）
- 4 个生物群系生成修饰器（青蛙、夕灵、暮光深湖水生生物）
- 湖鱼与水母的实体标签（含水生、蝾螈猎目标、本模组分组）
- 失水方块第 4 阶段：孵化高塔乐魂幼体（闭环已接通）
- 高塔乐魂实体：飞行 AI、四人挽具骑乘、幼体成长
- 16 色灵挽具与染色配方
- 地牢史莱姆、忠诚的阿白、哥布林德鲁伊
- 骑士箭、幻影骑士箭、炎爆弹三种投射物
- **13 种实体已全部迁移完成**
- 物品 A 组：幻影剑/镐/斧、役法之刃、娜迦弯刀、炎爆权杖
- 物品 B 组：极寒冰镐、高塔摧毁者
- 骑士战锤：暴击下落加成、圆柱范围伤害与眩晕
- 骑士箭穿透：护甲 40%/50%、附魔 10%/15%，幻影箭半重力
- Curios 联动：5 枚勋章与时光怀表（自定义 medal 槽位）
- 1.21.1 工具材质体系（`SimpleTier` + `attributes(...)`）
- 实体注册：`dusk_frog`、`dusk_tadpole`、`small_black_carp`、`glow_cod`、`jellyfish`、`sunset_elf`
- 实体属性注册与生成放置注册（NeoForge 1.21.1 事件）
- 暮光蝌蚪：自定义成长逻辑 + Brain/AI
- 暮光青蛙：繁殖产出暮光蝌蚪
- 夕灵：四种外观变种、禁用物品交互
- 湖鱼与水母：禁用水桶捕捉、水中生成判定

## 尚未完成


- 暮光青蛙自定义 Brain/AI（需要先建立自有物品标签与 Sensor）
- 青蛙变种（swamp / lake / labyrinth）与 Twilight Forest 生物群系判定
- 战斗系统、Boss 强化、结构、世界生成
- Lootr / Curios / Jade / JEI 兼容
- 客户端渲染器、模型、GUI
- 全部 Mixin 迁移

详细状态见 [docs/PORTING-STATUS.md](docs/PORTING-STATUS.md)，
与暮色森林 1.21.1 的重复内容对照见 [docs/CONTENT-AUDIT.md](docs/CONTENT-AUDIT.md)。

## 构建

需要 **JDK 21**。

```bash
./gradlew build          # 编译并打包
./gradlew runClient      # 启动开发客户端
./gradlew runServer      # 启动开发服务端
./gradlew runData        # 运行数据生成
```

产物位于 `build/libs/`。

## 目录结构

```text
src/main/java/github/gold_block/
├── TwilightDusk.java          主入口
├── Config.java                NeoForge 配置
├── entity/                    实体实现
├── event/                     NeoForge 事件注册
└── registry/                  DeferredRegister 注册表
src/main/resources/
├── assets/twilight_dusk/      模型、纹理、音效、语言文件
└── templates/META-INF/        neoforge.mods.toml 模板
```

## 参与开发

提交信息使用中文，格式为「类别：动作 + 范围」，例如：

```text
移植：注册萤火虫实体
修复：修正蝌蚪成长计时
资源：补充幻影骑士剑模型
文档：更新移植状态
构建：升级 NeoForge 版本
```

完整约定见 [docs/COMMIT-CONVENTION.md](docs/COMMIT-CONVENTION.md)。

## 许可证

- 本移植工程的 Twilight Dusk 代码与元数据沿用原项目的 **MIT License**，见 [LICENSE](LICENSE)。
- 来自 NeoForge MDK 模板的文件保留其原始许可，见 [TEMPLATE_LICENSE.txt](TEMPLATE_LICENSE.txt)。
- Minecraft、NeoForge、The Twilight Forest 及其他依赖归各自作者所有。

---

## English

This repository is the **Minecraft 1.21.1 / NeoForge** port workspace of
[Twilight Dusk](https://github.com/goldblock01/Twilight-Dusk), a Twilight Forest expansion.

**Status: early-stage port, not a release.**

Done: NeoForge ModDevGradle bootstrap, mod metadata, entrypoint, config,
base blocks/items/sounds, creative tab, base resources, `dusk_frog` and
`dusk_tadpole` entity registration, entity attributes and spawn placements,
and tadpole growth logic — all verified by GitHub Actions.

Not done: entity AI, frog variants, remaining entities and projectiles,
combat, bosses, structures, Lootr/Curios/Jade/JEI integration, client
renderers, and mixins.

Build with JDK 21:

```bash
./gradlew build
```

Licensed under the original project's [MIT License](LICENSE);
MDK template files retain [TEMPLATE_LICENSE.txt](TEMPLATE_LICENSE.txt).
