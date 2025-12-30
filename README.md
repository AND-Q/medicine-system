# 药品信息查询与管理系统

基于RuoYi框架的药品信息查询与管理系统，采用SpringBoot+Vue3+MyBatis-Plus技术栈。

## 项目介绍

本系统是一个药品信息查询与管理系统，主要功能包括：

1. 药品数据管理
   - 药品列表展示
   - 药品新增、编辑、删除
   - 药品详情查看

2. 药品查询检索
   - 关键字模糊查询（药品名称、成分）
   - 分类筛选（处方药/OTC）
   - 多条件组合筛选（生产厂家、库存状态等）

3. 库存管理
   - 库存数量管理
   - 药品过期预警

4. 数据导出
   - 导出药品信息到Excel

## 技术栈

- 后端：SpringBoot 2.7.6 + MyBatis-Plus 3.5.3
- 前端：Vue3 + Element-Plus
- 数据库：MySQL 8.0

## 项目结构

```
medicine-system/
├── backend/                 # 后端项目
│   ├── src/                 # 源代码
│   │   ├── main/
│   │   │   ├── java/       # Java代码
│   │   │   └── resources/  # 资源文件
│   └── pom.xml             # Maven配置
└── frontend/               # 前端项目
    ├── src/                # 源代码
    ├── package.json        # NPM配置
    └── vite.config.js      # Vite配置
```

## 安装部署

### 后端

1. 创建数据库并执行SQL脚本：
   ```
   mysql -u root -p < medicine-system/backend/src/main/resources/db/medicine.sql
   ```

2. 修改数据库连接配置：
   ```
   medicine-system/backend/src/main/resources/application.yml
   ```

3. 编译打包：
   ```
   cd medicine-system/backend
   mvn clean package
   ```

4. 运行：
   ```
   java -jar target/medicine-system-1.0.0.jar
   ```

### 前端

1. 安装依赖：
   ```
   cd medicine-system/frontend
   npm install
   ```

2. 开发运行：
   ```
   npm run dev
   ```

3. 打包：
   ```
   npm run build
   ```

## 功能说明

### 药品数据管理模块

- 列表页：展示所有药品的关键信息（名称、分类、规格、厂家、库存），提供"新增"、"编辑"、"删除"按钮。
- 新增/编辑页：表单填写或修改药品属性。提交时进行必要验证（如名称非空、库存非负、有效期晚于生产日期）。
- 详情页：展示单个药品的所有信息。

### 药品查询检索模块

- 搜索框（模糊查询）：在列表页顶部放置搜索框，用户输入关键词后，在名称和成分字段中模糊匹配，过滤列表显示结果。
- 分类筛选：提供分类下拉菜单（处方药/OTC等），用户选择分类后，列表只显示该分类下的药品。
- 多条件筛选：提供生产厂家、库存状态等筛选条件，用户可组合这些条件进行筛选。

### 库存管理模块

- 库存字段：在药品数据中包含库存数量字段，可通过编辑药品信息修改此字段。
- 过期预警：系统会检查药品的有效期，对即将过期的药品进行预警。

### 数据导出模块

- 导出按钮：在药品列表页提供"导出Excel"按钮，用户点击后可下载当前筛选条件下的药品数据。

## 许可证

MIT # medicine-system
