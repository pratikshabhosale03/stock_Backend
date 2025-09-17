package stock_rest.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import stock_rest.dto.BuySellRequest;
import stock_rest.dto.HoldingDTO;
import stock_rest.entity.StockHolding;
import stock_rest.service.StockHoldingService;

import java.util.List;
import java.util.Optional;

@RestController

@RequestMapping("/stockholdings")
@CrossOrigin(origins = "http://localhost:8000") // Allow OJET frontend access
public class StockHoldingController {

    @Autowired
    private StockHoldingService stockHoldingService;

    // 🔍 Get all stock holdings (raw entity)
    @GetMapping
    public List<StockHolding> getAllStockHoldings() {
        return stockHoldingService.getAllStockHoldings();
    }

    // 🔍 Get stock holding by ID
    @GetMapping("/{id}")
    public ResponseEntity<StockHolding> getStockHoldingById(@PathVariable Long id) {
        Optional<StockHolding> holding = stockHoldingService.getStockHoldingById(id);
        return holding.map(ResponseEntity::ok)
                      .orElse(ResponseEntity.notFound().build());
    }

    // ➕ Create a new stock holding
    @PostMapping
    public ResponseEntity<StockHolding> createStockHolding(@RequestBody StockHolding stockHolding) {
        StockHolding created = stockHoldingService.createStockHolding(stockHolding);
        return ResponseEntity.status(201).body(created);
    }

    // ❌ Delete a stock holding
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStockHolding(@PathVariable Long id) {
        stockHoldingService.deleteStockHolding(id);
        return ResponseEntity.noContent().build();
    }

    // 💰 View holdings with valuation for a DMAT account
    @GetMapping("/valuation/{dmatAccNo}")
    public ResponseEntity<List<HoldingDTO>> getHoldingsWithValuation(@PathVariable Long dmatAccNo) {
        List<HoldingDTO> holdings = stockHoldingService.getHoldingsWithValuation(dmatAccNo);
        return ResponseEntity.ok(holdings);
    }

    // 🛒 Buy shares
    @PostMapping("/buy")
    public ResponseEntity<String> buyShares(@RequestBody BuySellRequest request) {
        stockHoldingService.buyShares(request.getDmatAccNo(), request.getStockId(), request.getQuantity());
        return ResponseEntity.ok("Shares bought successfully");
    }

    // 🧾 Sell shares
    @PostMapping("/sell")
    public ResponseEntity<String> sellShares(@RequestBody BuySellRequest request) {
        try {
            stockHoldingService.sellShares(request.getDmatAccNo(), request.getStockId(), request.getQuantity());
            return ResponseEntity.ok("Shares sold successfully");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}

