/**
 * 共用工具：Ajax 包裝、錯誤提示、表單轉換、動態下拉選單。
 */
(function (window, $) {
    'use strict';

    var optionCache = {};

    var App = {
        ctx: window.APP_CTX || '',

        url: function (path) {
            return App.ctx + path;
        },

        /**
         * 呼叫後端 JSON API。失敗時自動顯示錯誤訊息。
         * @returns jqXHR（可接 .done / .fail / .always）
         */
        api: function (method, path, data) {
            var options = {
                url: App.url(path),
                method: method,
                dataType: 'json'
            };
            if (data !== undefined) {
                options.contentType = 'application/json; charset=UTF-8';
                options.data = JSON.stringify(data);
            }
            return $.ajax(options).fail(App.handleAjaxError);
        },

        handleAjaxError: function (xhr) {
            var msg = (xhr.responseJSON && xhr.responseJSON.message)
                || ('系統發生錯誤（HTTP ' + xhr.status + '）');
            App.notify(msg, 'danger');
        },

        /** 右上角提示訊息；type = success | danger | warning | info */
        notify: function (message, type) {
            var $container = $('#toastContainer');
            if (!$container.length) {
                $container = $('<div id="toastContainer" class="toast-container position-fixed top-0 end-0 p-3"></div>')
                    .appendTo('body');
            }
            var $toast = $(
                '<div class="toast align-items-center border-0" role="alert" aria-live="assertive" aria-atomic="true">' +
                '  <div class="d-flex">' +
                '    <div class="toast-body"></div>' +
                '    <button type="button" class="btn-close btn-close-white me-2 m-auto" data-bs-dismiss="toast" aria-label="關閉"></button>' +
                '  </div>' +
                '</div>'
            );
            $toast.addClass('text-white bg-' + (type || 'info'));
            $toast.find('.toast-body').text(message);
            $container.append($toast);
            $toast.on('hidden.bs.toast', function () { $toast.remove(); });
            new bootstrap.Toast($toast[0], { delay: 3000 }).show();
        },

        /** 表單 → 物件（name 為 key） */
        formToObject: function ($form) {
            var obj = {};
            $.each($form.serializeArray(), function (_, field) {
                obj[field.name] = field.value;
            });
            return obj;
        },

        /** 物件 → 表單（依 name 填值） */
        fillForm: function ($form, data) {
            $.each(data || {}, function (key, value) {
                $form.find('[name="' + key + '"]').val(value == null ? '' : value);
            });
        },

        /** 取得某類型的下拉選項，同一類型只打一次 API */
        fetchOptions: function (type) {
            if (!optionCache[type]) {
                optionCache[type] = App.api('GET', '/api/options/' + encodeURIComponent(type));
            }
            return optionCache[type];
        },

        /** 依 data-options-type 填入 <option>，保留原本第一個（全部 / 請選擇） */
        loadOptions: function ($select) {
            return App.fetchOptions($select.data('options-type')).done(function (items) {
                $.each(items, function (_, item) {
                    $('<option>').val(item.value).text(item.label).appendTo($select);
                });
            });
        },

        escapeHtml: function (str) {
            return $('<div>').text(str == null ? '' : String(str)).html();
        },

        /** DataTables 繁中語系（內嵌，避免額外下載） */
        dataTableLanguage: {
            emptyTable: '目前沒有資料',
            info: '顯示第 _START_ 至 _END_ 筆，共 _TOTAL_ 筆',
            infoEmpty: '共 0 筆',
            infoFiltered: '（從 _MAX_ 筆中過濾）',
            lengthMenu: '每頁顯示 _MENU_ 筆',
            loadingRecords: '載入中...',
            processing: '處理中...',
            search: '快速搜尋：',
            zeroRecords: '沒有符合的資料',
            paginate: { first: '第一頁', last: '最後一頁', next: '下一頁', previous: '上一頁' }
        }
    };

    window.App = App;
})(window, jQuery);
