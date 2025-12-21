package HomeWork.HW_11;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Student {
    private int age;
    private String name;
    private List <Integer> grades;


    public Student(int age,String name, List<Integer> grades) {
        this.age = age;
        this.name = name;
        this.grades = new ArrayList<>(grades); // защита от внешних изменений
    }

    public double countingAverage () {
        if (grades.isEmpty()) {
            return 0;
        }

        int sum = 0;
        for (int grade : grades) {
             sum += grade;
        }
            return (double) sum / grades.size();

    }



    public int getAge() {
        return age;
    }

    public String getName() {
        return name;
    }

    public List<Integer> getGrades() {
        return Collections.unmodifiableList(grades);
    }
}
