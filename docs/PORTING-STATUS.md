# Twilight-Dusk 1.21.1 NeoForge 移植状态

## 当前基线

- Minecraft：1.21.1
- NeoForge：21.1.209
- Java：21
- Twilight Forest：4.8.x，依赖版本需在首次可用构建后以实际发布文件锁定
- 源码来源：Forge 1.20.1，commit `de671826ef7b5d2bc168925d41eb70ba692f0094`

## 已完成

- 从官方 NeoForge ModDevGradle MDK 建立独立工程
- 模组 ID 改为 `twilight_dusk`
- 模组入口改为 NeoForge 1.21.1 注入构造器
- `neoforge.mods.toml` 改为 NeoForge 依赖格式
- 保留 MIT 许可和原作者信息
- 建立 NeoForge 配置类
- 建立核心注册入口
- 迁移基础方块注册：`dried_tower_spirit`、`dusk_frogspawn`
- 迁移基础物品注册：六种材料和掉落物
- 迁移基础音效注册入口
- 迁移基础创造模式标签页
- 添加基础英文语言键
- 添加暮光青蛙和暮光蝌蚪的最小 NeoForge 实体注册壳
- 添加暮光青蛙和蝌蚪的 NeoForge 属性与生成事件入口

## 尚未完成

- 运行构建和客户端启动。当前环境没有可用 Java Runtime，`./gradlew tasks --no-daemon` 尚未执行成功
- Twilight Forest 依赖的最终 CurseMaven 文件 ID 尚未锁定
- 物品模型、方块状态、纹理、音频文件和数据包尚未迁移
- 实体 AI、变种、成长逻辑、Boss、结构、网络、Loot、渲染和 Mixin 尚未迁移
- Curios、Lootr、Jade、JEI 依赖尚未加入

## 本批次范围

本批次只建立可独立验证的基础注册和实体类型壳，不恢复 Forge 旧实现，也不声明任何游戏功能已完成。方块当前使用 NeoForge 基础方块行为；青蛙和蝌蚪当前只完成 EntityType 与构造器壳，Brain、变种、属性、生成规则、成长逻辑和客户端 renderer 将在后续批次迁移。

## 下一步

1. 在 Java 21 环境运行 `./gradlew tasks`、`./gradlew build` 和 `./gradlew runClient`。
2. 补齐基础物品模型、方块状态、纹理和音效资源。
3. 锁定 Twilight Forest 4.8.3345 实际依赖坐标并加入开发运行环境。
4. 迁移实体注册和属性，不引入 Boss、Lootr 或 Mixin。
