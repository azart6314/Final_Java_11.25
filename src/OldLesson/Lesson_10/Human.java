package OldLesson.Lesson_10;

import java.util.Objects;

public class Human {
    private String name;
    private int age;


    // переопредиление метода equals
    @Override
    public boolean equals(Object o) {
        if (this == o) return  true; // добавил руками что бы выглядело как на уроке
        if (o == null || getClass() != o.getClass()) return false;
        Human human = (Human) o;
        return age == human.age && Objects.equals(name, human.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, age);
    }
}
