package stock_rest.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import stock_rest.entity.Stock;

public interface StockRepository extends JpaRepository<Stock, Long> {
    // You can add custom query methods here if needed
}
