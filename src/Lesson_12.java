import java.util.*;

public class Lesson_12 {
    public static void main(String[] args) {
   /*     Human human = new Human("asdasd", 1231231);
        System.out.println(human.hashCode());

        Human human1 = new Human("asdasd", 12312311);
        System.out.println(human1.hashCode());*/

    /*    HashSet<Integer> set = new HashSet<>();
        set.add(7);
        set.add(4);
        set.add(8);
        set.add(-50);
        set.add(1);
        set.add(2);
        set.add(7);
        System.out.println(set);*/

        /*TreeSet<Integer> qwer = new TreeSet<>();
        qwer.add(5);
        qwer.add(-1);
        qwer.add(100);
        qwer.add(50);
        qwer.add(15);
        System.out.println(qwer);*/

        HashMap<String, Integer> map = new HashMap<>();
        map.put("qw", 234213423);
        map.put("as", 1231412412);
        map.put("zx", 123);
        System.out.println(map.get("as"));
        System.out.println(map.keySet());
        System.out.println(map);
        for (Map.Entry<String, Integer> value : map.entrySet()){
            System.out.println("Ключ - " + value.getKey() + ".  Значение - " + value.getValue() + ".");
        }


































    }
}
