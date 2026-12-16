---
title: Commands
id: commands
order: 3
---

# Commands

OnlineTime starts counting automatically. This version registers no query, reset or reload commands. PlaceholderAPI supplies the following test commands.

| In-game command | Result |
| --- | --- |
| `/papi parse me %onlineTime_SS%` | Total seconds today, useful for testing |
| `/papi parse me %onlineTime_mm%` | Whole minutes today |
| `/papi parse me %onlineTime_HH%` | Whole hours today |

`me` refers to the player running the command. Restart after database changes. Parsing a placeholder again leaves the connection unchanged.
