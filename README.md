<h3 style="font-size: 24px" align="center">系列 I · 第三幕</h3>
<h1 style="font-size: 32px; font-weight: bold" align="center">MK-AutoReplant</h1>

<p align="center">一个 MC 服务器插件，用于在服务器自动收获农作物，**适用于高版本**</p>

---

最低适用版本: **1.16.5**

版本: **VoidLand V0 Beta.1**

---

# 使用方法

​	对**成熟的农作物右键**即可自动完成**收割 + 再次种植**的操作

​	没有任何配置文件，即装即用

---

# ChangeLog

## VoidLand V0 Beta.1

- 修复右键成熟作物时崩溃：IllegalArgumentException: Cannot spawn an entity for org.bukkit.entity.Item
- 掉落改为走原版掉落表（Block#getDrops(主手) + dropItemNaturally），时运 / 精准采集等附魔会正常生效
- 补 Ageable 判定与空值保护，不再对非成熟作物或非作物方块强转出错
- 右键交互触发后取消原事件，避免方块被再次右键破坏
- 触发时播放作物收获音效
