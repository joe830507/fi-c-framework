package com.fic.framework.service;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.fic.framework.dto.OptionItem;

/**
 * 動態下拉選單資料來源（mock）。之後改成查 DB 或呼叫外部系統。
 */
@Service
public class OptionService {

    private final Map<String, List<OptionItem>> options = new HashMap<>();

    public OptionService() {
        options.put("category", Arrays.asList(
                new OptionItem("A", "類別 A"),
                new OptionItem("B", "類別 B"),
                new OptionItem("C", "類別 C")));
        options.put("dept", Arrays.asList(
                new OptionItem("D01", "部門 01"),
                new OptionItem("D02", "部門 02"),
                new OptionItem("D03", "部門 03")));
        options.put("region", Arrays.asList(
                new OptionItem("N", "北區"),
                new OptionItem("C", "中區"),
                new OptionItem("S", "南區")));
        options.put("owner", Arrays.asList(
                new OptionItem("U001", "負責人 001"),
                new OptionItem("U002", "負責人 002")));
    }

    /**
     * @param type 選單類型；未知類型回傳空清單
     */
    public List<OptionItem> findByType(String type) {
        return options.getOrDefault(type, Collections.emptyList());
    }
}
