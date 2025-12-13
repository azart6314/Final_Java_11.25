package OldLesson.Lesson9Java;

public class MyFirstOwnException extends Exception {

    public MyFirstOwnException(String message) {
        System.out.println("Переопределенный конструктор исключение");
        System.out.println(message);
    }
}
