package com.example.inventory.catalog; 


public record CatalogEntry(
      
        Integer itemCode, 
        String itemName, 
        Float unitValue 
) {}