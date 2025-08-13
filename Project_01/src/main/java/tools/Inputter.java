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
    
    public String input(String message, String errormsg, String regex){
        String result;
        boolean reInput = false;
        do{
            System.out.println(message);
            result = scanner.nextLine();
            reInput = !Acceptable.isValid(result, regex);
            if(reInput){
                System.out.println(errormsg + "Please re-enter ...");
            }
        }while(reInput);
        return result;
    }
   
}
