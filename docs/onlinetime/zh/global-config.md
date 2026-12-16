---
title: 全局配置
id: global-config
order: 5
---

# 全局配置

`plugins/OnlineTime/config.yml` 控制在线时长保存在哪里。修改后重启生效。

## 默认配置

```yaml
database:
  enable: true

  host: localhost

  port: 3306

  user: root

  password: your_password_here

  database: minecraft
```

| 字段 | 说明 |
| --- | --- |
| `database.enable` | `true` 使用 MySQL，`false` 使用 `plugins/OnlineTime/data.db` |
| `host` / `port` | MySQL 地址和端口，默认 `localhost:3306` |
| `user` / `password` | 数据库账号及密码，建议使用专用账号 |
| `database.database` | 提前创建好的库名，默认 `minecraft` |

> **注意**　`enable: false` 仍会保存记录。切换存储方式不会复制旧记录，切换前先备份原库。
