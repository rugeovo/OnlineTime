---
title: 插件联动
id: integrations
order: 7
---

# 插件联动

**OnlineTime** 专注每日在线时长统计并通过[占位符](placeholders.md)对外提供数据，本身不内置奖励菜单或领取记录。推荐以 **[InterMenu](intermenu/zh/intro.md)** 作为展示与交互入口，搭配 **[InterData](interdata/zh/intro.md)** 完成完整的每日在线奖励流程（总览见 [InterMenu 生态整合与插件联动](intermenu/zh/integrations.md)）。

## 接入 InterMenu（在线时长展示与领奖菜单）

*   **直接展示累计时长**：在 [InterMenu 菜单配置](intermenu/zh/menu-config.md) 的图标标题或 Lore 中写入 `%onlineTime_HH%`、`%onlineTime_mm%`、`%onlineTime_SS%`。
*   **格式化「小时 / 分钟」**：内置字段返回累计值，需要在菜单中拆分为「X 小时 Y 分钟」时，可在 [InterMenu 脚本与高级用法](intermenu/zh/scripting.md) 的 `menu-js` 中读取 `%onlineTime_SS%` 后按[占位符](placeholders.md)中的公式换算（注意先判断是否为 `null`）。
*   **条件判断档位**：在子图标 `condition` 中判断 `%onlineTime_SS%` 是否达到目标秒数（例如 30 分钟对应 `1800`），驱动图标在「未达标」与「可领取」状态之间自动切换。

## 搭配 InterData（记录每日领取状态）

仅判断 `%onlineTime_SS%` 无法阻止玩家在同一天重复领奖。推荐在 InterMenu 的领奖动作中调用 [InterData Kether 动作](interdata/zh/scripting.md)（如 `idata create player <键名> boolean true ttl 1d` 或按日期区分键名）写入领取记录，并用 [InterData 占位符](interdata/zh/placeholders.md) 展示「已领取」状态（参见 [InterData 插件联动](interdata/zh/integrations.md)）。
