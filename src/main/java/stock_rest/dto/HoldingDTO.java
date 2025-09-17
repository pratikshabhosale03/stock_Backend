package stock_rest.dto;

public class HoldingDTO {
    private String stockName;
    private int quantity;
    private double price;
    private double valuation;

    // Default constructor
    public HoldingDTO() {}

    // Constructor that auto-calculates valuation
    public HoldingDTO(String stockName, int quantity, double price) {
        this.stockName = stockName;
        this.quantity = quantity;
        this.price = price;
        this.valuation = quantity * price;
    }

    // Optional constructor if you want to pass valuation manually
    public HoldingDTO(String stockName, int quantity, double price, double valuation) {
        this.stockName = stockName;
        this.quantity = quantity;
        this.price = price;
        this.valuation = valuation;
    }

    // Getters and Setters
    public String getStockName() {
        return stockName;
    }

    public void setStockName(String stockName) {
        this.stockName = stockName;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
        this.valuation = this.quantity * this.price; // Recalculate valuation
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
        this.valuation = this.quantity * this.price; // Recalculate valuation
    }

    public double getValuation() {
        return valuation;
    }

    public void setValuation(double valuation) {
        this.valuation = valuation;
    }

    @Override
    public String toString() {
        return "HoldingDTO{" +
                "stockName='" + stockName + '\'' +
                ", quantity=" + quantity +
                ", price=" + price +
                ", valuation=" + valuation +
                '}';
    }
}
