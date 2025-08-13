/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tools;

import java.util.Scanner;
import model.Customer;

/**
 *
 * @author Hanne
 */
public class Inputter {
    
    private Scanner scanner;
    
    public Inputter(){
        scanner = new Scanner(System.in);
    }
    
    public String input(String message, String errorMsg, String regex ){
        String result;
        boolean reInput = false;
        do {
            System.out.println(message);
            result = scanner.nextLine();
            reInput = !Acceptable.isValid(result, regex);
            if(reInput){
                System.out.println(errorMsg+"Please re-enter...");
            }
        }while(reInput);
        return result;
    }
    
    public Customer inputCustomer(boolean isUpdated){
        
    Customer customer = new Customer();
    
    //Input CustomerCode
    String message = "Enter customer code\n (unique, 5 character, star with C/G/K)\n example : C1234";
    String errorMsg = "Cannot be empty, followed format";
    String regex = Acceptable.customerCodeRegex;
    if(!isUpdated){
    customer.setCustomerCode(input(message,errorMsg,regex));
    }
    //Input Name
    message ="Enter name\n (2-25 characters long)";
    errorMsg = "Cannot be empty, followed format";
    regex = Acceptable.nameRegex;
    customer.setName(input(message, errorMsg, regex));
    
    //Input Phone Number
    message ="Enter phone number\n (10 digit number, belong to VietNam)";
    errorMsg = "Cannot be empty, followed format";
    regex = Acceptable.phoneRegex;
    customer.setPhoneNumber(input(message, errorMsg, regex));
    
    //Input Email
    message ="Enter email\n (format: ...@gmail.com)";
    errorMsg = "Cannot be empty, followed format";
    regex = Acceptable.emailRegex;
    customer.setEmail(input(message, errorMsg, regex));
    
    return customer;
} 
   
}
