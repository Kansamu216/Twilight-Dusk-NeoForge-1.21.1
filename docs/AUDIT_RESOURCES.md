# Twilight-Dusk-neoforge-1211 资源一致性审计报告

- 审计对象：`/Users/a777/newwork/Twilight-Dusk-neoforge-1211`（NeoForge 1.21.1 移植版）
- 对照基准：`/Users/a777/newwork/Twilight-Dusk-audit`（原 Forge 1.20.1）
- 范围：lang JSON、注册名、模型 parent/texture、blockstate、recipes、sounds、Curios/Lootr 数据引用
- 方式：只读静态审计，未修改任何被审计文件、未提交

> 目录单复数说明：1.21.1 数据包目录已统一为单数（`recipe` / `tags/item` / `tags/block` / `structure` / `neoforge` / `curios/tags/item`），本仓库采用单数是**正确**的，对照库中 Forge 1.20.1 的复数（`recipes`/`items`/`blocks`/`structures`/`forge`/`curios/tags/items`）不可套用。此项不是缺陷。

---

## 一、总体结论

| 维度 | 结果 |
|---|---|
| 全部 JSON 可解析 | ✅ 无语法错误 |
| 物品 → `models/item/*.json` 覆盖 | ✅ 52 个注册物品（含 boss_chest）全部有模型 |
| 模型 parent 存在性 | ✅ 无悬空 parent |
| 模型 texture 存在性（twilight_dusk 命名空间） | ✅ 全部存在 |
| blockstate ↔ 注册方块 | ✅ 3 个方块全部有 blockstate |
| sounds.json ↔ 注册 SoundEvent | ✅ 22 个事件全部有定义，67 个 ogg 全部存在 |
| recipes 产物/材料命名空间 | ✅ 无未注册引用 |
| **缺失战利品表（loot table）** | ❌ 严重：全部缺失 |
| **缺失 `damage_type/frost_conversion.json`** | ❌ 严重：会触发注册表查找异常 |
| 敌方缺失英文本地化（tooltip 等） | ⚠️ 中：英文显示原始 key |
| 缺 `mob_effect` 图标纹理 | ⚠️ 中：眩晕效果无图标 |
| 部分标签为空/丢失 | ⚠️ 低-中 |

核心问题集中在 **战利品表整体缺失**、**伤害类型 frost_conversion 缺失** 和 **英文本地化缺口**，其余为可用性/一致性瑕疵。

---

## 二、详细问题清单（按严重度）

### P0 / 严重

#### 1. 战利品表（loot table）全部缺失
- **路径**：`src/main/resources/data/twilight_dusk/loot_tables/`（目录不存在）
- **对照**：`Twilight-Dusk-audit/.../data/twilight_dusk/loot_tables/` 下共有 7 张表：
  - `blocks/boss_chest.json`、`blocks/dried_tower_spirit.json`、`blocks/dusk_frogspawn.json`
  - `entities/goblin_druid.json`、`entities/stronghold_slime.json`、`entities/sunset_elf.json`、`entities/tower_spirit.json`
- **根因**：1.21.1 数据包中 loot table 目录名从 `loot_tables` 变为 `loot_table`（单数），但本移植版**两种都没有**，即完全没移植该目录。
- **影响**：
  - 3 个方块破坏后**不掉落自身**（dried_tower_spirit、dusk_frogspawn 无掉落；boss_chest 依赖 TL 自定义逻辑，但仍应补表）；
  - goblin_druid / stronghold_slime / sunset_elf / tower_spirit 被击杀**无任何掉落**；
  - 连带使 `loot_modifiers`（如 `alpha_yeti_bones`、`aurora_ice_heart` 等 add_item 修饰器依赖对应 loot_table 存在）在对本模组实体时也无表可挂。
- **修复建议**：在 `data/twilight_dusk/loot_table/blocks/*.json`、`.../entities/*.json`（1.21.1 单数 `loot_table`）重建这 7 张表，内容按对照库迁移。
- **可自动修复**：✅ 可由对照库批量迁移（改目录名 + 迁移 JSON）。

