---
title: Introduction
id: intro
order: 0
---

# Introduction

![OnlineTime Poster](../poster.png)

**OnlineTime** tracks how long a player has been online today. Show total hours, minutes or seconds on a scoreboard, in [InterMenu](intermenu/en/intro.md) or anywhere that supports PlaceholderAPI.

## Example display

A player spends 20 minutes online in the morning and another 15 in the afternoon. Once both sessions are saved, this line shows “Online today: 35 minutes”.

```text
Online today: %onlineTime_mm% minutes
```

## Getting started

*   For one server, store records locally with [SQLite](global-config.md).
*   For a network, connect all servers to [one MySQL database](network.md).
*   For a 30-minute reward, check whether [total seconds](placeholders.md) have reached `1800`. Build the reward UI and claim guard with [InterMenu](intermenu/en/intro.md) and [InterData](interdata/en/intro.md); see [Plugin Integrations](integrations.md).
