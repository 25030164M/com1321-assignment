/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.main;

/**
 *
 * @author muthu
 */
import java.util.Scanner;
public class Products {
    
    private String[] code = new String[100];
    private String[] name = new String[100];
    private String[] category = new String[100];
    private String[] warranty = new String[100];
    private double[] price = new double[100];
    private int[] stock = new int[100];
    private String[] supplier = new String[100];
    private int productNumber = 0;
    private Scanner scanner = new Scanner(System.in);
 
    public Products() {
    }

    public void DisplayMenu() {
         System.out.println("BRIGHT FUTURE TECHNOLOGIES APPLICATION");
         System.out.println("*****************************************");
         System.out.println("Enter (1) to launch menu or any other key to exist");
         System.out.println("Please select one of the following menu items");
          System.out.println("(1) capture a new product");
          System.out.println("(2) search a product ");
          System.out.println("(3) save for a product ");
          System.out.println("(4) update a product ");
          System.out.println("(5) delete a product ");
          System.out.println("(6) exist application  ");
         
         
    }

    public void CaptureProduct() {
        
         System.out.println("capture a new product");
         System.out.println("**************************************");
         
         System.out.println("Enter the product code : ");
         code[productNumber] = scanner.nextLine();
         
         System.out.println("Enter the product name : ");
         name[productNumber] = scanner.nextLine();
          
          int categoryChoice ;
          
         do{
          System.out.println("Select the product category : ");
          System.out.println("1, Desktop computer");
          System.out.println("2, Laptop");
          System.out.println("3, Tablet");
          System.out.println("4, Printer");
          System.out.println("6, Gaming console");
          
          System.out.println(" Enter thr category : ");
          categoryChoice = scanner.nextInt();
          
          if(categoryChoice < 1 || categoryChoice > 5){
              System.out.println(" invalid category , please try again ");
          }
     }while(categoryChoice < 1 || categoryChoice > 5);
         
        switch (categoryChoice) {
             case 1:
                   category[productNumber] = "Desktop Computer";
             break;
             
             case 2:
                   category[productNumber] = "Laptop";
             break;
             
             case 3:
                   category[productNumber] = "Tablet";
             break;
             
             case 4:
                   category[productNumber] = "Printer";
             break;
             
             case 5:
                   category[productNumber] = "Gaming Console";
             break;
        }       
        
        System.out.println("warranty : ");
        System.out.println("Enter (1) for 6 month or any other key for 2 years ");
        int warrantyChoice = scanner.nextInt();
       
          if (warrantyChoice == 1) {
             warranty[productNumber] = "Six months";
          } else {
             warranty[productNumber] = "Two years";
      }
       
        System.out.println("Enter the price : ");
        price[productNumber] = scanner.nextDouble();
        
        System.out.println("Enter stock : ");
        stock[productNumber] = scanner.nextInt();
        
        System.out.println("Enter supplier : ");
        supplier[productNumber] = scanner.nextLine();
        
        SaveProduct();
        
        System.out.println("Enter (1) to launch menu or any other key to exist");
        
        
    }

    public void SearchProduct() {
        
        System.out.println("Please enter the product code to search : ");
        String searchCode = scanner.nextLine();
        
        boolean find = false; 
        
    for(int i = 0 ;i < productNumber;i++){
        
       if(code[i].equals(searchCode)){
         
           System.out.println("*******************************************");
           System.out.println("PRODUCT SEARCH RESULTS ");
           System.out.println("*******************************************");
           
           System.out.println("PRODUCT CODE : "+ code[i]);
           System.out.println("PRODUCT NAME : "+ name[i]);
           System.out.println("PRODUCT CATEGORY : "+ category[i]);
           System.out.println("PRODUCT WARRANTY :"+ warranty[i]);
           System.out.println("PRODUCT PRICE : "+ price[i]);
           System.out.println("PRODUCT STOCK LEVELS : "+ stock[i]);
           System.out.println("PRODUCT SUPPLIER : "+ supplier[i]);
           
           find = true;
           break;
            }
       } 
       
       if(!find){
           System.out.println("Product cannot be located , invalid product ");
           System.out.println("Enter (1) to launch menu or any other key to exist");
       
      }
    }

    public void SaveProduct() {
        
        productNumber++;
        System.out.println("Product details has been saved successfully ");
    }

    public void UpdateProduct() {
        
         System.out.print("Enter product code: ");
         String searchCode = scanner.nextLine();

         boolean find = false;

         for (int i = 0; i < productNumber; i++) {

            if (code[i].equals(searchCode)) {

               find = true;

               System.out.println("1. Update a product Warranty");
               System.out.println("2. Update a product Price");
               System.out.println("3. Update a product Stock");
               System.out.print("Choose an option: ");
               int option = scanner.nextInt();

             if(option == 1) {
               System.out.println("Enter (1) for 6 month or any other key for 2 years ");
               int warrantyChoice = scanner.nextInt();
            
             if (warrantyChoice == 1) {
                    warranty[i] = "Six months";
                } else {
                    warranty[i] = "Two years";
                }
 
            }else if(option == 2){
                
                System.out.print("Enter new price: ");
                price[i] = scanner.nextDouble();
                
            }else if(option == 3){
                
                System.out.print("Enter new stock: ");
                stock[i] = scanner.nextInt();
            }else {
                System.out.println("Invalid option."); 
            }  
            if (option >= 1 && option <= 3) {
                System.out.println("Product updated successfully.");
            } 
            break;
        }
      }
        if (!find) {
        System.out.println("Product cannot be located.");
            
        }
    }

    public void DeleteProduct() {
        
        System.out.println("Enter product code to delete");
        String searchCode = scanner.nextLine();
        
        boolean find = false ;
        
        for(int i = 0; i < productNumber ; i++){
            
            if(code[i].equals(searchCode)){
                
                find = true ;
                
                System.out.println("Are you sure you want to delete this product ? (yes/no) ");
                String answer = scanner.nextLine();
               
            if(answer.equalsIgnoreCase("yes")){    
                for (int j = i; j < productNumber - 1 ;j++){
                    
                    code[j] = code[j + 1];
                    name[j] = name[j + 1];
                    category[j] = category[j + 1];
                    warranty[j] = warranty[j + 1];
                    price[j] = price[j + 1];
                    stock[j] = stock[j + 1];
                   
                }
                productNumber--;
                
                System.out.println("product deleted successfully.");
             
            }else{
            System.out.println("Product was not deleted.");
            }
            break;
          }
        }
        if(!find){
            System.out.println("Product cannot be located ");
            
        }
    }
        
    public void ExitApplication() {
           
        System.out.println("Thank you for using Extreme IT Products");
       System.out.println("Application closed");
        
    }

}
