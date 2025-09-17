/*package stock_rest.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "STOCK_HOLDING_MASTER")
public class StockHolding {

    @Id
    @Column(name = "HOLDING_ID")
    private Long holdingId;

    @ManyToOne
    @JoinColumn(name = "STOCK_ID")
    private Stock stock;

    @ManyToOne
    @JoinColumn(name = "DMAT_ACC_NO")
    private StockHolder stockHolder;

    @Column(name = "QUANTITY")
    private Integer quantity;

    // Default constructor
    public StockHolding() {}

    // Parameterized constructor
    public StockHolding(Long holdingId, Stock stock, StockHolder stockHolder, Integer quantity) {
        this.holdingId = holdingId;
        this.stock = stock;
        this.stockHolder = stockHolder;
        this.quantity = quantity;
    }

    // Getters and Setters
    public Long getHoldingId() {
        return holdingId;
    }

    public void setHoldingId(Long holdingId) {
        this.holdingId = holdingId;
    }

    public Stock getStock() {
        return stock;
    }

    public void setStock(Stock stock) {
        this.stock = stock;
    }

    public StockHolder getStockHolder() {
        return stockHolder;
    }

    public void setStockHolder(StockHolder stockHolder) {
        this.stockHolder = stockHolder;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    // Optional: toString() method for debugging
    @Override
    public String toString() {
        return "StockHolding{" +
                "holdingId=" + holdingId +
                ", stock=" + stock +
                ", stockHolder=" + stockHolder +
                ", quantity=" + quantity +
                '}';
    }
}
*/
package stock_rest.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "STOCK_HOLDING_MASTER")
public class StockHolding {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "HOLDING_ID")
    private Long holdingId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "STOCK_ID", nullable = false)
    private Stock stock;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "DMAT_ACC_NO", nullable = false)
    private StockHolder stockHolder;

    @Column(name = "QUANTITY", nullable = false)
    private Integer quantity;

    // Constructors
    public StockHolding() {}

    public StockHolding(Stock stock, StockHolder stockHolder, Integer quantity) {
        this.stock = stock;
        this.stockHolder = stockHolder;
        this.quantity = quantity;
    }

    // Getters and Setters
    public Long getHoldingId() {
        return holdingId;
    }

    public void setHoldingId(Long holdingId) {
        this.holdingId = holdingId;
    }

    public Stock getStock() {
        return stock;
    }

    public void setStock(Stock stock) {
        this.stock = stock;
    }

    public StockHolder getStockHolder() {
        return stockHolder;
    }

    public void setStockHolder(StockHolder stockHolder) {
        this.stockHolder = stockHolder;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    // Convenience methods
    public Long getStockId() {
        return stock != null ? stock.getStockId() : null;
    }

    public String getStockName() {
        return stock != null ? stock.getStockName() : null;
    }

    public Double getStockPrice() {
        return stock != null ? stock.getStockPrice() : null;
    }

    @Override
    public String toString() {
        return "StockHolding{" +
                "holdingId=" + holdingId +
                ", stockId=" + getStockId() +
                ", stockHolder=" + (stockHolder != null ? stockHolder.getDmatAccNo() : null) +
                ", quantity=" + quantity +
                '}';
    }
}
