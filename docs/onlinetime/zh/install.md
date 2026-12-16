---
title: 安装与快速开始
id: install
order: 1
---

# 安装与快速开始

## 安装步骤

1.  准备 Bukkit 兼容服务端和 PlaceholderAPI。项目使用 1.21.4 接口编译，可先用 Paper 1.21.4 和 Java 21 验证。
2.  停服后将 `build/libs/OnlineTime-1.0.0.jar` 放入 `plugins/`。
3.  在 `plugins/OnlineTime/config.yml` 中选择存储方式。默认启用 MySQL，示例密码需要替换。单服可在第一次启动前创建这个文件，填入以下内容。

```yaml
database:
  enable: false
```

4.  启动服务器，检查控制台是否有数据库连接或索引错误。

## 验证计时

玩家进服后等待几秒，在游戏内执行两次以下命令，两次间隔约 10 秒。

```text
/papi parse me %onlineTime_SS%
```

第二次的数字应大于第一次。如果仍为 `null`，请查看[常见问题](faq.md)。