#### 2. 缺失 `damage_type/frost_conversion.json`
- **路径**：`src/main/resources/data/twilight_dusk/damage_type/`（目录不存在，`find` 无 `frost*` 命中）
- **引用点**：`src/main/java/github/gold_block/event/MedalEvents.java:28-29,80`
  ```java
  ResourceKey<DamageType> FROST_CONVERSION = ... ("twilight_dusk","frost_conversion");
  ...
  Holder<DamageType> holder = ...registryOrThrow(Registries.DAMAGE_TYPE).getHolderOrThrow(FROST_CONVERSION);
  ```
  每次极寒/炽热勋章把伤害转为 frost 伤害时调用 `getHolderOrThrow`，registry 中无此 damage_type 会抛 `IllegalStateException`（Registry 缺失），导致勋章触发即崩溃/刷错误。
- **对照**：`Twilight-Dusk-audit/.../data/twilight_dusk/damage_type/frost_conversion.json`：
  ```json
  {"message_id":"freeze","exhaustion":0.0,"scaling":"when_caused_by_living_non_player","effects":"freezing"}
  ```
- **修复建议**：新建 `data/twilight_dusk/damage_type/frost_conversion.json`，内容同上。
- **可自动修复**：✅

### P1 / 高

#### 3. `tags/damage_type/freezing.json` 为空，极寒抗性失效
- **路径**：`data/twilight_dusk/tags/damage_type/freezing.json` → `{"values":[]}`
- **引用**：`ModTags.FREEZING`（`MedalEvents.java:68` 判断 `source.is(ModTags.FREEZING)` 降低 70% 冰冻伤害）。
- **根因**：标签为空，`is(FREEZING)` 恒为 false，极寒勋章「受到的冰冻伤害降低 70%」功能**从不生效**。
- **修复建议**：把 `freezing` 标签填为实际的冰冻伤害类型，例如 `#minecraft:is_freezing` / `minecraft:freeze`（以及本模组 `twilight_dusk:frost_conversion`，如设计上算冰冻）。需确认设计意图。
- **可自动修复**：⚠️ 部分（需确认哪些伤害算 freezing）。

#### 4. 英文 `en_us.json` 缺失大量 `tooltip.*`（代码实际引用）
- **路径**：`src/main/resources/assets/twilight_dusk/lang/en_us.json`
- **根因**：`Tooltips.append`（`util/Tooltips.java:19,27,32`）使用 `tooltip.twilight_dusk.<item>.desc` 与 `tooltip.twilight_dusk.hold_shift`；这些 key 仅存在于 `zh_cn.json`，`en_us.json` 缺失。英文环境会直接显示原始 key 字符串。
- **缺失清单（en 缺，zh 有，且被代码使用）**：
  `tooltip.twilight_dusk.hold_shift`、`tooltip.twilight_dusk.{phantom_knight_spear,knight_spear,knight_arrow,phantom_knight_arrow,magic_sword,phantom_sword,phantom_pickaxe,phantom_axe,fiery_axe,fiery_shovel,medal,twilight_medal,frigid_medal,knight_medal,blazing_medal,time_watch,frosty_pick,naga_curved_sword,tower_destroyer,knight_hammer,fiery_scythe}.desc`
- **修复建议**：把上述 tooltip key 的英文文本补入 `en_us.json`（对照 zh 语义翻译）。
- **可自动修复**：⚠️ 需人工提供英文译文（结构可脚本化）。

#### 5. 缺失 `textures/mob_effect/dizziness.png`（眩晕效果无图标）
- **路径**：`assets/twilight_dusk/textures/mob_effect/dizziness.png`（`textures/mob_effect/` 目录不存在）
- **引用**：`ModEffects.DIZZINESS` 注册 `dizziness` 效果；1.21.1 效果图标读取 `textures/mob_effect/<id>.png`。
- **影响**：眩晕效果在 HUD/物品提示中图标缺失（显示为紫黑缺失纹理或空白）。
- **修复建议**：补充 `assets/twilight_dusk/textures/mob_effect/dizziness.png`（16×16）。
- **可自动修复**：❌ 需美术资源。

### P2 / 中

