package OldLesson.Lesson_10;

import java.util.Arrays;

public class Lesson_10_java {
    public static void main(String[] args) {

       /* String string1 = new String("Hello world"); // не популярный вариант по тому что память загружает в heap
        System.out.println(string1);*/

        String value1 = "Hello World1";
        String value2 = "Hello World2";
        System.out.println("посимвольное сравнение двух строк - " + value1.equals(value2)); // посимвольное сравнение двух строк
        System.out.println("Получение длинны вышей строки - " + value1.length()); //Получение длинны вышей строки. Пробелы тоже читаются

        System.out.println("Получение массива байтов - " + value1.getBytes()); // возвращается ссылка на символы
        System.out.println("Получение массива байтов - " + Arrays.toString(value1.getBytes())); // возврощает сам массив

        System.out.println("Получение индекса элемента по числу символа  - " + value1.indexOf(111)); // выводит буковку о на 5 позиций именно ссылку на букву
        System.out.println("Получение индекса элемента символа  - " + value1.indexOf("e")); //indexOf возвращает именно первое совпадение. послед символы не будет смотреть

        System.out.println("Приведение значения переменной к верхнему регистру - " + value1.toUpperCase()); //все мои буквы переводит к вехнему регистру
        System.out.println("Приведение значения переменной к нижнему регистру - " + value1.toLowerCase());
        System.out.println(" - " + value1.toLowerCase().getBytes());

        System.out.println("Удаление лишних пробелов которые расположены в начале,конце строки(по середине не трогает) - " + value1.trim());
        System.out.println("метод которы заменяет переданные символ - " + value1.replace('e', 'n'));// метод которы заменяет переданные символ
        System.out.println("Разбиение строки на массив по символу " + Arrays.toString(value1.split(" ")));
        System.out.println("Посимвольное сравнение без учета регистра - " + value1.equalsIgnoreCase("hello world1"));
        System.out.println("Получения значения о наличий подстроки в строке - " + value1.contains("Wor")); // возвращает true or false
        System.out.println("Получение целочисленного результата сравнения - " + value1.compareTo(value2));
        System.out.println("Присоединяет к строке что то  - " + value1.concat("sad"));
        System.out.println("Метод не учитывает пробелы для сравнения  - " + value1.isEmpty());
        System.out.println("Метод учитывает пробелы для сравнения  - " + value1.isBlank());
        System.out.println("С какого элемента вырезать строку (так же можно указать с какой )  - " + value1.substring(3));


        //StringBuilder
        // StringBuffer
        StringBuilder stringBuilder = new StringBuilder("Hello World");
        stringBuilder.append("qwe");
        System.out.println(stringBuilder);
    }
}
