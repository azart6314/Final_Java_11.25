package OldLesson.Lesson9Java;

import java.util.Random;

public class Car {

    private String brand;
    private int speed;
    private int price;


    public Car(String brand, int sped, int price) {
        this.brand = brand;
        this.speed = sped;
        this.price = price;
    }

 /*   public void startAvto( ){
        Random random = new Random();
        int a = random.nextInt(21);
        System.out.println(a);
        try {
            if (a % 2 == 0) {
                throw new MyException("Автомобиль не завелся обратитесь на свалку");
            }

        } catch (MyException e) {
            System.out.println(e.getMessage());
        }
        if (a % 2 != 0) {
            System.out.println(brand + " завелся и уехал в далекие дали ");
        }
    }*/

    public void start() throws MyException {
        Random random = new Random();
        int number = random.nextInt(21); // 0–20
        System.out.println("Сгенерировано число: " + number);

        if (number % 2 == 0) {
            throw new MyException("Автомобиль " + brand + " НЕ завелся! (чётное число)");
        }

        System.out.println("Автомобиль " + brand + " успешно завелся!");
    }
}
