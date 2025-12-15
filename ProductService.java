package com.example.inventory.catalog;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional; 
import java.util.concurrent.atomic.AtomicInteger; 

@Service
public class CatalogManagementService {
   
    private static final List<Product> catalogEntries = new ArrayList<>();
    private static final AtomicInteger itemCounter = new AtomicInteger(0);
    
  
    static {
        catalogEntries.add(new Product(itemCounter.incrementAndGet(), "Marker Pen", 55.00F));
        catalogEntries.add(new Product(itemCounter.incrementAndGet(), "Notebook B5", 120.50F));
        catalogEntries.add(new Product(itemCounter.incrementAndGet(), "Stapler", 199.99F));
    }

    
    public List<Product> retrieveAllItems() { 
        return catalogEntries; 
    }

    
    public Product findItemByCode(int code) {
    
        return catalogEntries.stream()
                .filter(entry -> entry.id().equals(code))
                .findFirst()
               
                .orElseThrow(() -> new ItemNotFoundException("Item with code " + code + " not found."));
    }

   
    public Product recordNewItem(String name, float price){
        return recordNewItem(itemCounter.incrementAndGet(), name, price);
    }

 
    public Product recordNewItem(int code, String name, float price) {
        Product newItem = new Product(code, name, price);
        catalogEntries.add(newItem);
        return newItem;
    }

   
    public String deleteItemByCode(int code) {
      
        boolean wasRemoved = catalogEntries.removeIf(item -> item.id().equals(code));
        
        if (!wasRemoved) {
            throw new ItemNotFoundException("Item with code " + code + " not found for deletion.");
        }
        return "Item deleted successfully.";
    }

    
    public Product modifyItemDetails(int code, String newName, float newPrice) {
    
        Optional<Product> optionalProduct = catalogEntries.stream()
                .filter(entry -> entry.id().equals(code))
                .findFirst();

    
        if (optionalProduct.isEmpty()) {
            throw new ItemNotFoundException("Item with code " + code + " not found for update.");
        }

        
        Product oldProduct = optionalProduct.get();
        
     
        String finalName = (newName != null && !newName.isEmpty()) ? newName : oldProduct.name();
        float finalPrice = (newPrice > 0) ? newPrice : oldProduct.price();
        
       
        catalogEntries.remove(oldProduct);
        Product updatedProduct = new Product(code, finalName, finalPrice);
        catalogEntries.add(updatedProduct);
        
        return updatedProduct;
    }
}


class ItemNotFoundException extends RuntimeException {
    public ItemNotFoundException(String message) {
        super(message);
    }
}