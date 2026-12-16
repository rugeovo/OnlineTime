---
title: Update Log
id: update-log
order: -1
---

# Update Log

## 1.0.0

*   Samples online players every 20 server ticks and groups seconds by Shanghai date.
*   Adds seconds in background batches and updates the placeholder cache after commit.
*   Creates or checks a unique player and date index on `onlineTime` at startup.

> **Upgrade tip** · Stop all servers sharing the database, back up the data and [check for duplicates](upgrade.md) before starting the new version.
