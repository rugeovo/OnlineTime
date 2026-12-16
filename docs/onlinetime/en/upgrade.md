---
title: Storage & Upgrades
id: upgrade
order: 1
---

# Storage & Upgrades

In `onlineTime`, `uuid` and `time` identify one player and day. `time` is the Shanghai date, for example `2026-12-15`. `second` holds the daily total in seconds.

## Upgrading

1.  Stop all old instances sharing the database and back it up.
2.  Run this read-only query on the existing table.

```sql
SELECT uuid, time, COUNT(*) AS row_count
FROM onlineTime
GROUP BY uuid, time
HAVING COUNT(*) > 1;
```

3.  If rows appear, check whether they represent separate intervals or duplicate copies. Summing copies inflates totals. Once each player has one row per day, start one upgraded instance to create the unique index.
4.  Verify the index and existing totals before starting the remaining servers.
