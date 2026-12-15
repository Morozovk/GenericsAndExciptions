package task2;

public class Main {
    public static void main(String[] args){
        Calculator calculator = new Calculator();

        int a = calculator.input();
        int b = calculator.input();
        calculator.divide(a,b);
    }
}



/*
Напишите метод, который принимает на вход два числа и выполняет их деление.
Обработайте ситуацию, когда второе число равно нулю, чтобы избежать исключения при делении.
 */