---
title: 命令
id: commands
order: 3
---

# 命令

OnlineTime 启动后自动计时，当前版本没有注册自己的查询、清零或重载命令。下面的测试命令由 PlaceholderAPI 提供。

| 游戏内命令 | 查看内容 |
| --- | --- |
| `/papi parse me %onlineTime_SS%` | 今日累计秒数，适合核对计时 |
| `/papi parse me %onlineTime_mm%` | 今日累计整分钟 |
| `/papi parse me %onlineTime_HH%` | 今日累计整小时 |

`me` 指执行命令的玩家。修改数据库配置后重启服务器，重新解析占位符不会切换数据库。
