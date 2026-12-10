# fi-c-framework

後台管理頁面框架：Spring 5.3 MVC + JSP + jQuery 3.7 + DataTables + Bootstrap 5.0，打包成 WAR 部署到外部 Tomcat 9。
需求與版面見 [docs/tech-stack.md](docs/tech-stack.md)、[docs/管理頁面.png](docs/管理頁面.png)。

## 建置

需要 JDK 11 以上（編譯目標為 Java 11）。專案附 Maven Wrapper，不需另外安裝 Maven。

```bash
./mvnw clean package        # Windows: mvnw.cmd clean package
```

產出 `target/fi-c-framework.war`，放到 Tomcat 9 的 `webapps/` 後開啟
`http://localhost:8080/fi-c-framework/`（會導向 `/module1/item1`）。

## 結構

```
src/main/java/com/fic/framework/
  config/         WebAppInitializer（取代 web.xml）、RootConfig、WebConfig
  web/page/       PageController：回傳 JSP
  web/api/        REST API（給 Ajax 用）+ 統一錯誤處理
  service/        mock 資料（記憶體，重啟即重置）→ 之後換成 DAO
  dto/            RecordSearchCriteria（14 個篩選條件）、RecordDto、Tab2ItemDto ...
src/main/webapp/
  WEB-INF/views/common/   共用版面：header（Section 1）、sidebar（Section 2）、CSS/JS 引用
  WEB-INF/views/module1/  item1.jsp：Tab 1 / Tab 2；item1/*-modal.jsp：各 modal，由 item1.jsp include
  static/js/common/app.js Ajax 包裝、錯誤提示、動態下拉選單
  static/js/module1/      item1.js：頁面邏輯
```

## API

| Method | Path | 用途 |
|---|---|---|
| GET  | `/api/options/{type}` | 動態下拉選單（category / dept / region / owner） |
| POST | `/api/records/search` | btn 1 查詢，body 為 field01~field14 |
| GET  | `/api/records/{id}` | 檢視 / 修改前載入 |
| POST | `/api/records` | btn 2 新增 |
| PUT  | `/api/records/{id}` | 修改 |
| GET  | `/api/tab2-items` | Tab 2 清單 |
| POST | `/api/tab2-items` | Tab 2 新增 |

錯誤回應格式：`{ "message": "..." }`（400 / 404 / 415 / 500）。
業務驗證請丟 `ValidationException`（訊息會直接顯示給使用者），找不到資料丟 `NotFoundException`；
其他未預期例外一律回 500「系統發生錯誤，請稍後再試」並寫入 log。

## 佔位欄位

- 篩選條件 `field01`~`field14`：01–06 輸入框、07–10 寫死選項下拉、11–14 打 API 的下拉（`data-options-type`）。
  目前 mock 查詢只用 field01（名稱）、02（編號）、07（狀態）、11（類別）。
- 清單 6 欄：編號 / 名稱 / 類別 / 狀態 / 建立日期 / 操作（修改、檢視）。

拿到實際欄位後要改：`RecordSearchCriteria`、`RecordDto`、`item1.jsp`、`item1.js`、`RecordService`。

## 備註

- 前端函式庫目前走 CDN（jsDelivr / code.jquery.com / cdn.datatables.net）。若部署環境不能連外，改放到 `static/vendor/` 並修改 `common/head.jsp`、`common/scripts.jsp`。
