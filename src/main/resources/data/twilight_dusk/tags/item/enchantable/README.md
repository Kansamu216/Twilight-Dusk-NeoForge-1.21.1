# 骑士战锤附魔支持（1.21.1）数据文件说明

本目录下与骑士战锤附魔相关的数据文件及其缘由，供后续升级复核。**不要**在
`docs/PORTING-STATUS.md` / `docs/CONTENT-AUDIT.md` 之外另建冲突文档；本 README
用于记录覆盖原版定义时的出处与升级复核点。

## 背景

1.21.1 起，附魔能否用于某物品由附魔定义里的 `supported_items` 标签决定（不再有
Forge 的 `canApplyAtEnchantingTable` / `isBookEnchantable` 钩子）。原项目（Forge
1.20.1）行为是：骑士战锤可正常获得剑类附魔，**唯一**被排除的是横扫之刃
（`minecraft:sweeping_edge`）。

## 涉及文件

### 1. `data/minecraft/tags/item/swords.json`（新增，追加）

把 `twilight_dusk:knight_hammer` 加入 `#minecraft:swords`。1.21.1 中该标签被
`#minecraft:enchantable/sword`、`#minecraft:enchantable/sharp_weapon`、
`#minecraft:enchantable/durability` 引用，因此战锤即可获得：
锋利、亡灵杀手、节肢杀手、火焰附加、击退、抢夺、耐久、经验修补，以及经
`#minecraft:enchantable/sword` 传入的横扫之刃（后者见第 2、3 项处理）。

### 2. `data/minecraft/enchantment/sweeping_edge.json`（新增，覆盖原版定义）

内容为 **1.21.1 原版 `data/minecraft/enchantment/sweeping_edge.json` 的逐字复制**，
唯一改动是把 `supported_items` 从 `#minecraft:enchantable/sword` 换成
`#twilight_dusk:enchantable/sweeping_edge`。其余字段（`anvil_cost`、`effects`、
`min_cost`/`max_cost`、`max_level`、`weight`、`slots`、`description`）全部与原版
一致，保证花费、效果、权重、等级均不丢失。

- 原版出处：Minecraft Java 1.21.1 客户端 jar 内
  `data/minecraft/enchantment/sweeping_edge.json`。
- 覆盖机制：模组资源以数据包形式在**原版内置数据包之后**加载，同一注册表键
  （`minecraft:sweeping_edge`）后加载者覆盖前者，属标准数据包覆盖（参考
  Minecraft Wiki「Data pack」与 MC-128825）。enchantment 为数据包注册表，
  不存在静态注册表的“重复键报错”，覆盖是合法的。

### 3. `data/twilight_dusk/tags/item/enchantable/sweeping_edge.json`（新增）

自定义标签，作为第 2 项里 `sweeping_edge` 的 `supported_items`。显式列出 1.21.1
原版的 6 把剑（木/石/铁/金/钻石/下界合金），**不含** `twilight_dusk:knight_hammer`。
这样横扫之刃仍对所有原版剑可用，但战锤拿不到，与原项目一致。

## 升级到更高 MC / NeoForge 时需复核

1. **原版 `sweeping_edge` 定义是否变化**：重新从目标版本 jar 的
   `data/minecraft/enchantment/sweeping_edge.json` 比对，确认 `effects`
   （尤其 `minecraft:player.sweeping_damage_ratio` 属性名）、`anvil_cost`、
   `min_cost`/`max_cost`、`max_level`、`weight`、`slots`、`description` 无变化，
   否则本覆盖文件需同步更新。注意更高版本曾把 `attribute` 从
   `minecraft:player.sweeping_damage_ratio` 改为 `minecraft:sweeping_damage_ratio`，
   且 `supported_items` 可能改为 `#minecraft:enchantable/sweeping`——务必以目标
   版本实际文件为准。
2. **原版剑列表变化**：若目标版本新增/改动原版剑物品，第 3 项的自定义标签需同步，
   否则新剑将被排除在横扫之刃之外。
3. **标签 `!排除语法`**：1.21.1 原版**不支持**标签条目 `!id` 排除语法（该语法由
   Tag Exclusion 模组/后续版本提供）。若升级后原版支持排除语法，可把第 3 项改成
   `["#minecraft:enchantable/sword", "!twilight_dusk:knight_hammer"]` 以降低维护
   成本。
4. **`#minecraft:swords` 的其它引用**：确认目标版本除附魔标签外，是否还有其它逻辑
   读取 `#minecraft:swords`，避免把战锤误当剑处理。
5. **其它模组剑**：`phantom_sword` / `magic_sword` / `naga_curved_sword` 目前都
   不在任何剑类标签中（拿不到剑附魔）。本次改动**仅**针对骑士战锤，未处理它们；
   如需一并修复请另开任务。
