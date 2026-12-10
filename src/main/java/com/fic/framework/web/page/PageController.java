package com.fic.framework.web.page;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * 頁面路由（回傳 JSP）。資料一律由頁面上的 Ajax 呼叫 /api/** 取得。
 */
@Controller
public class PageController {

    @GetMapping("/")
    public String index() {
        return "redirect:/module1/item1";
    }

    /** 母項目 1 → 子項目 1（目前開發中的頁面） */
    @GetMapping("/module1/item1")
    public String module1Item1(Model model) {
        model.addAttribute("activeMenu", "module1.item1");
        model.addAttribute("pageTitle", "子項目 1-1");
        return "module1/item1";
    }
}
