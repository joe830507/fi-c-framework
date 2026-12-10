/**
 * 母項目 1 → 子項目 1-1
 *  Tab 1：Section 3 篩選 + btn 1 查詢 + btn 2 新增（modal）+ Section 4 清單（修改 / 檢視）
 *  Tab 2：清單 + 新增
 */
$(function () {
    'use strict';

    var STATUS_LABELS = {
        ACTIVE: '<span class="badge bg-success">啟用</span>',
        INACTIVE: '<span class="badge bg-secondary">停用</span>'
    };

    var $searchForm = $('#searchForm');
    var $recordForm = $('#recordForm');
    var $recordModalEl = $('#recordModal');
    var recordModal = new bootstrap.Modal($recordModalEl[0]);
    var $tab2Form = $('#tab2Form');
    var tab2Modal = new bootstrap.Modal($('#tab2Modal')[0]);

    // ---- 動態下拉選單（Section 3 的 field11~14 + modal 的類別） ----
    $searchForm.find('select[data-options-type]').each(function () {
        App.loadOptions($(this));
    });
    var recordCategoryReady = App.loadOptions($('#recordCategory'));

    // ================= Tab 1 =================

    // ---- Section 4：查詢結果清單 ----
    var recordTable = $('#recordTable').DataTable({
        data: [],
        order: [],
        pageLength: 10,
        language: App.dataTableLanguage,
        columns: [
            { data: 'code', render: $.fn.dataTable.render.text() },
            { data: 'name', render: $.fn.dataTable.render.text() },
            { data: 'category', render: $.fn.dataTable.render.text() },
            {
                data: 'status',
                render: function (value, type) {
                    if (type !== 'display') {
                        return value;
                    }
                    return STATUS_LABELS[value] || App.escapeHtml(value);
                }
            },
            { data: 'createdDate', render: $.fn.dataTable.render.text() },
            {
                data: 'id',
                orderable: false,
                searchable: false,
                className: 'text-nowrap',
                render: function (id) {
                    return '<button type="button" class="btn btn-outline-primary btn-sm me-1 btn-edit" data-id="' + id + '">修改</button>' +
                        '<button type="button" class="btn btn-outline-secondary btn-sm btn-view" data-id="' + id + '">檢視</button>';
                }
            }
        ]
    });

    // ---- btn 1：查詢 ----
    function searchRecords() {
        var $btn = $('#btnSearch').prop('disabled', true);
        App.api('POST', '/api/records/search', App.formToObject($searchForm))
            .done(function (rows) {
                recordTable.clear().rows.add(rows).draw();
            })
            .always(function () {
                $btn.prop('disabled', false);
            });
    }

    $searchForm.on('submit', function (e) {
        e.preventDefault();
        searchRecords();
    });

    // ---- btn 2：新增 / 清單的修改、檢視 ----
    var MODAL_TITLES = { create: '新增', edit: '修改', view: '檢視' };

    function openRecordModal(mode, data) {
        $recordForm[0].reset();
        $recordForm.removeClass('was-validated');
        $recordForm.data('mode', mode);
        $('#recordModalTitle').text(MODAL_TITLES[mode]);

        var readonly = mode === 'view';
        $recordForm.find('input, select, textarea').prop('disabled', readonly);
        $('#btnRecordSave').toggle(!readonly);

        // 等類別選項載入後再填值，避免 select 找不到對應 option
        recordCategoryReady.always(function () {
            App.fillForm($recordForm, data || { id: '' });
            recordModal.show();
        });
    }

    $('#btnCreate').on('click', function () {
        openRecordModal('create');
    });

    $('#recordTable').on('click', '.btn-edit, .btn-view', function () {
        var mode = $(this).hasClass('btn-edit') ? 'edit' : 'view';
        App.api('GET', '/api/records/' + $(this).data('id')).done(function (record) {
            openRecordModal(mode, record);
        });
    });

    $recordForm.on('submit', function (e) {
        e.preventDefault();
        if (!this.checkValidity()) {
            $recordForm.addClass('was-validated');
            return;
        }

        var data = App.formToObject($recordForm);
        var isCreate = $recordForm.data('mode') === 'create';
        var request = isCreate
            ? App.api('POST', '/api/records', data)
            : App.api('PUT', '/api/records/' + data.id, data);

        var $btn = $('#btnRecordSave').prop('disabled', true);
        request
            .done(function () {
                recordModal.hide();
                App.notify(isCreate ? '新增成功' : '修改成功', 'success');
                searchRecords();
            })
            .always(function () {
                $btn.prop('disabled', false);
            });
    });

    // 進入頁面先查一次
    searchRecords();

    // ================= Tab 2 =================

    var tab2Table = $('#tab2Table').DataTable({
        data: [],
        order: [],
        language: App.dataTableLanguage,
        columns: [
            { data: 'name', render: $.fn.dataTable.render.text() },
            { data: 'description', render: $.fn.dataTable.render.text() },
            { data: 'createdDate', render: $.fn.dataTable.render.text() }
        ]
    });

    var tab2Loaded = false;

    function loadTab2() {
        App.api('GET', '/api/tab2-items').done(function (rows) {
            tab2Loaded = true;
            tab2Table.clear().rows.add(rows).draw();
        });
    }

    // 第一次切到 Tab 2 才載入；隱藏中初始化的 DataTable 需重新計算欄寬
    $('#tab2-tab').on('shown.bs.tab', function () {
        if (!tab2Loaded) {
            loadTab2();
        }
        tab2Table.columns.adjust();
    });

    $('#btnTab2Create').on('click', function () {
        $tab2Form[0].reset();
        $tab2Form.removeClass('was-validated');
        tab2Modal.show();
    });

    $tab2Form.on('submit', function (e) {
        e.preventDefault();
        if (!this.checkValidity()) {
            $tab2Form.addClass('was-validated');
            return;
        }
        var $btn = $tab2Form.find('[type="submit"]').prop('disabled', true);
        App.api('POST', '/api/tab2-items', App.formToObject($tab2Form))
            .done(function () {
                tab2Modal.hide();
                App.notify('新增成功', 'success');
                loadTab2();
            })
            .always(function () {
                $btn.prop('disabled', false);
            });
    });
});
