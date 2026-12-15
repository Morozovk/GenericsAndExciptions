package task7;

public class Main {
    public static void main(String[] args){
        Pair<String, Integer> player = new Pair<>("Кирилл", 23);

        System.out.println(player.getFirst());
        System.out.println(player.getSecond());

    }
}



/*
Создайте класс Pair, который может хранить два объекта разных типов.
Класс должен позволять получать и устанавливать каждый из этих объектов.
 */