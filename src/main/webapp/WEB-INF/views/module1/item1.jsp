<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="/WEB-INF/views/common/taglibs.jsp" %>
<!DOCTYPE html>
<html lang="zh-Hant">
<head>
    <%@ include file="/WEB-INF/views/common/head.jsp" %>
    <title>${pageTitle} | FI-C 管理系統</title>
</head>
<body>
<%@ include file="/WEB-INF/views/common/header.jsp" %>

<div class="app-body">
    <%@ include file="/WEB-INF/views/common/sidebar.jsp" %>

    <%-- 右邊區塊 --%>
    <main class="app-content">
        <ul class="nav nav-tabs mb-3" role="tablist">
            <li class="nav-item" role="presentation">
                <button class="nav-link active" id="tab1-tab" data-bs-toggle="tab" data-bs-target="#tab1"
                        type="button" role="tab" aria-controls="tab1" aria-selected="true">Tab 1</button>
            </li>
            <li class="nav-item" role="presentation">
                <button class="nav-link" id="tab2-tab" data-bs-toggle="tab" data-bs-target="#tab2"
                        type="button" role="tab" aria-controls="tab2" aria-selected="false">Tab 2</button>
            </li>
        </ul>

        <div class="tab-content">
            <%-- ================= Tab 1 ================= --%>
            <div class="tab-pane fade show active" id="tab1" role="tabpanel" aria-labelledby="tab1-tab">

                <%-- Section 3：14 個篩選條件 --%>
                <div class="card mb-3">
                    <div class="card-body">
                        <form id="searchForm" autocomplete="off">
                            <div class="row g-3">
                                <%-- field01 ~ field06：輸入框 --%>
                                <div class="col-md-3">
                                    <label for="field01" class="form-label">名稱</label>
                                    <input type="text" class="form-control form-control-sm" id="field01" name="field01">
                                </div>
                                <div class="col-md-3">
                                    <label for="field02" class="form-label">編號</label>
                                    <input type="text" class="form-control form-control-sm" id="field02" name="field02">
                                </div>
                                <div class="col-md-3">
                                    <label for="field03" class="form-label">條件 03</label>
                                    <input type="text" class="form-control form-control-sm" id="field03" name="field03">
                                </div>
                                <div class="col-md-3">
                                    <label for="field04" class="form-label">條件 04</label>
                                    <input type="text" class="form-control form-control-sm" id="field04" name="field04">
                                </div>
                                <div class="col-md-3">
                                    <label for="field05" class="form-label">條件 05</label>
                                    <input type="text" class="form-control form-control-sm" id="field05" name="field05">
                                </div>
                                <div class="col-md-3">
                                    <label for="field06" class="form-label">條件 06</label>
                                    <input type="text" class="form-control form-control-sm" id="field06" name="field06">
                                </div>

                                <%-- field07 ~ field10：下拉選單（寫死選項） --%>
                                <div class="col-md-3">
                                    <label for="field07" class="form-label">狀態</label>
                                    <select class="form-select form-select-sm" id="field07" name="field07">
                                        <option value="">全部</option>
                                        <option value="ACTIVE">啟用</option>
                                        <option value="INACTIVE">停用</option>
                                    </select>
                                </div>
                                <div class="col-md-3">
                                    <label for="field08" class="form-label">條件 08</label>
                                    <select class="form-select form-select-sm" id="field08" name="field08">
                                        <option value="">全部</option>
                                        <option value="1">選項 1</option>
                                        <option value="2">選項 2</option>
                                    </select>
                                </div>
                                <div class="col-md-3">
                                    <label for="field09" class="form-label">條件 09</label>
                                    <select class="form-select form-select-sm" id="field09" name="field09">
                                        <option value="">全部</option>
                                        <option value="1">選項 1</option>
                                        <option value="2">選項 2</option>
                                    </select>
                                </div>
                                <div class="col-md-3">
                                    <label for="field10" class="form-label">條件 10</label>
                                    <select class="form-select form-select-sm" id="field10" name="field10">
                                        <option value="">全部</option>
                                        <option value="1">選項 1</option>
                                        <option value="2">選項 2</option>
                                    </select>
                                </div>

                                <%-- field11 ~ field14：下拉選單（data-options-type → GET /api/options/{type}） --%>
                                <div class="col-md-3">
                                    <label for="field11" class="form-label">類別</label>
                                    <select class="form-select form-select-sm" id="field11" name="field11" data-options-type="category">
                                        <option value="">全部</option>
                                    </select>
                                </div>
                                <div class="col-md-3">
                                    <label for="field12" class="form-label">部門</label>
                                    <select class="form-select form-select-sm" id="field12" name="field12" data-options-type="dept">
                                        <option value="">全部</option>
                                    </select>
                                </div>
                                <div class="col-md-3">
                                    <label for="field13" class="form-label">區域</label>
                                    <select class="form-select form-select-sm" id="field13" name="field13" data-options-type="region">
                                        <option value="">全部</option>
                                    </select>
                                </div>
                                <div class="col-md-3">
                                    <label for="field14" class="form-label">負責人</label>
                                    <select class="form-select form-select-sm" id="field14" name="field14" data-options-type="owner">
                                        <option value="">全部</option>
                                    </select>
                                </div>
                            </div>

                            <div class="mt-3">
                                <%-- btn 1：查詢 --%>
                                <button type="submit" class="btn btn-primary btn-sm" id="btnSearch">
                                    <i class="bi bi-search me-1"></i>查詢
                                </button>
                                <%-- btn 2：新增 --%>
                                <button type="button" class="btn btn-success btn-sm" id="btnCreate">
                                    <i class="bi bi-plus-lg me-1"></i>新增
                                </button>
                                <button type="reset" class="btn btn-outline-secondary btn-sm" id="btnReset">清除</button>
                            </div>
                        </form>
                    </div>
                </div>

                <%-- Section 4：查詢結果 --%>
                <div class="card">
                    <div class="card-body">
                        <table id="recordTable" class="table table-striped table-hover table-sm w-100">
                            <thead>
                            <tr>
                                <th>編號</th>
                                <th>名稱</th>
                                <th>類別</th>
                                <th>狀態</th>
                                <th>建立日期</th>
                                <th>操作</th>
                            </tr>
                            </thead>
                        </table>
                    </div>
                </div>
            </div>

            <%-- ================= Tab 2 ================= --%>
            <div class="tab-pane fade" id="tab2" role="tabpanel" aria-labelledby="tab2-tab">
                <div class="card">
                    <div class="card-body">
                        <div class="mb-3">
                            <button type="button" class="btn btn-success btn-sm" id="btnTab2Create">
                                <i class="bi bi-plus-lg me-1"></i>新增
                            </button>
                        </div>
                        <table id="tab2Table" class="table table-striped table-hover table-sm w-100">
                            <thead>
                            <tr>
                                <th>名稱</th>
                                <th>說明</th>
                                <th>建立日期</th>
                            </tr>
                            </thead>
                        </table>
                    </div>
                </div>
            </div>
        </div>
    </main>
