package com.fic.framework.dto;

/**
 * 下拉選單選項。
 */
public class OptionItem {

    private String value;
    private String label;

    public OptionItem() {
    }

    public OptionItem(String value, String label) {
        this.value = value;
        this.label = label;
    }

    public String getValue() { return value; }
    public void setValue(String value) { this.value = value; }
    public String getLabel() { return label; }
    public void setLabel(String label) { this.label = label; }
}
