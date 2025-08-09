# 線上投票系統 - 執行說明

## 1. 建立資料庫（MySQL）

請先建立資料庫 `voting_system`，並依序執行以下 SQL：

```sql
-- 建立資料表與 stored procedures
db/ddl.sql

-- 插入初始資料
db/dml.sql
```

---

## 2. 後端執行方式（Spring Boot）

###  環境需求：

- JDK 17
- Maven 3.x+
- MySQL 8+

###  設定資料庫連線（`application.yml`）：

請編輯後端設定檔：
`backend/src/main/resources/application.yml`

```yml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/voting_system
    username: your_username
    password: your_password
```

###  編譯並啟動專案：

```bash
cd backend
mvn clean install
mvn spring-boot:run
# 或
.\mvnw clean install
.\mvnw spring-boot:run
```

後端預設啟動於 `http://localhost:8080`

---

## 3. 前端執行方式（Vue 3 + Vite）

###  環境需求：

- Node.js 20.19.1
- npm
- Vue 3.5.18
- Vite 7.1.0

### 安裝依賴並啟動：

```bash
cd frontend
npm install
npm run dev
```

前端預設啟動於 `http://localhost:5173`

---
---
## 4. API 一覽（RESTful）

```bash
GET    /api/vote-items                     取得全部項目
POST   /api/vote-items                     新增項目 {itemName}
PUT    /api/vote-items/{id}                更新名稱 {itemName}
PUT    /api/vote-items/{id}/status         更新狀態 {available: 0|1}
DELETE /api/vote-items/{id}                刪除項目（含紀錄）
GET    /api/vote-results                   取可投票項目與票數
POST   /api/vote-records                   單筆投票 {voterName,itemId}
POST   /api/vote-records/batch             批次投票 {voterName,itemIds[]}
```
---
