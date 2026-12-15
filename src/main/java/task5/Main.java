package task5;

public class Main {
    public static void main(String[] args){
        Box<Integer> box1 = new Box<>();
        Box<String> box2 = new Box<>();

        box1.set(123);
        box2.set("Тест");

        System.out.println(box1.get());
        System.out.println(box2.get());


    }
}



/*
Разработайте дженерик класс Box, который может хранить объекты любого типа.
Класс должен иметь методы для установки и получения значения объекта, хранящегося внутри.

 */