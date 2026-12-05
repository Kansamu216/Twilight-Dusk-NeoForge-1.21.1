Twilight Forest 的内容扩展，已移植到 **Minecraft 1.21.1 / NeoForge**。

## 适配版本

| 组件 | 版本 |
| --- | --- |
| Minecraft | 1.21.1 |
| NeoForge | 21.1.209 或更高 |
| Java | 21 |
| The Twilight Forest | 4.7.x（`[4.7,5)`） |
| Curios API | 9.5.1+1.21.1（`[9.5,10)`） |
| Lootr | 可选 |
| Jade | 可选 |

## 本次新增（同步上游 2026-12-05 的 5 个提交）

**荒芜法师与荒野法师庭院**

- **荒芜法师（Deglus）**：两阶段 Boss。一阶段漂浮施法、召唤爪牙；二阶段拔剑近战、随机传送。320 生命、魔法伤害抗性、召唤上限（一阶段 12 / 二阶段 8）、定期治疗德鲁伊，死亡时生成 Lootr Boss 宝箱
- **荒野弹（Wildmancer Bolt）**：无重力法术弹，命中附加腐蚀与中毒（安装 Goety 时改用酸液剧毒）
- **腐蚀（Corrosion）**：-2 护甲的减益效果
- **荒野法师庭院**：暮色森林新结构，含 16 向恐怖陶瓦、加冕地毯、绳索、邪恶刷怪笼等庭园方块；魔法地图上会显示专属图标
- **荒芜法师奖杯**：可放置（16 向旋转）、可佩戴（头盔槽与 Curios 头饰槽），佩戴时隐藏原版头部

**发夹与废土装备**

- **荆棘发夹**：佩戴者造成伤害时无视 15% 护甲减伤，并反弹部分伤害
- **水晶花发夹**：魔法减伤与魔法增伤
- **废土之刃 / 荒芜崩坏者**：荒芜崩坏者挖掘荆棘与树篱提速 1600% 并保证完整掉落，在蜘蛛网中不被减速，站在树篱旁不会被刺伤
- **锻铁 / 夕光水晶**：新的合成材料，锻铁可由破坏者工具在高炉中熔炼

**灵挽具重做**

- **雪原雪怪毛皮挽具**：寒冷生物群系内飞行速度 +25%
- **娜迦鳞片挽具**：暮色森林维度或森林群系内飞行速度 +25%
- 高塔乐魂生命 20 → 30、跟随范围 16 → 64、成年体高度 4.0 → 5.0
- 16 色挽具保留兼容

**幻影骑士持矛**

- 持矛冲锋时保持 2.2 格站位、举矛蓄力，接触或扫掠命中即突刺（20 tick 冷却）

## 验证

- 构建通过；专用服务端 `Done`、0 ERROR；客户端到主界面，模型与纹理缺失 0、0 ERROR
- 32 个 Mixin（22 公共 + 10 客户端），声明与文件一一对应
- 荒野法师庭院结构已在暮色森林维度验证注册与放置；魔法地图装饰类型注册成功

## 说明

- 长矛是「架矛冲锋」武器：按住右键把矛架平，靠冲刺速度撞出伤害；它不是投掷武器
- 幻影骑士平时只显示随身武器、冲锋时才现出本体，这是 Twilight Forest 自身行为，不是本模组的改动
- 药水瓶、骨灰盒、Charm **以及巫妖塔** 均使用 Twilight Forest 1.21.1 的原生实现，本模组不重复实现
- 完整的验证记录与已知差异见仓库 `docs/` 目录

## 许可

代码与元数据使用 MIT。**资源文件（纹理、模型、音效）使用 CC BY-NC-SA 4.0**，见 `ASSET_LICENSE`。
移植自 GoldBlock 的原项目 [Twilight Dusk](https://github.com/goldblock01/Twilight-Dusk)，
代码与资源版权归原作者；感谢 Twilight Forest 团队与 Curios、Lootr、Jade 的维护者。

---

**English**

Twilight Dusk, ported to Minecraft 1.21.1 / NeoForge. Requires The Twilight Forest 4.7.x and Curios API 9.5.x;
Lootr and Jade are optional.

This release syncs five upstream commits and adds the **Deglus** two-phase boss with the Wildmancer Courtyard
structure (plus a magic-map icon for it), the **Wasteland** tool set and hairpin curios, the wearable
**Deglus Trophy**, a rework of the **Spirit Harness** (Alpha Yeti Fur / Naga Scale variants with biome speed bonuses),
and **Phantom Knight spear** charge attacks. The Lich Tower keeps using the native Twilight Forest 1.21.1 revamp —
this mod ships no replacement.

Code is MIT licensed; assets are CC BY-NC-SA 4.0. Ported from GoldBlock's Twilight Dusk.
