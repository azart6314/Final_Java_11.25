package OldLesson.Lesson_11;

import java.util.ArrayList;
import java.util.List;

public class Marks {
    private List<Integer> marks;

    public Marks(List<Integer> marks) {
        this.marks = marks;
    }

    public void addMark( Integer value/*аргумент метода*/ ){
        marks.add(value);
    }

    public void getValueHigherThree(){
        List<Integer> valuesToRemove = new ArrayList<>();
        for(Integer mark : marks){
            if (mark > 3){
                System.out.println("Оценка больше 3 - " + mark);
            }
        }
    }

    public  void removeSomeElement(){
       /* Реализация которая вызовет ошибку
           for (Integer mark : marks) {
            if (mark == 3) {
                marks.remove(mark);
            }
        }*/

        //Описание правильная реализаций для удаления элемента из любой коллекций в рамках цикла
        List<Integer> valuesToRemove = new ArrayList<>();
        for (Integer mark : marks) {
            if (mark > 4) {
                valuesToRemove.add(mark);
            }
        }
        marks.removeAll(valuesToRemove);
    }



    public List<Integer> getMarks() {
        return marks;
    }













}
