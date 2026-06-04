package CRUD;
import java.util.Scanner;

import Utils.Utils;
import DAO.UserDAO;

public class View {
    static Scanner Input = new Scanner(System.in);
    public static void login(){
        Utils.cls();
        System.out.println("===Log In===");
        System.out.print("Username :");
        String usernameInput = Input.next();
        System.out.print("password :");
        String passwordInput = Input.next();
        Operation.login(usernameInput,passwordInput);
        
    } 
    
    public static void newuser(){
        String emailPatern = "[a-zA-Z0-9]+[@]+[a-zA-Z0-9]+[.]+[a-zA-Z0-9]+$";
        String emailInput;
        
        Utils.cls();
        System.out.println("===New user===");
        System.out.println("Username :");
        String usernameInput = Input.next();
        do{
            System.out.println("Email :");
            emailInput = Input.next();
            if(!emailInput.matches(emailPatern)){
                System.out.println("Format email salah!");
                continue;
            }break;
        }while(true);
        System.out.println("password :");
        String passwordInput = Input.next();
        User userBaru = new User(usernameInput, emailInput, passwordInput, 1);
        UserDAO.create(userBaru);
    }
}

