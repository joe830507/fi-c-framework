-- =====================================================================
-- DAO / Mapper 參考 SQL（:xxx 為 bind 變數）
-- =====================================================================

-- GET /api/options/{type}
SELECT OPTION_VALUE AS VALUE, OPTION_LABEL AS LABEL
  FROM SYS_OPTION
 WHERE OPTION_TYPE = :type
   AND ENABLED = 'Y'
 ORDER BY SORT_NO, OPTION_VALUE;

-- POST /api/records/search（R-02、R-03）
-- 條件留空（NULL）表示不限；名稱、編號為「包含」，呼叫端先 trim。
-- field03~06、08~10、12~14 待確認事項 #1 確認後再補。
SELECT ID, CODE, NAME, CATEGORY, STATUS, REMARK, CREATED_DATE
  FROM M1_RECORD
 WHERE (:field01 IS NULL OR NAME     LIKE '%' || :field01 || '%')
   AND (:field02 IS NULL OR CODE     LIKE '%' || :field02 || '%')
   AND (:field07 IS NULL OR STATUS   = :field07)
   AND (:field11 IS NULL OR CATEGORY = :field11)
 ORDER BY ID;

-- GET /api/records/{id}
SELECT ID, CODE, NAME, CATEGORY, STATUS, REMARK, CREATED_DATE
  FROM M1_RECORD
 WHERE ID = :id;

-- POST /api/records（R-10：建立日期由系統帶入）
INSERT INTO M1_RECORD (CODE, NAME, CATEGORY, STATUS, REMARK, CREATED_DATE)
VALUES (:code, :name, :category, NVL(:status, 'ACTIVE'), :remark, TRUNC(SYSDATE));
-- 取得新 id：JDBC 用 getGeneratedKeys（KeyHolder + new String[]{"ID"}），
-- 或 PL/SQL 加 RETURNING ID INTO :id

-- PUT /api/records/{id}（R-11：保留原建立日期；影響 0 筆 → 找不到資料 R-21）
UPDATE M1_RECORD
   SET CODE     = :code,
       NAME     = :name,
       CATEGORY = :category,
       STATUS   = NVL(:status, 'ACTIVE'),
       REMARK   = :remark
 WHERE ID = :id;

-- GET /api/tab2-items
SELECT ID, NAME, DESCRIPTION, CREATED_DATE
  FROM M1_TAB2_ITEM
 ORDER BY ID;

-- POST /api/tab2-items（R-30）
INSERT INTO M1_TAB2_ITEM (NAME, DESCRIPTION, CREATED_DATE)
VALUES (:name, :description, TRUNC(SYSDATE));
