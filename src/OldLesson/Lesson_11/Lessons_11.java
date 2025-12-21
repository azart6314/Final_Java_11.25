package OldLesson.Lesson_11;

import java.util.ArrayList;
import java.util.List;

public class Lessons_11 {
    public static void main(String[] args) {

       /* int a = 5;
        System.out.println(a);

        Integer b = 7;
        System.out.println(b);
        b.byteValue();
        System.out.println(b);
        Double c = 4.5;
        Boolean d = true;*/

       /* //дженерики пример (или параметризация)
        Database<Integer, String> database1 = new Database<>(5, "Evgeny", "3454");
        System.out.println(database1.getId());
        System.out.println(database1.getAge());
        System.out.println("===================");
        Database<String, Boolean> database2 = new Database<>("2", "Andrei",false );
        System.out.println(database2.getId());
        System.out.println(database2.getAge());

        database1.<Double>printSomething(5.7); //метод
        database1.printSomething(5.8);
        database1.printSomething("asdsad");*/

        // Коллекций !!!!!!!!!!!!!!!!!!!

       /* ArrayList<Integer> list = new ArrayList<>();
        ArrayList<Integer> list1 = new ArrayList<>(List.of(5, 6 , 1, 2 , 4)); //в конструктор листа передали лист со значениями

        list.add(5);
        list.add(2);
        list.add(7);
        list.add(1);
        System.out.println("Вывод листа в консоль " + list);
        System.out.println("Получение элемента по индексу " + list.get(2));

        list.remove(Integer.valueOf(1)); //Удаление элемента из структуры (есть возможность по индексу и самому значению) память не сжимается //valueOf статический метод который позволяет привести приметиф (мое значение) именно к сылочному значение
        System.out.println(list);

        list.addAll(list1); // сюда передаем в качестве аргумента лист 1
        System.out.println(list);

        // list.clear(); // удаляет все элементов структуры
        // list.trimToSize(); // удаляет из памяти пустые элементов
        System.out.println(list.isEmpty()); // возвращает true если его длинна = 0 если есть хоть 1 элемент то значение false

        // list.size() // позволяет

        // !!! Цикл фор итч for-each
        // тут работа без индексов отличие от for
        for (Integer value: list){
            System.out.print(value + " ");
        }*/

        /*// LinkedList
        LinkedList<Integer> linkedList = new LinkedList<>();*/

        List<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        Marks marks = new Marks(list);
        // можно сделать и так Marks marks = new Marks(List.of(5, 4, 3 , 2, 1));
        System.out.println(marks.getMarks());
        marks.addMark(17);
        System.out.println(marks.getMarks());
        marks.getValueHigherThree();
        marks.removeSomeElement();
        System.out.println("Обновленный лист после удаления - " + marks.getMarks());


    }
}
