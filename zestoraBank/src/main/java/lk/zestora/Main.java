package lk.zestora;

import lk.zestora.controller.Controller;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        Controller controller = new Controller();

        while (true) {

            System.out.println("You Have six options");

            System.out.println(" 1.Create Account: \n 2.Deposite Money: \n 3.Withdrawe Money: \n 4.TransferMoney: \n 5. Exit");

            System.out.println("Enter your choice: ");
            int choice = scan.nextInt();

            switch (choice){
                case 1 :
                    controller.createAccount();
                    break;
                case 2 :
                    controller.deposit();
                    break;
                case 3 :
                    controller.withdraw();
                    break;
                case 4 :
                    controller.transfer();
                    break;
            }
        }
    }

}