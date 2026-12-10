package com.fic.framework.dto;

import java.time.LocalDate;

/**
 * Tab 2 清單的一筆資料（佔位欄位）。
 */
public class Tab2ItemDto {

    private Long id;
    private String name;
    private String description;
    private LocalDate createdDate;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public LocalDate getCreatedDate() { return createdDate; }
    public void setCreatedDate(LocalDate createdDate) { this.createdDate = createdDate; }
}
