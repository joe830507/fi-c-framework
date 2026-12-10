package com.fic.framework.dto;

import java.time.LocalDate;

/**
 * Section 4 清單的一筆資料（佔位欄位，之後替換成實際業務欄位）。
 * 清單顯示：編號 / 名稱 / 類別 / 狀態 / 建立日期 / 操作。
 */
public class RecordDto {

    private Long id;
    private String code;
    private String name;
    private String category;
    private String status;
    private String remark;
    private LocalDate createdDate;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getRemark() { return remark; }
    public void setRemark(String remark) { this.remark = remark; }
    public LocalDate getCreatedDate() { return createdDate; }
    public void setCreatedDate(LocalDate createdDate) { this.createdDate = createdDate; }
}
