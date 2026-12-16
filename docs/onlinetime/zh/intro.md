---
title: 简介
id: intro
order: 0
---

# 简介

![OnlineTime 海报](../poster.png)

**OnlineTime** 统计玩家今天在 Minecraft 服务器里在线了多久。您可以把当天累计的小时、分钟或秒数放在计分板、[InterMenu 菜单](intermenu/zh/intro.md)或其他支持 PlaceholderAPI 的位置。

## 显示效果

假设玩家今天上午在线 20 分钟，下午又在线 15 分钟。两次记录都提交后，下面这行文字会显示“今日在线 35 分钟”。

```text
今日在线 %onlineTime_mm% 分钟
```

## 从哪里开始？

*   单服可用 [SQLite](global-config.md) 保存到本地文件。
*   群组服可让各子服连接[同一个 MySQL 库](network.md)。
*   需要判断是否满 30 分钟时，读取[总秒数](placeholders.md)，达到 `1800` 即满足时长条件。奖励界面与领取防重可配合 [InterMenu](intermenu/zh/intro.md) 与 [InterData](interdata/zh/intro.md) 完成，详见[插件联动](integrations.md)。
