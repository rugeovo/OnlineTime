# OnlineTime - Minecraft 玩家在线时长统计插件

按上海时区统计 Minecraft 玩家每日在线时长，支持 PlaceholderAPI 和群组服共享数据库。

[![Minecraft](https://img.shields.io/badge/Minecraft-1.12.2--1.21.4-green.svg)](https://www.minecraft.net/)
[![License](https://img.shields.io/badge/License-Custom-blue.svg)](./LICENSE)
[![Platform](https://img.shields.io/badge/Platform-Bukkit%20%7C%20Spigot%20%7C%20Paper-orange.svg)](https://papermc.io/)

## 🎯 核心功能

### 1. 实时统计
- 每 20 个服务器 tick 为在线玩家累计一秒
- 数据库批量写入在独立线程执行

### 2. 占位符支持
通过 PlaceholderAPI 在任意位置使用：

```
%onlineTime_HH时%         → "2时"
%onlineTime_mm分%         → "158分"
%onlineTime_SS秒%         → "9480秒"
%onlineTime_HH时mm分%     → "2时158分"
```

**可用字段：**
- `HH` - 总小时数
- `mm` - 总分钟数
- `SS` - 总秒数

**注意：** `mm` 是总分钟数，不是"小时的余数"。例如 9480 秒 = 2 小时 = 158 分钟。

### 3. 数据持久化
- 支持 MySQL/MariaDB 和本地 SQLite 持久化存储
- 重启后继续累计已提交的当日记录
- 群组服自动数据同步

---

## 设计与升级

主线程采样在线玩家，数据库线程按玩家和日期批量提交增量。占位符读取已提交的当日数据。升级已有安装时，参阅[设计与升级说明](DESIGN.md)。详细配置见[使用指南](USAGE.md)。

## 🌐 群组服支持

### 工作原理

```
机器 A
├── 生存服 (端口 25565) → OnlineTime → MySQL
├── 创造服 (端口 25566) → OnlineTime → MySQL
└── 小游戏 (端口 25567) → OnlineTime → MySQL
         ↓          ↓          ↓
    同一个 MySQL 数据库（数据共享）
```

**关键特性：**
- 玩家在任意子服的在线时间都会累计到同一个数据库
- 所有子服共享同一份玩家在线时长数据
- 玩家在子服间切换后会继续累计，显示随成功提交更新

**配置要点：**
1. 所有子服安装 OnlineTime 插件
2. 所有子服连接到**同一个数据库**
3. 确保数据库配置完全一致（host、database、user、password）

---

## 🛠 开发与构建

### 编译项目
```bash
./gradlew build
```

### 生成插件
编译后的插件位于：`build/libs/OnlineTime-1.0.0.jar`

### 开发环境
- JDK 17 或更高版本（Gradle 9 运行要求）
- Gradle 9.8.2（使用项目自带 Wrapper）

---

## 🤝 贡献指南

欢迎提交 Issue 和 Pull Request！

### 开发规范
- 遵循 Kotlin 代码风格
- 保持代码简洁（避免过度工程）
- 提交前运行 `./gradlew build` 确保编译通过
- 提交信息格式：`type: description`

### 设计哲学
> **"Simplicity is prerequisite for reliability."**
> *— Edsger W. Dijkstra*

本项目遵循极简主义：
- 只解决真实存在的问题
- 不添加"可能需要"的功能
- 每一行代码都必须有明确的价值

---
