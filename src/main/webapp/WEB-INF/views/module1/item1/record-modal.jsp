<%@ page pageEncoding="UTF-8" %>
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
