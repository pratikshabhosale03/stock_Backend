package stock_rest.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import stock_rest.dto.HoldingDTO;
import stock_rest.entity.Stock;
import stock_rest.entity.StockHolder;
import stock_rest.entity.StockHolding;
import stock_rest.repository.StockRepository;
import stock_rest.repository.StockHolderRepository;
import stock_rest.repository.StockHoldingRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class StockHoldingService {

    @Autowired
    private StockHoldingRepository stockHoldingRepository;

    @Autowired
    private StockRepository stockRepository;

    @Autowired
    private StockHolderRepository stockHolderRepository;

    // Basic CRUD
    public List<StockHolding> getAllStockHoldings() {
        return stockHoldingRepository.findAll();
    }

    public Optional<StockHolding> getStockHoldingById(Long holdingId) {
        return stockHoldingRepository.findById(holdingId);
    }

    public StockHolding createStockHolding(StockHolding holding) {
        return stockHoldingRepository.save(holding);
    }

    public void deleteStockHolding(Long holdingId) {
        stockHoldingRepository.deleteById(holdingId);
    }

    // View holdings with valuation
    public List<HoldingDTO> getHoldingsWithValuation(Long dmatAccNo) {
        List<StockHolding> holdings = stockHoldingRepository.findByStockHolder_DmatAccNo(dmatAccNo);
        List<HoldingDTO> result = new ArrayList<>();

        for (StockHolding h : holdings) {
            Stock stock = h.getStock(); // already available via relationship
            if (stock != null) {
                double valuation = h.getQuantity() * stock.getStockPrice();
                result.add(new HoldingDTO(
                        stock.getStockName(),
                        h.getQuantity(),
                        stock.getStockPrice(),
                        valuation
                ));
            }
        }
        return result;
    }

    // Buy shares
    public void buyShares(Long dmatAccNo, Long stockId, int quantity) {
        Optional<StockHolding> existing = stockHoldingRepository
                .findByStockHolder_DmatAccNoAndStock_StockId(dmatAccNo, stockId);

        if (existing.isPresent()) {
            StockHolding holding = existing.get();
            holding.setQuantity(holding.getQuantity() + quantity);
            stockHoldingRepository.save(holding);
        } else {
            Stock stock = stockRepository.findById(stockId)
                    .orElseThrow(() -> new RuntimeException("Stock not found"));
            StockHolder holder = stockHolderRepository.findById(dmatAccNo)
                    .orElseThrow(() -> new RuntimeException("StockHolder not found"));

            StockHolding newHolding = new StockHolding(stock, holder, quantity);
            stockHoldingRepository.save(newHolding);
        }
    }

    // Sell shares
    public void sellShares(Long dmatAccNo, Long stockId, int quantity) {
        Optional<StockHolding> existing = stockHoldingRepository
                .findByStockHolder_DmatAccNoAndStock_StockId(dmatAccNo, stockId);

        if (existing.isPresent()) {
            StockHolding holding = existing.get();
            if (holding.getQuantity() >= quantity) {
                holding.setQuantity(holding.getQuantity() - quantity);
                if (holding.getQuantity() == 0) {
                    stockHoldingRepository.delete(holding);
                } else {
                    stockHoldingRepository.save(holding);
                }
            } else {
                throw new RuntimeException("Not enough shares to sell");
            }
        } else {
            throw new RuntimeException("No holdings found for this stock");
        }
    }
}
