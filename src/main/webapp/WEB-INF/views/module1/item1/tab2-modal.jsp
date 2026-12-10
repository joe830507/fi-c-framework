<%@ page pageEncoding="UTF-8" %>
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
