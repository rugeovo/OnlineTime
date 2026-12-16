---
title: Plugin Integrations
id: integrations
order: 7
---

# Plugin Integrations

**OnlineTime** focuses strictly on daily playtime tracking and exposes totals through [Placeholders](placeholders.md) without built-in reward menus or claim records. Pair it with **[InterMenu](intermenu/en/intro.md)** for the UI layer and **[InterData](interdata/en/intro.md)** for claim persistence (see [InterMenu Plugin Integrations](intermenu/en/integrations.md) for the suite overview).

## Connecting to InterMenu (Playtime Display & Reward Menus)

*   **Display totals directly**: Place `%onlineTime_HH%`, `%onlineTime_mm%`, or `%onlineTime_SS%` inside [InterMenu Menu Configuration](intermenu/en/menu-config.md) icon names or lore.
*   **Format hours and minutes**: Built-in tokens return cumulative values; to show hours and minutes separately, parse `%onlineTime_SS%` inside `menu-js` (see [InterMenu Scripting & Advanced Usage](intermenu/en/scripting.md)) using the formula in [Placeholders](placeholders.md) after checking for `null`.
*   **Gate reward tiers**: Check `%onlineTime_SS%` against your target seconds (such as `1800` for 30 minutes) in sub-icon `condition` expressions to switch icons between locked and claimable states.

## Pairing with InterData (Tracking Daily Claims)

Checking `%onlineTime_SS%` alone does not prevent repeat claims on the same day. In your InterMenu claim action, call [InterData Kether actions](interdata/en/scripting.md) (such as `idata create player <key> boolean true ttl 1d` or a date-scoped key) to guard each tier, and read [InterData Placeholders](interdata/en/placeholders.md) to show the claimed state (see [InterData Plugin Integrations](interdata/en/integrations.md)).
