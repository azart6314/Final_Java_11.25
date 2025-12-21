import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class SHpora {

    /*Структура класса
            Константы
            поля
            конструкторы
            самописные методы
            гетеры\сеторы\toString\equals   */

/*    +	Сложение	Складывает два числа.Также может объединять строки (конкатенация).	5 + 3 → 8 "при" + "вет" → "привет"
      -	Вычитание	Вычитает одно число из другого.	10 - 4 → 6
      *	Умножение	Умножает два числа.	2 * 7 → 14
      /	Деление	Делит одно число на другое.	20 / 5 → 4.0
      %	Деление по модулю
      ! - Инверсия     !false == True
      &&  Логическое И
      || - Логическое ИЛИ
            */

    //ctrl + d помогает быстро копировать то где находиться курсор
    //win+ alt + enter - помогает решить кучу проблем
    // ctrl probel подсказка что можно изменить
    //Shift + f6 - Груповое редактирование Переименование
    //Навсети курсор на метот и нажать  ctr+q можно открыть как работает метод

    //Настройка языков: Зайдите в Settings -> Editor -> Natural Languages. Там можно добавить русский язык, если он не активен по умолчанию.


    // ctr + insert - создание конструктора
    //пкм -> generate
    //alt = insert -> override methods
    //ctr + p Просмотр подсказок
    //ctr + LKM ПЕРЕХОД кудато


    /*int a; // Объявление переменной
    int b = 0; // Инициализация переменной */



//        Scanner scanner = new Scanner(System.in); // сканер позволяет считывать входной поток данных
//        System.out.println("введи знач с клавы");
//        int a = scanner.nextInt(); // nextInt - позволяет запросить ввод значения с клавиатуры так как nextInt ( принимает только инты значение можно менять)
//        System.out.println(a);



//        Random random = new Random(); // создает генирацию рандомных символов ( рандом тип данных)
//        int a = random.nextInt(50); //указываем правую граниу длинны массива создая рандомну длинну
//        System.out.println(a);

    // ctr + insert - создание конструктора
    //пкм -> generate
    //alt = insert -> override methods
    //ctr + p Просмотр подсказок
    //ctr + LKM ПЕРЕХОД кудато



    //Калькулятор
    //тип_данных название переменной = new конструктор_класса
    //Phone iphone = new Phone("Iphone Pro 1234", 1, true); //Phone тип данных
    //System.out.println(iphone.expirationDate); //обращение к функциональности объекта
    //iphone.printIfo();// та функциональность которую мы описали

    //Наследование 7 урок
    //extends - позволяет наследовать класс ( описывается позле названия класса )

    //alt = insert -> override methods

    //this.blocked = blocked; - this.blocked относится к переменной blocked(которая вверху). А  = blocked; относится к переменной в методе
    // void - ничего не возвращает изменяем состояние
    //private - делает поле не видимым за пределами класса. Они не доступны в не класса
    // static - статические методы не пренодлежат не какому экземпляру они пренадлежат классу. Мотод который создает какойт то новый инстанс пример в банк акаунт
    //get Для тех полей которые мы хотим дать читать get еры  создается метот для чтения который начинает называтся getBalance
    //set  Для того что бы изменить что то в private пишется метоот setir set названия setBlocked

    // ПКМ > Generate или alt+iser ставит быстро гетеры и сеторы
    // isBlocked пишем тогда когда значение булеан






    /*Month [] allMonths = new Month [] {
            january, february, march, april, may, june, july, august, september, october, november, december
        };*/

    // Альтернативные констракторы - отрабатывает только один раз, только при его создани


    //Бывает простые типы и референс тайп (Реф это массив и еще другие строка и т.д ) Они пишутся с большой буквы кроме массива
    // "" - выделяются строки
    //'' - выделяются тип char 1 символ  только 1 символ



    // Arrays.toString() работает только с одномерными массивами.
    // Arrays.deepToString() нужен, когда массив содержит другие массивы внутри — то есть, когда это массив массивов.
    // s.substring( 2, 6) -- выписать со строки с со 2 по 6 элемент но 6 не возвращает
    //>> Arrays.toString(arr1) - Вывести массив в строку
    //Arrays.length - Длинна массива
    //.clon - скопировать массив один в один



    //   Преоброзование целого числа в строку
   /* String.valueOf()	    String.valueOf(123)
      Конкатенация	        123 + ""
      Integer.toString()	Integer.toString(123)
      String.format()	    String.format("%d", 123)*/

    /*String value1 = "Hello World1";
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
        System.out.println("С какого элемента вырезать строку (так же можно указать с какой )  - " + value1.substring(3));*/


    // Коллекций !!!!!!!!!!!!!!!!!!!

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

    /*List<Integer> list = new ArrayList<>();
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
*/

}

