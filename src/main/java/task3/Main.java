package task3;

public class Main {
    public static void main(String[] args){
        Age age = new Age();

        try {
            age.check(160);
        }
        catch(InvalidAgeException e){
            System.out.println(e.getMessage());
        }
    }
}



/*
Разработайте метод, который проверяет валидность возраста пользователя.
Если возраст меньше 0 или больше 150, метод должен выбрасывать проверяемое исключение.
 */