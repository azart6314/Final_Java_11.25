package OldLesson.Lesson_11;

public class Database <T /*extends Human*/, R /*RDT*/> {  //<T>  // дженерик <T> его нельзя использовать с примитивами
//    private String id;

    private T id;
    private String name;
    private R age;

    public Database(T id, String name, R age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }

    public T getId() {
        return id;
    }

    public R getAge() {
        return age;
    }

    public <Q> void printSomething(Q value) {
        System.out.println( value);
    }
}