</div>

<%-- Modal：Tab 1 新增 / 修改 / 檢視共用 --%>
<div class="modal fade" id="recordModal" tabindex="-1" aria-labelledby="recordModalTitle" aria-hidden="true">
    <div class="modal-dialog">
        <form class="modal-content" id="recordForm" autocomplete="off" novalidate>
            <div class="modal-header">
                <h5 class="modal-title" id="recordModalTitle"></h5>
                <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="關閉"></button>
            </div>
            <div class="modal-body">
                <input type="hidden" name="id">
                <div class="mb-3">
                    <label for="recordCode" class="form-label">編號 <span class="text-danger">*</span></label>
                    <input type="text" class="form-control" id="recordCode" name="code" required>
                </div>
                <div class="mb-3">
                    <label for="recordName" class="form-label">名稱 <span class="text-danger">*</span></label>
                    <input type="text" class="form-control" id="recordName" name="name" required>
                </div>
                <div class="mb-3">
                    <label for="recordCategory" class="form-label">類別</label>
                    <select class="form-select" id="recordCategory" name="category" data-options-type="category">
                        <option value="">請選擇</option>
                    </select>
                </div>
                <div class="mb-3">
                    <label for="recordStatus" class="form-label">狀態</label>
                    <select class="form-select" id="recordStatus" name="status">
                        <option value="ACTIVE">啟用</option>
                        <option value="INACTIVE">停用</option>
                    </select>
                </div>
                <div class="mb-3">
                    <label for="recordRemark" class="form-label">備註</label>
                    <textarea class="form-control" id="recordRemark" name="remark" rows="3"></textarea>
                </div>
            </div>
            <div class="modal-footer">
                <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">關閉</button>
                <button type="submit" class="btn btn-primary" id="btnRecordSave">儲存</button>
            </div>
        </form>
    </div>
</div>

<%-- Modal：Tab 2 新增 --%>
<div class="modal fade" id="tab2Modal" tabindex="-1" aria-labelledby="tab2ModalTitle" aria-hidden="true">
    <div class="modal-dialog">
        <form class="modal-content" id="tab2Form" autocomplete="off" novalidate>
            <div class="modal-header">
                <h5 class="modal-title" id="tab2ModalTitle">新增</h5>
                <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="關閉"></button>
            </div>
            <div class="modal-body">
                <div class="mb-3">
                    <label for="tab2Name" class="form-label">名稱 <span class="text-danger">*</span></label>
                    <input type="text" class="form-control" id="tab2Name" name="name" required>
                </div>
                <div class="mb-3">
                    <label for="tab2Description" class="form-label">說明</label>
                    <textarea class="form-control" id="tab2Description" name="description" rows="3"></textarea>
                </div>
            </div>
            <div class="modal-footer">
                <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">關閉</button>
                <button type="submit" class="btn btn-primary">儲存</button>
            </div>
        </form>
    </div>
</div>

<%@ include file="/WEB-INF/views/common/scripts.jsp" %>
<script src="${ctx}/static/js/module1/item1.js"></script>
</body>
</html>
