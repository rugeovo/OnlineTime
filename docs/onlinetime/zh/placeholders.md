---
title: 占位符
id: placeholders
order: 6
---

# 占位符

格式为 `%onlineTime_<格式字符串>%`。请保留大小写。以下示例均假设玩家今天已在线 **9480 秒**。

| 占位符 | 输出 | 计算方式 |
| --- | --- | --- |
| `%onlineTime_HH%` | `2` | 总秒数除以 3600，取整数 |
| `%onlineTime_mm%` | `158` | 总秒数除以 60，取整数 |
| `%onlineTime_SS%` | `9480` | 原始总秒数 |
| `%onlineTime_HH时mm分%` | `2时158分` | 两个字段分别替换 |

## 如何显示 2 小时 38 分钟？

内置字段都表示累计值，没有自动补零或取余。若显示插件支持运算，可读取 `%onlineTime_SS%` 后按以下公式计算。

```text
hours = floor(seconds / 3600)
minutes = floor(seconds / 60) % 60
secondsLeft = seconds % 60
```

先判断返回值是否为 `null`，等有数字后再参与运算。在菜单中进行换算或搭建在线领奖界面时，可配合 [InterMenu `menu-js`](intermenu/zh/scripting.md)，详见[插件联动](integrations.md)。
