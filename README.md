<h3 style="font-size: 24px" align="center">系列 I · 第三幕</h3>
<h1 style="font-size: 32px; font-weight: bold" align="center">MK-AutoReplant</h1>

<p align="center">一个 MC 服务器插件，用于在服务器自动收获农作物，**适用于高版本**</p>

---

最低适用版本: **1.16.5**

---

# 使用方法

对**成熟的农作物右键**即可自动完成**收割 + 再次种植**的操作

没有任何配置文件，即装即用

## 行为细节

- 右手右键成熟作物（`Ageable` 且 `age == maximumAge`）触发
- 掉落通过 `Block#getDrops(主手物品)` 走原版掉落表，**时运 / 精准采集等附魔会正常生效**
- 同一格直接重种回 `age = 0`，不额外掉落、不重复
- 潜行状态不影响判定，但避免对工具使用造成误触
- 触发时服务端拦截了这次交互（`PlayerInteractEvent` 取消），不会再把方块右键掉

## 更新记录

- **VoidLand V0 Beta.1**：修复右键成熟作物时崩溃（`IllegalArgumentException: Cannot spawn an entity for org.bukkit.entity.Item`）；掉落改用 `dropItemNaturally` 走原版掉落；补 `Ageable` 判定与空值保护。