#### 6. `tags/item/kept_on_death.json` 为空，死亡不掉落失效
- **路径**：`data/twilight_dusk/tags/item/kept_on_death.json` → `{"values":[]}`
- **引用**：`ModTags.KEPT_ON_DEATH`（`PlayerEvents.java:30` 死亡时保留该标签物品）。
- **对照**：audit 版内容为 `phantom_sword / phantom_pickaxe / phantom_axe / phantom_knight_spear`。
- **影响**：tooltip 宣称「死亡时不会掉落」的幻影系武器**实际仍会掉落**。
- **修复建议**：填入 `twilight_dusk:phantom_sword`、`phantom_pickaxe`、`phantom_axe`、`phantom_knight_spear`。
- **可自动修复**：✅

#### 7. `enchantable/sweeping_edge` 标签未包含本模组武器
- **路径**：`data/twilight_dusk/tags/item/enchantable/sweeping_edge.json` 仅列原版 6 把剑；而 `data/minecraft/tags/item/swords.json` 已含 `knight_hammer/phantom_sword/magic_sword/naga_curved_sword`。
- **影响**：本模组的幻影剑/娜迦弯刀/魔法剑无法通过该标签获得横扫之刃（需按设计确认）；骑士战锤 tooltip 明确「无法附魔横扫之刃」，属预期。
- **修复建议**：若幻影剑/娜迦弯刀应可附魔横扫之刃，将其加入该标签（骑士战锤除外）。
- **可自动修复**：⚠️ 需确认设计。

#### 8. 缺失 Lootr 集成标签（对照库有，目标无）
- **对照库**：`data/lootr/tags/blocks/containers.json`、`data/lootr/tags/items/containers.json`（含 `twilight_dusk:boss_chest`）。
- **目标**：无 `data/lootr/` 目录。
- **影响**：Lootr 可能不把 boss_chest 识别为容器（打开后不生成独立战利品实例）。需确认当前是否走 TL 自己的实现（`twilightlootr`）而不再依赖 Lootr 标签；若是则仅信息级。
- **修复建议**：确认集成方式；若依赖 Lootr，则补 `data/lootr/tags/{block,item}/containers.json`（1.21 单数）。
- **可自动修复**：⚠️ 视集成决定。

### P3 / 低（清理项，不影响运行）

#### 9. 孤立英文缺失 key（zh 有、en 无、但代码未引用）
- `curios.identifier.medal`、`curios.modifiers.medal`：Curios 9.x 已改为数据组件，`grep` 无引用；zh 中的保留为历史遗留。
- `twilight_dusk.flask.empty`、`twilight_dusk.flask.empty_hint`：本移植无药水瓶物品，`grep` 无引用，属历史遗留（可删除）。
- `structure.twilight_dusk.{cave,grave,library}`：zh 有、en 无；结构名本地化，建议补英文或删除。
- `item.twilight_dusk.maze_gel`（仅 zh）：**未在 Java 注册**，孤立 key，建议删除。

#### 10. 孤立模型文件（非缺陷，供确认）
`models/item/` 下无对应注册物品的模型（供 `parent`/`separate_transforms` 或未启用功能使用，勿误删）：
`burst_scepter_3d`、`fortification_scepter(_3d)`、`lifedrain_scepter(_3d)`、`twilight_scepter(_3d)`、`zombie_scepter(_3d)`、`scepter_3d_base`、`spear_in_hand`、`knight_spear_in_hand/inventory`、`phantom_knight_spear_in_hand/inventory`。
其中 `*_scepter` 系列为**未注册的权杖**（仅 `burst_scepter` 注册），如计划弃用可清理；`spear_in_hand`/`*_in_hand`/`*_inventory` 被注册的矛模型 parent 引用，属正常。

#### 11. 孤立数据标签 `has_structure/dusk_ruins.json`
- 路径：`data/twilight_dusk/tags/worldgen/biome/has_structure/dusk_ruins.json`
- 无任何 structure JSON 引用 `has_structure/dusk_ruins`（cave/grave/library 各自用同名标签）。属无害残留。

---

## 三、逐项核查通过的部分（证据）

