package stock_rest.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import stock_rest.entity.StockHolder;
import stock_rest.repository.StockHolderRepository;

import java.util.List;
import java.util.Optional;

@Service
public class StockHolderService {

    @Autowired
    private StockHolderRepository stockHolderRepository;

    // ✅ Get all stock holders
    public List<StockHolder> getAllStockHolders() {
        return stockHolderRepository.findAll();
    }

    // ✅ Get stock holder by DMat Account No
    public Optional<StockHolder> getStockHolderById(Long dmatAccNo) {
        return stockHolderRepository.findById(dmatAccNo);
    }

    // ✅ Create new stock holder (Registration)
    public StockHolder createStockHolder(StockHolder stockHolder) {
        return stockHolderRepository.save(stockHolder);
    }

    // ✅ Delete stock holder
    public void deleteStockHolder(Long dmatAccNo) {
        stockHolderRepository.deleteById(dmatAccNo);
    }

    // ✅ Authenticate user by username and password
    public boolean authenticate(String holderUid, String holderPwd) {
        StockHolder holder = stockHolderRepository.findByHolderUid(holderUid);
        return holder != null && holder.getHolderPwd().equals(holderPwd);
    }

    // ✅ Update profile details (email, mobile, name)
    public StockHolder updateProfile(Long dmatAccNo, StockHolder updatedData) {
        Optional<StockHolder> optionalHolder = stockHolderRepository.findById(dmatAccNo);
        if (optionalHolder.isPresent()) {
            StockHolder holder = optionalHolder.get();
            holder.setHolderFname(updatedData.getHolderFname());
            holder.setHolderLname(updatedData.getHolderLname());
            holder.setHolderEmail(updatedData.getHolderEmail());
            holder.setHolderMobile(updatedData.getHolderMobile());
            return stockHolderRepository.save(holder);
        } else {
            throw new RuntimeException("StockHolder not found with DMat No: " + dmatAccNo);
        }
    }

    // ✅ Check if username is already taken
    public boolean isUsernameTaken(String holderUid) {
        return stockHolderRepository.findByHolderUid(holderUid) != null;
    }

    // ✅ Check if email is already registered
    public boolean isEmailTaken(String holderEmail) {
        return stockHolderRepository.findByHolderEmail(holderEmail) != null;
    }

    // ✅ Check if mobile number is already registered
    public boolean isMobileTaken(String holderMobile) {
        return stockHolderRepository.findByHolderMobile(holderMobile) != null;
    }

    // ✅ Check if DMat account already exists
    public boolean isDmatAccountExists(Long dmatAccNo) {
        return stockHolderRepository.existsById(dmatAccNo);
    }
    public StockHolder getByHolderUid(String uid) {
    return stockHolderRepository.findByHolderUid(uid);
}

}
