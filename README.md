# 问卷填写系统（前后端分离）

## 技术栈
- 前端：Vue 3 + Vite + Axios
- 后端：Spring Boot 3 + MyBatis-Plus + MySQL

## 功能说明
- 问卷填写页面支持录入姓名。
- 公司字段以下拉框形式展示，数据来源于 `company` 表。
- 提交后写入 `questionnaire_submission` 表。

## 启动步骤

### 1. 初始化数据库
执行：`backend/sql/init.sql`

### 2. 启动后端
```bash
cd backend
mvn spring-boot:run
```

### 3. 启动前端
```bash
cd frontend
npm install
npm run dev
```

访问：<http://localhost:5173>
