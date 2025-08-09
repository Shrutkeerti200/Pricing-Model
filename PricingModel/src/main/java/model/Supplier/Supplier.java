/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package model.Supplier;

import java.util.ArrayList;
import model.OrderManagement.Order;
import model.OrderManagement.OrderItem;
import model.ProductManagement.Product;

import model.ProductManagement.ProductCatalog;
import model.ProductManagement.ProductSummary;
import model.ProductManagement.ProductsReport;
import model.OrderManagement.MasterOrderList;

/**
 *
 * @author kal bugrara
 */
public class Supplier {
    String name;
    ProductCatalog productcatalog;
   ProductsReport productsreport;
   
    public Supplier(String n){
        name = n;
        productcatalog = new ProductCatalog("software");
        
    }
    
    public ProductsReport prepareProductsReport(){
        
        productsreport = productcatalog.generatProductPerformanceReport();
        return productsreport;
    }
    
    public ArrayList<ProductSummary> getProductsAlwaysAboveTarget(){
       
        if(productsreport==null) productsreport = prepareProductsReport();
       return productsreport.getProductsAlwaysAboveTarget();
       
    }
    
    public String getName(){
        return name;
    }
    
    public ProductCatalog getProductCatalog(){
        return productcatalog;
    }
    //add supplier product ..
    
    //update supplier product ...
    @Override
   public String toString(){
       return name;
       
   }

    public int getTotalProducts() {
        
        int count =0;
        
        for (Product p : productcatalog.getProductList() ){
            count++;
            
        }
        return count;
        
        
    }

    public int getTotalRevenue(MasterOrderList masterOrderList) {
        
        int totalRevenue = 0;

        // Iterate through all products of the supplier
        for (Product product : productcatalog.getProductList()) {
            // Check all orders and sum revenue for this product
            for (Order order : masterOrderList.getOrders()) {
                for (OrderItem orderItem : order.getOrderitems()) {
                    if (orderItem.getSelectedProduct().equals(product)) {
                        totalRevenue += orderItem.getOrderItemTotal();
                    }
                }
            }
        }

        return totalRevenue; 
        
    }

    public Object getTotalTargetedRevenue(MasterOrderList masterOrderList) {
        int totalRevenue = 0;

        // Iterate through all products of the supplier
        for (Product product : productcatalog.getProductList()) {
            // Check all orders and sum revenue for this product
            for (Order order : masterOrderList.getOrders()) {
                for (OrderItem orderItem : order.getOrderitems()) {
                    if (orderItem.getSelectedProduct().equals(product)) {
                        totalRevenue += orderItem.getOrderItemTargetTotal();
                    }
                }
            }
        }

        return totalRevenue; 
        
    }

    public int getTotalProductsSold(Supplier s, MasterOrderList masterOrderList) {
        int totalProductsSold = 0;

    // Iterate through all products of the supplier
    for (Product product : s.getProductCatalog().getProductList()) {
        // Check all orders and sum quantities for this product
        for (Order order : masterOrderList.getOrders()) {
            for (OrderItem orderItem : order.getOrderitems()) {
                if (orderItem.getSelectedProduct().equals(product)) {
                    totalProductsSold += orderItem.getQuantity();
                }
            }
        }
    }

    return totalProductsSold;
        
        
    }

    public Object getTotalProductsUnsold(Supplier s, MasterOrderList masterOrderList) {
        
        int totalUnsoldProducts = 0;

    // Iterate through all products of the supplier
    for (Product product : s.getProductCatalog().getProductList()) {
        int soldQuantity = 0;

        // Check all orders and sum quantities for this product
        for (Order order : masterOrderList.getOrders()) {
            for (OrderItem orderItem : order.getOrderitems()) {
                if (orderItem.getSelectedProduct().equals(product)) {
                    soldQuantity += orderItem.getQuantity();
                }
            }
        }

        // Calculate the remaining quantity for this product
        int unsoldQuantity = product.getAvail() - soldQuantity;
        totalUnsoldProducts += Math.max(unsoldQuantity, 0); // Avoid negative values
    }

    return totalUnsoldProducts;
        
    }
    
    
    
    
    
}
