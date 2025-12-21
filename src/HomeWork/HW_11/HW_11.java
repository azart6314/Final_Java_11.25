package HomeWork.HW_11;

import java.util.ArrayList;
import java.util.List;

public class HW_11 {
    public static void main(String[] args) {



        ArrayList<Integer> andreiGrades = new ArrayList<>();
        andreiGrades.add(4);
        andreiGrades.add(4);
        andreiGrades.add(4);
        andreiGrades.add(4);

        ArrayList<Integer> pashaGrades = new ArrayList<>(List.of(3, 3, 3, 3));
        ArrayList<Integer> ruslanGrades = new ArrayList<>(List.of(2, 2, 2, 2, 2));
        ArrayList<Integer> mashaGrades = new ArrayList<>(List.of(5,5,5,5,5));



        Student andrei = new Student(20, "Anrei", andreiGrades);
        Student pasha = new Student(21, "Pasha", pashaGrades);
        Student ruslan = new Student(33, "Ruslan", ruslanGrades);
        Student masha = new Student(21, "Masha", mashaGrades);


        University bgu = new University("BGU");
        bgu.findStudentByName("Anrei");
        bgu.addStudent(andrei);
        bgu.addStudent(pasha);
        bgu.calculateUniversityRating();



    }
}
