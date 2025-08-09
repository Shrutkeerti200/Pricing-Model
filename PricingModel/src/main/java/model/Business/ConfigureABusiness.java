/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package model.Business;

import java.util.Random;
import model.Business.Business;
import model.CustomerManagement.CustomerDirectory;
import model.CustomerManagement.CustomerProfile;
import model.MarketingManagement.MarketingPersonDirectory;
import model.MarketingManagement.MarketingPersonProfile;
import model.OrderManagement.MasterOrderList;
import model.OrderManagement.Order;
import model.OrderManagement.OrderItem;
import model.Personnel.EmployeeDirectory;
import model.Personnel.EmployeeProfile;
import model.Personnel.Person;
import model.Personnel.PersonDirectory;
import model.ProductManagement.Product;
import model.ProductManagement.ProductCatalog;
import model.SalesManagement.SalesPersonDirectory;
import model.SalesManagement.SalesPersonProfile;
import model.Supplier.Supplier;
import model.Supplier.SupplierDirectory;
import model.UserAccountManagement.UserAccount;
import model.UserAccountManagement.UserAccountDirectory;

/**
 *
 * @author kal bugrara
 */
public class ConfigureABusiness {

  public static Business initialize() {
    Business business = new Business("Xerox");
    /*Business.generateDemoData();*/
    
    
            // Create Persons and Customers
        PersonDirectory personDirectory = business.getPersonDirectory();
        CustomerDirectory customerDirectory = business.getCustomerDirectory();

        for (int i = 1; i <= 10; i++) { // 10 customers only
            Person person = personDirectory.newPerson("Cust00" + i);
            customerDirectory.newCustomerProfile(person);
        }

        // Create Suppliers and Products
        SupplierDirectory supplierDirectory = business.getSupplierDirectory();
        for (int i = 1; i <= 5; i++) { // 5 suppliers
            String supplierName = "Supplier" + i;
            Supplier supplier = supplierDirectory.newSupplier(supplierName);
            ProductCatalog catalog = supplier.getProductCatalog();

            for (int j = 1; j <= 10; j++) { // 10 products per supplier
                String productName = "Product" + i + j; // Example: Product11, Product12, ..., Product510
                int floorPrice = 100 * j; // Floor price increases with product index
                int ceilingPrice = 200 * j;
                int targetPrice = 150 * j;
                catalog.newProduct(productName, floorPrice, ceilingPrice, targetPrice);
            }
        }
        

        // Generate Demo Orders
        createDemoOrders(business);

        return business;
    }

    private static void createDemoOrders(Business business) {
        Random random = new Random();
        MasterOrderList masterOrderList = business.getMasterOrderList();

        for (Supplier supplier : business.getSupplierDirectory().getSupplierList()) {
            for (Product product : supplier.getProductCatalog().getProductList()) {
                int salesCount = random.nextInt(3) + 3; // At least 3 sales per prod uct

                for (int i = 0; i < salesCount; i++) {
                    CustomerProfile customer = business.getCustomerDirectory()
                                                       .getCustomerList()
                                                       .get(random.nextInt(10)); // Random customer from 10
                    Order order = masterOrderList.newOrder(customer);

                    // Add product to order with varying quantities and prices
                    int quantity = random.nextInt(3) + 1;
                    int price = product.getTargetPrice() + random.nextInt(200) - 100; // Slight variation
                    order.newOrderItem(product, quantity, price);
                }
            }
        }

        System.out.println("Demo orders created!");
       
    }  
}
