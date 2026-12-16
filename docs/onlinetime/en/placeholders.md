---
title: Placeholders
id: placeholders
order: 6
---

# Placeholders

Use `%onlineTime_<format>%` with the exact token case. All examples assume **9,480 seconds** online today.

| Placeholder | Output | Calculation |
| --- | --- | --- |
| `%onlineTime_HH%` | `2` | Whole hours |
| `%onlineTime_mm%` | `158` | Whole minutes |
| `%onlineTime_SS%` | `9480` | Raw seconds |
| `%onlineTime_HHh:mm%` | `2h:158` | Each token is replaced independently |

## How do I display 2 hours and 38 minutes?

All tokens are totals without padding or remainders. If the display plugin supports arithmetic, read `%onlineTime_SS%` and calculate the components as follows.

```text
hours = floor(seconds / 3600)
minutes = floor(seconds / 60) % 60
secondsLeft = seconds % 60
```

Check for the literal text `null` before doing arithmetic. To format values or build playtime reward menus, combine with [InterMenu `menu-js`](intermenu/en/scripting.md); see [Plugin Integrations](integrations.md).
