package com.tnsif.ShoppingMallManagement_ShopOwner;



import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class ShopOwner {

    @Id
    @Column(name = "owner_id")
    private int ownerId;

    @Column(name = "owner_name")
    private String ownerName;

    @Column(name = "shop_name")
    private String shopName;

    @Column(name = "category")
    private String category;

    @Column(name = "floor_no")
    private int floorNo;

    public ShopOwner() {
        super();
    }

    public ShopOwner(int ownerId, String ownerName, String shopName, String category, int floorNo) {
        super();
        this.ownerId = ownerId;
        this.ownerName = ownerName;
        this.shopName = shopName;
        this.category = category;
        this.floorNo = floorNo;
    }

    public int getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(int ownerId) {
        this.ownerId = ownerId;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public String getShopName() {
        return shopName;
    }

    public void setShopName(String shopName) {
        this.shopName = shopName;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public int getFloorNo() {
        return floorNo;
    }

    public void setFloorNo(int floorNo) {
        this.floorNo = floorNo;
    }

    @Override
    public String toString() {
        return "ShopOwner [ownerId=" + ownerId + ", ownerName=" + ownerName + ", shopName=" + shopName
                + ", category=" + category + ", floorNo=" + floorNo + "]";
    }
}
