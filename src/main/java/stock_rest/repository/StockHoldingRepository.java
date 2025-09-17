package stock_rest.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import stock_rest.entity.StockHolding;

import java.util.List;
import java.util.Optional;

@Repository
public interface StockHoldingRepository extends JpaRepository<StockHolding, Long> {

    // ✅ Corrected: Get all holdings for a specific DMAT account
    List<StockHolding> findByStockHolder_DmatAccNo(Long dmatAccNo);

    // ✅ Corrected: Get a specific holding for a DMAT account and stock
    Optional<StockHolding> findByStockHolder_DmatAccNoAndStock_StockId(Long dmatAccNo, Long stockId);
}
