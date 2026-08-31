/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.main;

/**
 *
 * @author muthuthuli
 * 25030164 MUTHUTHULI PHATHUTSHEDZO
 */
import java.util.Scanner;
public class Main {

    public static void main(String[] args) {
        
     Scanner scanner = new Scanner(System.in);
     
     Products product = new Products();
     
        int option ;
        
        do {
            product.DisplayMenu();
      
        System.out.println("CHOOSE THE OPTION ");
        option = scanner.nextInt();
        
        switch (option){
        
            case 1 :
                product.CaptureProduct();
                break;
                
            case 2 :
                product.SearchProduct();
                break;
               
            case 3 :
                product.SaveProduct();
                break;
                
            case 4 : 
                product.UpdateProduct();
                break;
 
            case 5 :
                product.DeleteProduct();
                break;
                
            case 6 :
                product.ExitApplication();
                break;
   
            default:
        
               }
            
           }while(option != 6);{
           System.out.println("Invalid option");
    
        }
  
    }
}
