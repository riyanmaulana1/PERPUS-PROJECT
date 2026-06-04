import java.util.Scanner;

import CRUD.View;
import Utils.Utils;

public class Main {
    static Scanner Input;
    public static void main(String[] args) {
        int UserInput;
        Input = new Scanner(System.in);
        Utils.cls();
        do{
            System.out.println("===SISTEM MANAJEMEN==");
            System.out.println("0. Exit\n1. LogIn\n2. New User\n");
            System.out.print("Option:");
            UserInput = Input.nextInt();
            switch(UserInput){
                case 1 -> View.login();
                case 2 -> View.newuser();
                case 0 -> System.out.println(Utils.salamWaktu()+" dan Selamat Tinggal");
                default -> System.out.println("Input tidak valid harap ulangi! ");
            }
        }while(UserInput !=0);

    }
}
