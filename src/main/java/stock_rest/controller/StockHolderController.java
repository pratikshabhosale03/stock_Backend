package stock_rest.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import stock_rest.entity.StockHolder;
import stock_rest.service.StockHolderService;
import java.util.Map;

import java.util.List;
import java.util.Optional;

@RestController
@CrossOrigin(origins = "http://localhost:8000")
@RequestMapping("/stockholders")
public class StockHolderController {

    @Autowired
    private StockHolderService stockHolderService;

    @GetMapping
    public List<StockHolder> getAllStockHolders() {
        return stockHolderService.getAllStockHolders();
    }

    @GetMapping("/{id}")
    public ResponseEntity<StockHolder> getStockHolderById(@PathVariable Long id) {
        Optional<StockHolder> holder = stockHolderService.getStockHolderById(id);
        return holder.map(ResponseEntity::ok)
                     .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<StockHolder> createStockHolder(@RequestBody StockHolder stockHolder) {
        StockHolder created = stockHolderService.createStockHolder(stockHolder);
        return ResponseEntity.status(201).body(created);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStockHolder(@PathVariable Long id) {
        stockHolderService.deleteStockHolder(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/login")
public ResponseEntity<?> login(@RequestBody Map<String, String> credentials) {
    String uid = credentials.get("holderUid");
    String pwd = credentials.get("holderPwd");

    boolean isValid = stockHolderService.authenticate(uid, pwd);
    if (isValid) {
        StockHolder holder = stockHolderService.getByHolderUid(uid);
        return ResponseEntity.ok(holder.getDmatAccNo());
    } else {
        return ResponseEntity.status(401).body("Invalid credentials");
    }
}

}
