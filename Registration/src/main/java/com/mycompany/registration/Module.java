/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.registration;

/**
 *
 * @author Thumedi
 */
public class Module {
   //Declarations and initialization
    String FirstName=" ";
    String LastName=" ";
    String Username;
    String Password;
    String Cellphone;
    String numbers;
    String correctPassword;
    String correctUsername;

    
 public boolean checkUsername() {
   if ( Username == null){
       return false;
   } 
   return Username.length() <=5 && Username.contains("_");
  }
 public boolean checkPasswordComplexity () {
 if (Password == null || Password.length() <8) {
     return false;
    }  
     boolean hasUpperCase = false;
     boolean hasDigit = false;
     boolean hasSpecial = false;
     for (char c:Password.toCharArray()) {
         if (Character.isUpperCase(c)){
             hasUpperCase = true;
         } else if (Character.isDigit(c)) {
             hasDigit =true;
             
         }else if (!Character.isLetterOrDigit(c)) {
             hasSpecial = true;
         }
     }
     return hasUpperCase && hasDigit && hasSpecial;
 } 
 public boolean numbers(String str){
     if (str == null || str.isEmpty()) return false;
     for (char c : str.toCharArray()){
        if (!Character.isDigit(c)) return false;
      } return true;
      
 }
  public boolean checkCellPhone () {
   if (Cellphone.startsWith("+27"))
   {
       String code = Cellphone.substring(3);
       return code.length() <= 10 && numbers(code);
   }  return false;    

  }
  public String registerUser() {
        StringBuilder response = new StringBuilder();

        if (!checkUsername()) {
            return "Username is not correctly formatted, please ensure that your username contains an underscore and is no more than 5 characters in length.";
        }else{
            
        
        response.append("Username successfully captured.\n");
        }
        if (!checkPasswordComplexity()) {
            return "Password is not correctly formatted, please ensure that the password contains at least 8 characters, a capital letter, a number, and a special character.";
        }else{
        response.append("Password successfully captured.\n");
        }
        if (checkCellPhone()) {
            response.append("Cell phone number successfully added.");
        } else {
            response.append("Cell phone number incorrectly formatted or does not contain international code.");
        }

        return response.toString();
    }
 
 
 
   public boolean loginUser(){
       return Username != null && Password != null && Cellphone != null &&
               Username.equals(correctUsername) &&
               Password.equals(correctPassword) &&
               Cellphone.equals(numbers);
    }
  public String returnLoginStatus(){
     if (loginUser()) {
            return "Successful login\nWelcome " + FirstName + ", " + LastName + ", it is great to see you.";
        } else {
            return "A failed login\nUsername or Password incorrect, please try again.";
 }
 }}

 
 