package task4;

public class Main {
    public static void main(String[] args){
    Email email = new Email();

    String emailUser = email.input();
    try {
        email.check(emailUser);
    }
    catch(InvalidEmailException e){
        System.out.println(e.getMessage());

    }
    }
}




/*
Напишите функцию, которая принимает строку в качестве аргумента и проверяет, является ли строка правильным электронным
адресом. Если строка не удовлетворяет критериям, функция должна выбрасывать непроверяемое исключение.
 */