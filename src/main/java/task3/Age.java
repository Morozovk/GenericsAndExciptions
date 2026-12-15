package task3;

public class Age {
    public void check(int age) throws InvalidAgeException {
        if (0 > age || age > 150)  {
            throw new InvalidAgeException("Не корректный возвраст");
        }
        else{
            System.out.println("Валидный возвраст");
        }

    }
}
