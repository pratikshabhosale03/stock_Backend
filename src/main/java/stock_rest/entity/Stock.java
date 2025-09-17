package stock_rest.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "STOCK_MASTER")
public class Stock {

    @Id
    @Column(name = "STOCK_ID")
    private Long stockId;

    @Column(name = "STOCK_NAME")
    private String stockName;

    @Column(name = "STOCK_PRICE")
    private Double stockPrice;

    @Column(name = "STOCK_EST_YEAR")
    private Integer stockEstYear;

    // Default constructor
    public Stock() {}

    // Parameterized constructor
    public Stock(Long stockId, String stockName, Double stockPrice, Integer stockEstYear) {
        this.stockId = stockId;
        this.stockName = stockName;
        this.stockPrice = stockPrice;
        this.stockEstYear = stockEstYear;
    }

    // Getters and Setters
    public Long getStockId() {
        return stockId;
    }

    public void setStockId(Long stockId) {
        this.stockId = stockId;
    }

    public String getStockName() {
        return stockName;
    }

    public void setStockName(String stockName) {
        this.stockName = stockName;
    }

    public Double getStockPrice() {
        return stockPrice;
    }

    public void setStockPrice(Double stockPrice) {
        this.stockPrice = stockPrice;
    }

    public Integer getStockEstYear() {
        return stockEstYear;
    }

    public void setStockEstYear(Integer stockEstYear) {
        this.stockEstYear = stockEstYear;
    }

    // Optional: toString() method for debugging
    @Override
    public String toString() {
        return "Stock{" +
                "stockId=" + stockId +
                ", stockName='" + stockName + '\'' +
                ", stockPrice=" + stockPrice +
                ", stockEstYear=" + stockEstYear +
                '}';
    }
}

