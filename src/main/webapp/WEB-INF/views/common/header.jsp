<%@ page pageEncoding="UTF-8" %>
<%-- Section 1：頂部列（公司 icon + 個人頭像） --%>
<header class="app-header navbar navbar-light bg-white border-bottom px-3">
    <a class="navbar-brand d-flex align-items-center" href="${ctx}/">
        <img src="${ctx}/static/img/logo.svg" alt="公司 Logo" height="32" class="me-2">
        <span class="fw-bold">FI-C 管理系統</span>
    </a>
    <div class="dropdown">
        <a href="#" class="d-flex align-items-center text-decoration-none dropdown-toggle text-dark"
           id="userMenu" data-bs-toggle="dropdown" aria-expanded="false">
            <img src="${ctx}/static/img/avatar.svg" alt="頭像" width="36" height="36" class="rounded-circle me-2">
            <span>使用者名稱</span>
        </a>
        <ul class="dropdown-menu dropdown-menu-end" aria-labelledby="userMenu">
            <li><a class="dropdown-item" href="#">個人資料</a></li>
            <li><hr class="dropdown-divider"></li>
            <li><a class="dropdown-item" href="#">登出</a></li>
        </ul>
    </div>
</header>
