package task4;

import java.util.Scanner;

public class Email {
    Scanner scanner = new Scanner(System.in);

    public String input() {
        System.out.println("Введите email");
        return scanner.nextLine();
    }

    public void check(String emailUser) throws InvalidEmailException {
        if (!emailUser.contains("@mail.ru")) {
            throw new InvalidEmailException("Отсутствуют обязательные символы");
        } else {
            System.out.println("Email корректный");
        }
    }
}
