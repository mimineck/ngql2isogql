# 功能
支持将Nebula的ngql语句进行语法解析，并最终将其转换为ISO-GQL语句。

## 使用方法

### 构建项目

```bash
mvn clean package
```

### 运行转换器

```bash
mvn exec:java -Dexec.mainClass="com.example.Main"
```
然后输入nGQL语句，以EOF (Ctrl+D) 结束。

### 示例

输入:
```
MATCH (v:Player) WHERE v.age > 30 RETURN v
```

输出:
```
MATCH (v:Player) WHERE v.age > 30 RETURN v
```
