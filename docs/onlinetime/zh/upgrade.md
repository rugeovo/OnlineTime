---
title: 数据表与升级
id: upgrade
order: 1
---

# 数据表与升级

`onlineTime` 表按 `uuid` 和 `time` 定位玩家某一天的记录。`time` 为上海日期，例如 `2026-12-15`，`second` 为当天累计秒数。

## 从旧版升级

1.  停止所有共用该库的旧实例，备份数据库。
2.  在已有表上执行以下只读查询。

```sql
SELECT uuid, time, COUNT(*) AS row_count
FROM onlineTime
GROUP BY uuid, time
HAVING COUNT(*) > 1;
```

3.  如果有结果，先核实重复行代表独立时段还是重复副本。直接相加可能多算。确认每人每天只有一行后，再启动一个新版实例建立唯一索引。
4.  确认无索引错误并核对旧记录，再启动其余子服。
