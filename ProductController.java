package com.example.inventory.catalog; 

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;


@Controller
public class InventoryResolver {
   
    private final ProductService catalogManager;

    @Autowired
   
    public InventoryResolver(ProductService catalogManager) {
        this.catalogManager = catalogManager;
    }

    
    @QueryMapping
    public List<Product> listAllItems() { 
        return this.catalogManager.getProducts(); 
    }

    
    @QueryMapping
    public Product findItemByCode(@Argument int itemCode) { 
       
        return this.catalogManager.getProductById(itemCode); 
    }

   
    @MutationMapping
    public Product createNewItem(@Argument String itemName, @Argument float unitPrice) { 
      
        return this.catalogManager.addProduct(itemName, unitPrice); 
    }

   
    @MutationMapping
    public String removeEntry(@Argument int itemCode) { 
      
        return this.catalogManager.deleteProductById(itemCode); 
    }

    
    @MutationMapping
    public Product modifyEntry(@Argument int itemCode, @Argument String itemName, @Argument float unitPrice) { 
        
        return this.catalogManager.updateProductById(itemCode, itemName, unitPrice); 
    }
}