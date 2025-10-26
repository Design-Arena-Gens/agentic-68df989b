package com.canteen.dto;

import java.math.BigDecimal;
import java.util.List;

public class AnalyticsSummaryDto {

    private BigDecimal totalSales;
    private long totalOrders;
    private long activeUsers;
    private List<TopItem> topItems;
    private List<SalesByPeriod> salesByDay;

    public BigDecimal getTotalSales() {
        return totalSales;
    }

    public void setTotalSales(BigDecimal totalSales) {
        this.totalSales = totalSales;
    }

    public long getTotalOrders() {
        return totalOrders;
    }

    public void setTotalOrders(long totalOrders) {
        this.totalOrders = totalOrders;
    }

    public long getActiveUsers() {
        return activeUsers;
    }

    public void setActiveUsers(long activeUsers) {
        this.activeUsers = activeUsers;
    }

    public List<TopItem> getTopItems() {
        return topItems;
    }

    public void setTopItems(List<TopItem> topItems) {
        this.topItems = topItems;
    }

    public List<SalesByPeriod> getSalesByDay() {
        return salesByDay;
    }

    public void setSalesByDay(List<SalesByPeriod> salesByDay) {
        this.salesByDay = salesByDay;
    }

    public static class TopItem {
        private String itemName;
        private long quantitySold;

        public String getItemName() {
            return itemName;
        }

        public void setItemName(String itemName) {
            this.itemName = itemName;
        }

        public long getQuantitySold() {
            return quantitySold;
        }

        public void setQuantitySold(long quantitySold) {
            this.quantitySold = quantitySold;
        }
    }

    public static class SalesByPeriod {
        private String label;
        private BigDecimal total;

        public String getLabel() {
            return label;
        }

        public void setLabel(String label) {
            this.label = label;
        }

        public BigDecimal getTotal() {
            return total;
        }

        public void setTotal(BigDecimal total) {
            this.total = total;
        }
    }
}
