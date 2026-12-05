# 上游跟进记录：2026-12-05 23:00（bug 排查）

## 一、上游是否又有更新

| 对象 | 结论 |
| --- | --- |
| `goldblock01/Twilight-Dusk`（1.20.1 原项目） | **无新提交**。`refs/heads/main` 仍是 `aa2ccda`，与本项目上次同步点完全一致 |
| `goldblock01/Twilight-Dusk` PR #1 | 是本项目当初的 1.21.1 移植 bootstrap PR（作者 Kansamu216，已 closed），不是新的修复 |
| `TeamTwilight/twilightforest` 1.21.1 分支 | 有后续修复提交，最新为 2026-11-04 `Fix roots blocking further root placement` |
| 本项目依赖的 TF jar | `4.7.3040`（2025-03-30 构建），**不含**上述后续修复 |

TF 1.21.1 分支上近期与本模组内容相关的修复（均为 TF 自身问题）：

- `9892452` 2026-11-04 Fix roots blocking further root placement
- `9e40a75` 2026-10-13 Roped bridge removes stairwell banisters in Lich Tower
- `9125ee8` 2026-10-13 Fix Curios dep

结论：**原项目没有新修复需要跟进**；TF 侧修复属于上游依赖自身，要获得需升级到 4.8 开发线（`mod_version=4.8`），API 变动大，本轮不做。

## 二、对本项目代码的 bug 审计

按「上游逻辑等价性」逐项核对，并对自己新写的代码做审查，发现并修复 3 处问题：

### 1. 【严重】娜迦鳞片挽具在暮色森林维度永不生效

`TowerSpirit#harnessSpeedScale` 里把暮色森林维度写成了 `TwilightDusk.id("twilight_forest")`，
即 `twilight_dusk:twilight_forest`，而实际维度是 `twilightforest:twilight_forest`，比较恒为 false。
只剩 `BiomeTags.IS_FOREST` 兜底，而暮色森林的森林群系并不都在原版 `#minecraft:is_forest` 里，
导致该挽具在它最该生效的维度里不加成。

修复：改用 TF 官方常量 `twilightforest.init.TFDimension.DIMENSION_KEY`。
同时把 `MagicMapCourtyardEvents` 中硬编码的维度 key 也换成同一常量。

### 2. 【中】飞行 AI 的加速路径漏乘挽具倍率

上游 1.20.1 有 **两处** 使用 `harnessSpeedScale()`：

- `moveRelative(... * harnessSpeedScale())`
- `setDeltaMovement(... step.scale(FLYING_SPEED * 5 / 3 * harnessSpeedScale()))`

本轮之前只移植了第一处，飞行 AI 自主移动（`SpiritMoveControl`）那条路径没乘，导致挽具加速只在骑乘时生效。
修复：补上第二处。

同时把 `getRiddenSpeed` 改回不乘倍率 —— 上游此处本就没有，之前的写法会让骑乘速度被重复放大。

### 3. 【轻】地图标记每 40 tick 重复写入

`CourtyardMapMarkers#addMarkers` 原实现每次扫描都会调用 `addTFDecoration`，即使同一位置已存在标记，
每次都会触发 `MapItemSavedData#setDirty` 与同步包。地图上本只需要一个庭院图标。

修复：写入前先遍历 `data.getDecorations()` 判断同类型装饰是否已存在，已存在直接返回。

## 三、核对通过（未发现偏差）

| 项 | 结论 |
| --- | --- |
| `Deglus` 属性 | 320 生命 / 6 护甲 / 8 攻击 / 40 跟随 / 0.6 击退抗性，与上游一致；配置项覆盖同上 |
| 召唤上限 | `summonCap()` 一阶段 12 / 二阶段 8，`countSummons()` 以 48 格 AABB + `TwilightDuskSummon` 标记统计，与上游逐字一致 |
| 召唤标记 | `SUMMON_TAG` 写入/读取点（3 处）与上游一致 |
| `DeglusSummonGoal` / `DeglusCastGoal` | 与上游逐字一致（仅注释差异） |
| `WastelandDestroyerItem` | 仅 1.21 的 `isCorrectToolForDrops(ItemStack, BlockState)` 适配差异，逻辑一致 |
| `HairpinEvents` | 仅事件 API 适配（`LivingHurtEvent` → `LivingIncomingDamageEvent` + 伤害容器），数值与判定一致 |
| `HairpinItem` | 属性改由 Curios `CURIO_ATTRIBUTE_MODIFIERS` 数据组件承载（1.21 要求），语义等价 |
| Mixin 声明 | 32 条（22 公共 + 10 客户端），与文件一一对应 |
| 数据引用 | 16 色挽具、材质挽具、战利品表、配方引用均能在注册表或 TF 物品中找到 |

## 四、验证

| 检查 | 结果 |
| --- | --- |
| `./gradlew build` | 通过 |
| `./gradlew runServer` | `Done (4.176s)`，0 ERROR |
| `./gradlew runClient` | 到主界面，模型缺失 0，0 ERROR |

## 五、后续建议

1. 本轮修复随 `1.3.1` 发布（仅修 bug，无新内容）
2. 若要跟进 TF 4.8 开发线的修复，建议单开一轮做依赖升级评估（`Structure` / 地标 / 地图体系都可能变动）
3. 挽具加成目前只在「骑乘 moveRelative」与「飞行 AI」两条路径生效，与原项目一致；如果希望站立的塔灵也受加成，需要另提需求
