package com.dsu.roomapi;

import java.math.BigDecimal;

public class GearItem {
    private Long id;
    private String name;
    private String category;
    private BigDecimal dailyRate;
    private int totalQuantity;
    private int availableQuantity;

    public GearItem() {
    }

    public GearItem(Long id, String name, String category, BigDecimal dailyRate, int totalQuantity, int availableQuantity) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.dailyRate = dailyRate;
        this.totalQuantity = totalQuantity;
        this.availableQuantity = availableQuantity;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public BigDecimal getDailyRate() {
        return dailyRate;
    }

    public void setDailyRate(BigDecimal dailyRate) {
        this.dailyRate = dailyRate;
    }

    public int getTotalQuantity() {
        return totalQuantity;
    }

    public void setTotalQuantity(int totalQuantity) {
        this.totalQuantity = totalQuantity;
    }

    public int getAvailableQuantity() {
        return availableQuantity;
    }

    public void setAvailableQuantity(int availableQuantity) {
        this.availableQuantity = availableQuantity;
    }
}