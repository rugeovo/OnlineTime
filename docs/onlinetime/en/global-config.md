---
title: Global Configuration
id: global-config
order: 5
---

# Global Configuration

`plugins/OnlineTime/config.yml` selects where time is stored. Restart after changes.

## Default configuration

```yaml
database:
  enable: true

  host: localhost

  port: 3306

  user: root

  password: your_password_here

  database: minecraft
```

| Setting | Purpose |
| --- | --- |
| `database.enable` | `true` selects MySQL, `false` selects `plugins/OnlineTime/data.db` |
| `host` / `port` | MySQL address and port, default `localhost:3306` |
| `user` / `password` | Credentials for a dedicated database account |
| `database.database` | Existing database name, default `minecraft` |

> **Note** · Records are still saved with `enable: false`. Changing storage does not copy old records. Back up the original database first.
