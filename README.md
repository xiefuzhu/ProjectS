# ProjectS

个人长期编程与工程实践学习仓库，采用单仓库（Monorepo）结构按阶段/主题持续记录练习代码与项目演进。

## 目录结构

| 目录 | 说明 |
| --- | --- |
| `halfMVP/` | Java 帧处理早期原型（`Frame`、`PixelFrame`、灰度/镜像/异常处理器与帧存储） |
| `programing/` | 算法与基础编程练习（Java） |
| `w01-java-cold-start/` | W01 Java 冷启动（Gradle 项目：帧处理链、回调机制、多线程 `LatestSlot` 与生产者-消费者模拟） |
| `w02-kotlin-cold-start/` | W02 Kotlin 冷启动（Gradle + Kotlin JVM 21：帧模型重构、ARGB/扩展函数、Lambda 处理器与处理链） |

## 本地运行

Gradle 子项目可在对应目录下使用 Gradle Wrapper 构建与测试：

```bash
cd w01-java-cold-start
./gradlew test
```

```bash
cd w02-kotlin-cold-start
./gradlew test
```

Windows PowerShell 下将 `./gradlew` 替换为 `.\gradlew.bat` 即可。
