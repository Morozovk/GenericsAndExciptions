package task2;

import java.util.Scanner;

public class Calculator {
    Scanner scanner = new Scanner(System.in);

    public int input(){
        System.out.println("Введите число");
        return scanner.nextInt();
    }

    public void divide (int a, int b){
        try {
            int sum = a / b;
            System.out.println(sum);
        }
        catch(ArithmeticException e){
            System.out.println("Делить на ноль нельзя !");
        }
    }
}
