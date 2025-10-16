# student-management

#### 介绍
我的第一个springboot项目

#### 软件架构
JAVA 17

SpringBoot

MyBatis




#### 1. 安装教程

1.  使用 Spring Initializr 安装
    - 填写项目信息，添加以下依赖：
      - **Spring Web**
      - **MyBatis Framework**
      - **MySQL Driver**
      - **Thymeleaf**
      - **Lombok**

    - 点击 "Generate" 下载项目压缩包，解压后，在 VS Code 中选择 "File" -> "Open Folder" 打开该项目。


#### 2. 使用MySql

1. 打开 MySQL 客户端（如 Navicat、SQLyog 或命令行），创建数据库 `student_db`

   ```sql
   CREATE DATABASE IF NOT EXISTS student_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
   ```

2. 使用数据库 `student_db`，创建学生表 `student`：

   ```sql
   USE student_db;
   
   CREATE TABLE IF NOT EXISTS student (
       id INT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
       student_id VARCHAR(20) NOT NULL UNIQUE COMMENT '学号（唯一）',
       name VARCHAR(50) NOT NULL COMMENT '学生姓名',
       age INT NOT NULL COMMENT '学生年龄',
       gender VARCHAR(10) NOT NULL COMMENT '性别（男/女）',
       create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间'
   ) COMMENT '学生信息表';
   ```

3. （可选）插入测试数据：

   ```sql
   INSERT INTO student (student_id, name, age, gender) 
   VALUES ('2023001', '张三', 20, '男'), ('2023002', '李四', 19, '女');
   ```



#### 3. 配置项目核心文件

​	在 `src/main/resources` 下，将默认的 `application.properties` 改为 `application.yml`（语法更简洁），内容如下：

```yaml
# 服务器端口配置（默认8080，可自定义）
server:
  port: 8080

# 数据库连接配置
spring:
  datasource:
    driver-class-name: com.mysql.cj.jdbc.Driver  # MySQL 8.0 驱动（5.x 用 com.mysql.jdbc.Driver）
    url: jdbc:mysql://localhost:3306/student_db?useSSL=false&serverTimezone=UTC&characterEncoding=utf8
    username: root  # 你的 MySQL 用户名（如 root）
    password: 123456  # 你的 MySQL 密码（如 123456）
  # Thymeleaf 配置（开发时关闭缓存，实时生效）
  thymeleaf:
    cache: false

# MyBatis 配置（指定 mapper 接口路径和实体类别名）
mybatis:
  mapper-locations: classpath:mapper/*.xml  # mapper.xml 文件路径（后续创建）
  type-aliases-package: com.example.studentmanagement.entity  # 实体类包路径
  configuration:
    map-underscore-to-camel-case: true  # 开启下划线转驼峰（如 create_time → createTime）
```



#### 4. 项目架构

```plaintext
com.example.studentmanagement
│
├── controller       # 控制层（接收请求，返回响应）
│   └── StudentController.java
├── entity          # 实体类（对应数据库表）
│   └── Student.java
├── exception       # 错误类
│   └── GlobalExceptionHandler.java
├── mapper          # MyBatis 映射接口（数据库操作）
│   └── StudentMapper.java
├── service         # 业务逻辑层
│   ├── StudentService.java       # 接口
│   └── impl
│       └── StudentServiceImpl.java  # 实现类
├── resources       # 资源类
│   │── image       # 图片
│   │── static      # 静态文件
│   └── templates    # 模版文件
└── Application.java  # 项目启动类（自动生成，无需修改）
```



#### 5. 前端页面（Thymeleaf）

​	在 `src/main/resources/templates` 下创建 `student` 文件夹，存放 3 个核心页面：

​	list.html、add.html、edit.html



#### 6. 启动测试

1. 找到项目启动类 `StudentManagementApplication.java`（自动生成），点击 IDEA 右上角的 **Run** 按钮启动项目。
2. 启动成功后，打开浏览器访问：`http://localhost:8080/student/list`。
3. 测试功能：
   - 点击 “新增学生”，填写信息后提交，列表页应显示新数据。
   - 点击某条数据的 “编辑”，修改信息后提交，列表页数据应更新。
   - 点击 “删除”，确认后数据应从列表中移除


#### 7. 界面示例
![Index](src/main/resources/image/index.png)