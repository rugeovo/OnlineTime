---
title: FAQ
id: faq
order: 7
---

# FAQ

## Why do I see null?

A join, midnight rollover or delayed commit can leave the daily cache empty. Stay online and retry after a few seconds. Check database logs if the problem persists. Use the database for offline history.

## Why is the placeholder displayed literally?

Try `/papi parse me %onlineTime_SS%` in game. If it returns a number, check placeholder support in the display plugin. Otherwise check the startup logs for both plugins.

## Are failed writes retried?

*   `Retrying pending samples` means pending increments returned to memory. Restore connectivity promptly.
*   `Database commit outcome is unknown` means the batch may already have committed. It will not be replayed. Check the database.
*   Shutdown waits up to five seconds for confirmation. If records remain unsaved, retain the logs and check daily totals.
