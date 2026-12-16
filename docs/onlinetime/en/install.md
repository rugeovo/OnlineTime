---
title: Installation & Quick Start
id: install
order: 1
---

# Installation & Quick Start

## Installation

1.  Prepare a Bukkit-compatible server and PlaceholderAPI. The build targets the 1.21.4 API. Paper 1.21.4 with Java 21 is a starting point for testing.
2.  Stop the server and place `build/libs/OnlineTime-1.0.0.jar` in `plugins/`.
3.  Choose storage in `plugins/OnlineTime/config.yml`. MySQL is enabled by default and requires a real password. For a local setup, create this file before first start with the following contents.

```yaml
database:
  enable: false
```

4.  Start the server and check the console for connection or index errors.

## Verify counting

Join the server, wait a few seconds and run this command twice in game, about 10 seconds apart.

```text
/papi parse me %onlineTime_SS%
```

The second number should be larger. If you keep seeing `null`, see the [FAQ](faq.md).
