Twilight Forest 的内容扩展，已移植到 **Minecraft 1.21.1 / NeoForge**。

**1.3.1 为 bug 修复版**，建议从 1.3.0 升级。

## 修复内容

- **修复**：娜迦鳞片挽具在暮色森林维度不生效。原判断误用了本模组命名空间（`twilight_dusk:twilight_forest`），改为 Twilight Forest 的维度常量
- **修复**：塔灵飞行 AI 的自主移动漏乘挽具速度倍率，挽具加成此前只在骑乘时生效；同时骑乘速度不再重复放大
- **修复**：魔法地图的庭院标记每 40 tick 重复写入，现仅在缺失时写入，避免地图数据频繁落盘与同步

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

## 安装

1. 安装 Minecraft 1.21.1 与 NeoForge 21.1.209+
2. 把 The Twilight Forest、Curios API 和本文件放入 `mods/`
3. 可选：放入 Lootr（Boss 宝箱独立掉落）或 Jade（塔灵信息框）

## 1.3.0 主要内容（若从 1.2.0 升级）

- **荒芜法师（Deglus）**：两阶段 Boss，施法/召唤 → 拔剑近战 + 随机传送；配套荒野弹与腐蚀效果
- **荒野法师庭院**：暮色森林新结构，含恐怖陶瓦、加冕地毯、绳索、邪恶刷怪笼，魔法地图显示专属图标
- **发夹**：荆棘（15% 护甲穿透）与水晶花（魔法减伤/增伤、荆棘反伤）
- **废土系列**：废土之刃、荒芜崩坏者、锻铁、夕光水晶
- **荒芜法师奖杯**：可放置、可佩戴，佩戴时隐藏原版头部
- **灵挽具重做**：雪怪毛皮（寒冷 +25%）与娜迦鳞片（暮色森林/森林 +25%）两种材质
- **幻影骑士持矛**：冲锋保持站位并突刺

## 说明

- 长矛是「架矛冲锋」武器，不是投掷武器
- 巫妖塔、药水瓶、骨灰盒与 Charm 使用 Twilight Forest 1.21.1 的原生实现，本模组不重复实现
- 本轮核对了 1.20.1 上游仓库：`main` 无新提交（仍是 `aa2ccda`），因此没有需要跟进的上游修复；
  Twilight Forest 本体在 1.21.1 分支有后续修复，但需升级到 4.8 开发线才能获得，本轮未做
- 验证与已知差异见仓库 `docs/` 目录

## 许可

代码与元数据使用 MIT。**资源文件使用 CC BY-NC-SA 4.0**，见 `ASSET_LICENSE`。
移植自 GoldBlock 的原项目 [Twilight Dusk](https://github.com/goldblock01/Twilight-Dusk)。

---

**English**

Twilight Dusk, ported to Minecraft 1.21.1 / NeoForge. Requires The Twilight Forest 4.7.x and Curios API 9.5.x;
Lootr and Jade are optional.

**1.3.1 is a bug-fix release** and is recommended over 1.3.0:

- Fixed the Naga Scale harness having no speed bonus in the Twilight Forest (the dimension check used this mod's namespace)
- Fixed the Tower Spirit flight AI ignoring the harness speed multiplier, and removed double-scaling of ridden speed
- Fixed the courtyard magic-map marker being rewritten every 40 ticks

The upstream 1.20.1 repository has no newer commits (`main` is still `aa2ccda`), so there were no upstream fixes
to follow; Twilight Forest itself has later fixes on its 1.21.1 branch that would require the 4.8 development line.

Code is MIT licensed; assets are CC BY-NC-SA 4.0. Ported from GoldBlock's Twilight Dusk.
