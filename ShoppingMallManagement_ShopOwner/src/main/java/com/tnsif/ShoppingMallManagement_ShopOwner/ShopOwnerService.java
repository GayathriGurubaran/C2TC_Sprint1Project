package com.tnsif.ShoppingMallManagement_ShopOwner;



import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.tnsif.ShoppingMallManagement_ShopOwner.ShopOwner;
import com.tnsif.ShoppingMallManagement_ShopOwner.ShopOwnerRepo;
import jakarta.transaction.Transactional;

@Service
@Transactional
public class ShopOwnerService {

    @Autowired
    private ShopOwnerRepo repo;

    // Get all shop owners
    public List<ShopOwner> listAll() {
        return repo.findAll();
    }

    // Save shop owner
    public void save(ShopOwner owner) {
        repo.save(owner);
    }

    // Get shop owner by ID
    public ShopOwner get(Integer id) {
        return repo.findById(id).get();
    }

    // Delete shop owner
    public void delete(Integer id) {
        repo.deleteById(id);
    }

    // Update shop owner
    public void update(ShopOwner owner) {
        repo.save(owner);
    }
}

