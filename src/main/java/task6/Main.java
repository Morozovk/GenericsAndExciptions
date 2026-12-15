package task6;


public class Main {
    public static <T> void printArray(T[] array) {
        for (T elements : array) {
        System.out.println(elements);
        }
    }

    public static void main(String[] args){
        String names[] = {"Кирилл", "Анна", "Николай"};
        Integer number[] = {1,2,3};

        printArray(names);
        printArray(number);
    }
}



/*
Напишите дженерик метод printArray,
который принимает массив элементов любого типа и выводит каждый элемент массива на консоль.
 */