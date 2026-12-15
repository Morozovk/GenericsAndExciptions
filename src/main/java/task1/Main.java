package task1;


import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {
    try(FileReader reader = new FileReader("data.txt")){
        System.out.println("Файл открыт");
    }
    catch(FileNotFoundException e){
        System.out.println("Файл отсутствует");
    }
    catch(IOException e){
        System.out.println("Ошибка при закрытии файла");
    }
    }
}



/*
Напишите программу, которая пытается открыть файл с именем "data.txt". Если файл не найден,
программа должна обработать исключение и вывести сообщение: "Файл не найден".
 */



/*
Используй класс FileReader из пакета java.io.
Метод new FileReader("data.txt") может выбросить проверяемое исключение FileNotFoundException.
Оберни этот вызов в блок try-catch.
В catch выведи сообщение о том, что файл не найден.
 */