# 功能
支持将Nebula的ngql语句进行语法解析，并最终将其转换为ISO-GQL语句。

## 构建与运行

1. 构建项目:
   ```bash
   mvn clean package
   ```

2. 运行示例:
   ```bash
   mvn exec:java -Dexec.mainClass="com.example.Main" -Dexec.args="'MATCH (v:player) WHERE v.age == 30 RETURN v'"
   ```
