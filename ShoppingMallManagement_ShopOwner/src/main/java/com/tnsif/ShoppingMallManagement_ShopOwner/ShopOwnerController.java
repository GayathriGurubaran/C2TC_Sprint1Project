package com.tnsif.ShoppingMallManagement_ShopOwner;



import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.tnsif.ShoppingMallManagement_ShopOwner.ShopOwner;
import com.tnsif.ShoppingMallManagement_ShopOwner.ShopOwnerService;
import jakarta.persistence.NoResultException;

@RestController
public class ShopOwnerController {

    @Autowired
    private ShopOwnerService service;

    @GetMapping("/shopowners")
    public List<ShopOwner> list() {
        return service.listAll();
    }

    @PostMapping("/shopowners")
    public void add(@RequestBody ShopOwner owner) {
        service.save(owner);
    }

    @GetMapping("/shopowners/{id}")
    public ResponseEntity<ShopOwner> get(@PathVariable Integer id) {
        try {
            ShopOwner owner = service.get(id);
            return new ResponseEntity<>(owner, HttpStatus.OK);
        } catch (NoResultException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/shopowners/{id}")
    public void delete(@PathVariable Integer id) {
        service.delete(id);
    }

    @PutMapping("/shopowners/{id}")
    public ResponseEntity<ShopOwner> update(@PathVariable Integer id, @RequestBody ShopOwner updatedOwner) {
        try {
            ShopOwner existing = service.get(id);
            existing.setOwnerName(updatedOwner.getOwnerName());
            existing.setShopName(updatedOwner.getShopName());
            existing.setCategory(updatedOwner.getCategory());
            existing.setFloorNo(updatedOwner.getFloorNo());
            service.update(existing);
            return new ResponseEntity<>(existing, HttpStatus.OK);
        } catch (NoResultException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}

