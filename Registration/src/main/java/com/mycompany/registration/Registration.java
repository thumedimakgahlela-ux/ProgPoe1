/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.registration;
import java.util.Scanner;
/**
 *
 * @author Thumedi
 */
public class Registration {

    public static void main(String[] args) {
     Scanner input = new Scanner(System.in);
     Module module = new Module ();
        System.out.println("register");
          
        System.out.println("Enter your first name:");
       module.FirstName  = input.next();
       
        System.out.println("Enter your last name");
        module.LastName = input.next();
        
        System.out.println("Enter your username:");
        module.Username = input.next();
           while (!module.checkUsername()) { 
            System.out.println("Username incorrect ");
            System.out.print("enter username: ");
            module.Username=input.next();
        }
        System.out.println("Enter your password:");
        module.Password =input.next();
       while(!module.checkPasswordComplexity()){
            System.out.println("in correct pasword");
         System.out.println("enter password:");
         module.Password=input.next();
            
    }
        
        System.out.println("Enter your phone number:");
        module.Cellphone = input.next();
        while (!module.checkCellPhone()) { 
            System.out.println("Cellphone number incorrectlly formatted or does not contain international code.");
            System.out.print("enter Cellphone number:");
            module.Cellphone=input.next();
        }
         System.out.println(module.registerUser());
        
        // login
        
        System.out.println(" Login.");
 System.out.println("Enter your username:");
        module.correctUsername = input.next();
         System.out.println("Enter your password:");
        module.correctPassword =input.next();
         System.out.println("Enter your phone number:");
        module.numbers = input.next();
        System.out.println(module.returnLoginStatus());
        
        while (!module.loginUser()){
                  System.out.println(" Try to Login again");
 System.out.println("Enter your username:");
        module.correctUsername = input.next();
         System.out.println("Enter your password:");
        module.correctPassword =input.next();
         System.out.println("Enter your phone number:");
        module.numbers = input.next();
        System.out.println(module.returnLoginStatus());
            
        }
        
        
    }
}
