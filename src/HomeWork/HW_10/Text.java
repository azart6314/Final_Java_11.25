package HomeWork.HW_10;

public class Text {


    public void printSomeText (String text){
        /*char lastChar = text.charAt(text.length() - 1);
        System.out.println("Последний символ: " + lastChar);*/
        System.out.println("Последний символ: " + text.charAt(text.length()- 1));
        System.out.println("Проверить, заканчивается ли ваша строка подстрокой !!! : " + text.endsWith("!!!"));
        System.out.println("Проверить, начинается ли ваша строка подстрокой I like : " + text.startsWith("I like"));
        System.out.println("Проверить, содержит ли ваша строка подстроку Java : " + text.contains("Java"));
        System.out.println("Найти позицию подстроки “Java” в строке I like Java!!! : " + text.indexOf("Java"));
        System.out.println("Заменить все символы “а” на “о” : " + text.replace("a", "o"));
        System.out.println("Преобразуйте строку к верхнему регистру : " + text.toUpperCase());
        System.out.println("Преобразуйте строку к нижнему регистру : " + text.toLowerCase());
        System.out.println("Вырезать строку Java c помощью метода String.substring() : " + text.substring(7, 11));
        System.out.println("Написать метод, который находит и выводит все слова палиндромы в тексте : " + text.split("sd") );
    }

}
