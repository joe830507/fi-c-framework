<%@ page pageEncoding="UTF-8" %>
<%-- Section 2：側選單（3 個母項目）。activeMenu 由 Controller 設定，格式 "moduleX.itemY" --%>
<c:set var="activeModule" value="${fn:substringBefore(activeMenu, '.')}" />
<nav class="app-sidebar bg-dark">
    <ul class="nav flex-column">

        <li class="nav-item">
            <a class="nav-link sidebar-parent ${activeModule == 'module1' ? '' : 'collapsed'}"
               data-bs-toggle="collapse" href="#menuModule1" role="button"
               aria-expanded="${activeModule == 'module1'}">
                <i class="bi bi-folder me-2"></i>母項目 1
            </a>
            <div class="collapse ${activeModule == 'module1' ? 'show' : ''}" id="menuModule1">
                <ul class="nav flex-column sidebar-children">
                    <li><a class="nav-link ${activeMenu == 'module1.item1' ? 'active' : ''}" href="${ctx}/module1/item1">子項目 1-1</a></li>
                    <li><a class="nav-link" href="#">子項目 1-2</a></li>
                    <li><a class="nav-link" href="#">子項目 1-3</a></li>
                </ul>
            </div>
        </li>

        <li class="nav-item">
            <a class="nav-link sidebar-parent ${activeModule == 'module2' ? '' : 'collapsed'}"
               data-bs-toggle="collapse" href="#menuModule2" role="button"
               aria-expanded="${activeModule == 'module2'}">
                <i class="bi bi-folder me-2"></i>母項目 2
            </a>
            <div class="collapse ${activeModule == 'module2' ? 'show' : ''}" id="menuModule2">
                <ul class="nav flex-column sidebar-children">
                    <li><a class="nav-link" href="#">子項目 2-1</a></li>
                    <li><a class="nav-link" href="#">子項目 2-2</a></li>
                </ul>
            </div>
        </li>

        <li class="nav-item">
            <a class="nav-link sidebar-parent ${activeModule == 'module3' ? '' : 'collapsed'}"
               data-bs-toggle="collapse" href="#menuModule3" role="button"
               aria-expanded="${activeModule == 'module3'}">
                <i class="bi bi-folder me-2"></i>母項目 3
            </a>
            <div class="collapse ${activeModule == 'module3' ? 'show' : ''}" id="menuModule3">
                <ul class="nav flex-column sidebar-children">
                    <li><a class="nav-link" href="#">子項目 3-1</a></li>
                    <li><a class="nav-link" href="#">子項目 3-2</a></li>
                </ul>
            </div>
        </li>

    </ul>
</nav>
