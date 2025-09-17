package stock_rest.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import stock_rest.entity.StockHolder;

@Repository
public interface StockHolderRepository extends JpaRepository<StockHolder, Long> {

    // 🔍 Find StockHolder by username (holderUid)
    StockHolder findByHolderUid(String holderUid);

    // 🔍 Find StockHolder by email (holderEmail)
    StockHolder findByHolderEmail(String holderEmail);

    // ✅ Optional: Check if mobile number is already registered
    StockHolder findByHolderMobile(String holderMobile);
}

