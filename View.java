import java.util.Scanner;
import Utils.Utils;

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
        Utils.cls();
        System.out.println("===New user===");
        System.out.println("Username :");
        String usernameInput = Input.next();
        System.out.println("Email :");
        String emailInput = Input.next();
        System.out.println("password :");
        String passwordInput = Input.next();
        System.out.println("===Peran Akun===\n1. Admin \n2.normal User\nOpsi :");
        int roleInput = Input.nextInt();

    }
}
