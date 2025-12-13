package OldLesson.Lesson9Java;

public class Lesson_9 {
    public static void main(String[] args) {
        /*int a = 5 / 0;
        System.out.println(a);*/

         /*Phone phone = null;
         phone.getModel(); // самое поплурное исключение NullPointerException
        if (phone != null) {
            // какой то код
        }
        */



       /* try { // тут описываем где может быть ошибка. Предпологаем что может быть ощибка тут (количество строк не ограничено может влож тру катч) не могу тбыть метода и классы
            int a = 5 / 0;
            System.out.println(a);
        } catch ( // самое поплурное исключение NullPointerException
                ArithmeticException e  *//*передаем параметр метода будет только описание ошибки*//*) { // ответсвененн за перехват исключительной ситуаций которая появилась в блоке try и производит какую то обработку этой ситуаций
            //тут описывается логика которая как то обрабатывает ошибку. данный блок может пустым. Чаще инфа где произашла ошибка или что действительно перхватили ошибку и что то делаем или нет
            System.out.println("Мы перехватили ошибку");
            e.printStackTrace(); //выводим где ошибка
            System.out.println(e.getMessage()); // содержит информацию почему ошибка / by zero . закоментить System.out.println("Мы перехватили ошибку");
        }*/

       /* try {
            int a = 5 / 0;
            System.out.println(a);
        } catch (ArithmeticException e) {
            System.out.println("Мы перехватили Arithmetic Exception");
        } catch (NullPointerException e) {
            System.out.println("Перехват NPE");
        }*/

        /*try {
            int a = 5 / 0;
            System.out.println(a);
        } catch (ArithmeticException | NullPointerException e) {
            System.out.println("Прехват какой то ошибки");
        }*/

        /*try {
            int a = 5 / 0;
            System.out.println(a);
        } catch (ArithmeticException | NullPointerException e) {
            e.printStackTrace();
        }*/

     /*   try {
            int a = 5 / 0;
            System.out.println(a);
        } catch (Exception e) {
            *//*e.printStackTrace();*//*
            System.out.println("Перехват ошибки");
        }*/

       /* try {
            int a = 5 / 0;
            System.out.println(a);
        } catch (Exception e) {
            *//*e.printStackTrace();*//*
            System.out.println("Перехват ошибки");
        } finally { // блок который служит для 100% выполнения кода после try catch
               *//* когда он не выполняется finally : 1) System.exit(цифра );
                                                2)Ошибки связанные с памятью
                                                 3) сервер / комп упал *//*
            System.out.println("Выполнения блока finally");
        }*/

       /* try {
            int a = 5 / 0;
        } finally {
            System.out.println("Выполнения болкоа finally");
        }*/

        /*try(*//*какой то объект который отвечает за поток ввода / вывода (cоздание)*//*) {
            int a = 5 / 0;
        } */

     /*   try {
            int a = 5 / 0;
        } finally {
            System.out.println("Выполнения болкоа finally");
        }*/

        //=========================================================== Разделитель

        /*try {
            throw new ArithmeticException(); //намеренный вызов нашей ошибки
        } catch (ArithmeticException e) {
            System.out.println("Перехват ошибки ");
        }*/

       /* try {
            throw new ArithmeticException("Намеренный вызов ошибки"); //намеренный вызов нашей ошибки
        } catch (ArithmeticException e) {
            e.printStackTrace(); // служит как оператор breack прирывание и показывает место ошибки
        }*/
        //=========================================================== Разделитель


        /*a();*/

        //обработка своего исключения
       /* try {
            throw new MyFirstOwnException("MyFirstOwnException");
        } catch (MyFirstOwnException e) {
           e.printStackTrace();
        }*/

        /*Car audi = new Car("Ауди", 150, 15000);
        audi.startAvto();

        System.out.println();

        Car bmw = new Car("BMW", 130, 13000);
        bmw.startAvto();*/

        Car bmw = new Car("BMW", 260, 30000);
        Car audi = new Car("Audi", 240, 28000);

        startCar(bmw);
        System.out.println("---------------------");
        startCar(audi);


    }
    public static void startCar(Car car) {
        try {
            car.start();
        } catch (MyException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }



    /*public static void a() {
            b();
    }*/

    /*public static void b() {
      try {
          int a = 5 / 0;
          System.out.println(a);
      } catch (ArithmeticException e){
          System.out.println("Перехват ошибки ");
      }
    }*/

   /* public static void a() {
        try {
            b();
        } catch (ArithmeticException e) {
            e.printStackTrace();
        }
    }

    public static void b() throws ArithmeticException {
            int a = 5 / 0;
            System.out.println(a);
    }*/
}
