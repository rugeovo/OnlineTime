---
title: Network Setup
id: network
order: 0
---

# Network Setup

Install OnlineTime on every participating server. Use one MySQL database and ensure the same player has the same UUID everywhere.

```yaml
database:
  enable: true
  host: db.example.com
  port: 3306
  user: onlinetime
  password: 'replace-me'
  database: minecraft_online
```

## Verify shared totals

1.  Record `%onlineTime_SS%` on the survival server.
2.  Switch to the lobby on the same day. Read again after its first sample and write.
3.  If the counter starts over, compare the actual databases and UUIDs. On separate machines, `localhost` may point to different databases.

Each server adds its own samples. A UUID online on two servers at once can accrue time on both.
