package stock_rest.dto;

public class BuySellRequest {
    private Long dmatAccNo;
    private Long stockId;
    private int quantity;

    public BuySellRequest() {
    }

    public BuySellRequest(Long dmatAccNo, Long stockId, int quantity) {
        this.dmatAccNo = dmatAccNo;
        this.stockId = stockId;
        this.quantity = quantity;
    }

    public Long getDmatAccNo() {
        return dmatAccNo;
    }

    public void setDmatAccNo(Long dmatAccNo) {
        this.dmatAccNo = dmatAccNo;
    }

    public Long getStockId() {
        return stockId;
    }

    public void setStockId(Long stockId) {
        this.stockId = stockId;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}
