---
title: Features
id: features
order: 2
---

# Features

## When does a new day start?

The date changes at midnight in `Asia/Shanghai`. Players can stay connected. Previous records remain stored while placeholders switch to the new date.

## Does idle time count?

Yes. Every 20 server ticks each player on the online list gains one second. Movement, chat and AFK status are ignored. At a steady 10 TPS, one counted second takes about two real seconds.

## Why can the display lag?

The writer waits about one second after a batch finishes before processing the next. Placeholders read the last committed daily total. Slow writes or scoreboard refreshes may make the counter jump.
