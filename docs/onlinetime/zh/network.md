---
title: 群组服配置
id: network
order: 0
---

# 群组服配置

在每个需要计时的子服安装 OnlineTime，并连接同一个 MySQL 库。请确保同一玩家在每个子服的 UUID 一致。

```yaml
database:
  enable: true
  host: db.example.com
  port: 3306
  user: onlinetime
  password: 'replace-me'
  database: minecraft_online
```

## 验证跨服累计

1.  在生存服用 `%onlineTime_SS%` 记录当前秒数。
2.  同一天切换到大厅，等待大厅完成一次采样和写入，再次读取。
3.  若从头计时，检查两服连接的实际库名和玩家 UUID。不同机器上的 `localhost` 可能指向不同数据库。

各服分别累加本服采样。若同一 UUID 同时出现在两服的在线列表，两边都会计时。
