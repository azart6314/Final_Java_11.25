import java.lang.String;
import java.util.ArrayList;
import java.util.Scanner;

public class University {
    private String nameUniversity;
    private ArrayList<Student> studentsList = new ArrayList<>();

    public University(String nameUniversity) {
        this.nameUniversity = nameUniversity;
    }

    public void addStudent(Student student) {
        studentsList.add(student);
    }
    /*public void addStudent (*//*String student*//*) {
       String student;
       System.out.println("Введите имя студента для добавления в университет ");
       Scanner scanner = new Scanner(System.in);
       student =  scanner.next();
       studentsList.add(student);
       System.out.println("Студент " + student + " зачислен");
       }*/


    public void deleteStudentByName(String name) {
        studentsList.removeIf(student -> student.getName().equals(name));
    }
      /* public void deleteStudent (*//*String student*//*) {
           String student;
           System.out.println("Введите имя студента для отчисления ");
           Scanner scanner = new Scanner(System.in);
           student = scanner.next();
           if (studentsList.remove(student)) {                              // remove() возвращает boolean
               System.out.println("Студент " + student + " отчислен");
           } else {
               System.out.println("Студент " + student + " не найден");
           }
       }*/



    public Student findStudentByName(String name) {
        for (Student student : studentsList) {
            if (student.getName().equals(name)) {
                return student;
            }
        }
        return null;
    }
   /*    public void searchStudent (String name) {
           System.out.println("Введите имя студента для поиска ");
           Scanner scanner = new Scanner(System.in);
           name = scanner.next();
           boolean exists = studentsList.contains(name);
           if (exists) {
               System.out.println("Студент " + name + " есть в списках учащихся");
           } else {
               System.out.println("Стедент " + name + " в списках не найден");
           }

       }*/

       public double calculateUniversityRating(){
        if (studentsList.isEmpty()) {
            return 0;
        }
           double sum = 0;
           int count = 0;
           for (Student student : studentsList) {
               sum += student.countingAverage();
               count ++;
           }
           return sum / count;
       }

    public String getNameUniversity() {
        return nameUniversity;
    }

    public ArrayList<Student> getStudentsList() {
        return studentsList;
    }
}



