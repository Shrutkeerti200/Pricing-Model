/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model.ProductManagement;

import model.OrderManagement.OrderItem;

/**
 *
 * @author SS
 */
public class ProductReviewPerformance {
    
    private Product product;
    private int frequencyBelowTarget;
    private int frequencyAboveTarget;
    private double totalRevenue;
    private double marginProfit;

    public ProductReviewPerformance(Product product) {
        this.product = product;
        calculateProductPerformance();
    }
    
    private void calculateProductPerformance(){
        frequencyAboveTarget = 0;
        frequencyBelowTarget = 0;
        totalRevenue = 0;
        marginProfit = 0;
        
        for(OrderItem order : product.getOrderitemsList()){
            Product product = order.getSelectedProduct();
            
            double actualPrice = order.getActualPrice();
            double targetPrice = product.getTargetPrice();
            double floorPrice = product.getFloorPrice();
            
            totalRevenue = actualPrice * order.getQuantity();
            marginProfit = marginProfit + (targetPrice-totalRevenue);
            
            if(actualPrice < targetPrice){
                frequencyBelowTarget++;
            } else{
                frequencyAboveTarget++;
            }
        }
    }
    
    public double getTotalRevenue(){
        return totalRevenue;
    }

    public int getFrequencyBelowTarget() {
        return frequencyBelowTarget;
    }

    public int getFrequencyAboveTarget() {
        return frequencyAboveTarget;
    }

    public double getMarginProfit() {
        return marginProfit;
    }
    
    public String getProductName(){
        return product.getName();
    }
}