1. **物品注册 → 模型覆盖**：`ModItems.java` 共注册 52 项（含 16 色挽具、5 勋章、双矛、箭头、刷怪蛋、tadpole 桶、boss_chest 经 TL 注册），逐一对应 `models/item/<name>.json`，无缺失。
2. **模型 parent**：`dried_tower_spirit.json → block/dried_tower_spirit_0`、矛模型 `separate_transforms` 引用 `*_in_hand`/`*_inventory` 均在库。
3. **纹理**：脚本穷举 `models/**` 中所有 `twilight_dusk:` 纹理引用，`.png` 全部存在（含 `knight_spear_handheld`、`phantom_knight_spear_handheld`、`scepter_3d_base`、全部 `dried_ghast_hydration_{0..3}_*`、16 色 harness）。
4. **blockstate**：`dried_tower_spirit`（4 stage × 4 facing=16 变体）、`dusk_frogspawn`、`boss_chest` 齐全，引用的 block model 均存在。
5. **sounds.json**：22 个事件全部有定义；`sounds/**/*.ogg` 67 个文件全部存在，引用路径（去命名空间后）全部命中；注册的 22 个 SoundEvent 全部在 sounds.json 中有条目（字幕键亦齐全）。
6. **recipes**：22 个配方产物/材料命名空间均为已注册物品（含 `twilight_dusk:phantom_ingot`、`spirit_harness_dye` 自定义类型），无悬空引用。
7. **结构**：`worldgen/structure/{cave,grave,library}.json` 引用 `twilight_dusk:ruins`（已注册）、`has_structure/*` 标签、`template_pool` 与 `structures/*.nbt`（3 个 nbt 全部存在）、`structure_set` 引用 `twilight_dusk:medium_hill_frequency`（已注册）均完整。
8. **Curios**：`curios/slots/medal.json`、`curios/entities/medal.json`、`curios/tags/item/medal.json`（列 5 勋章）一致；`itemGroup`/`curios.identifier.medal` 有定义。
9. **loot_modifiers**：10 个 JSON 的 `type`（`add_item`/`yeti_bones`/`lich_sword`/`tower_destroyer_replace`/`fiery_tool_smelting`/`frosty_pick_ice`）全部在 `ModLootModifiers.java` 注册；`data/neoforge/loot_modifiers/global_loot_modifiers.json` 的 10 条 entries 与目录内文件一一对应，无缺漏、无多余。
10. **语言完整性**：`zh_cn.json`(121 键) 覆盖了对照库全部 zh 键（0 缺失），且 `en_us.json`(93 键) 的块/物品/实体 key 与注册名全部对应（BlockItem 走 `block.*`，正确）。

---

## 四、可自动修复清单（脚本可批量完成）

| # | 问题 | 动作 |
|---|---|---|
| A1 | 战利品表缺失（7 张） | 从 audit 复制 `loot_tables/**` → 目标 `data/twilight_dusk/loot_table/**`（改单数目录） |
| A2 | `damage_type/frost_conversion.json` 缺失 | 新建文件，写入 audit 同内容 |
| A3 | `kept_on_death` 标签为空 | 写入 4 个幻影武器 id |
| A4 | `freezing` 标签为空 | 填入冰冻来源（需先确认 `#minecraft:is_freezing` / `minecraft:freeze` / `twilight_dusk:frost_conversion`） |
| A5 | en_us 缺 tooltip.* key | 按 zh 结构生成英文条目（需人工译文） |
| A6 | `maze_gel` / `flask.*` 孤立 key 清理 | 从 zh 删除（确认无引用后） |
| A7 | `dusk_ruins` 孤立标签 | 确认无引用后可删 |

**需人工/美术**：`textures/mob_effect/dizziness.png` 图标；en tooltip 英文译文；freezing 语义确认；sweeping_edge / Lootr 设计确认。

---

## 五、复现方式

审计脚本：`/Users/a777/newwork/audit_resources.py`（静态扫描注册名、模型 parent/texture、blockstate、lang、sounds、recipes 交叉引用）。
运行：`python3 /Users/a777/newwork/audit_resources.py`
