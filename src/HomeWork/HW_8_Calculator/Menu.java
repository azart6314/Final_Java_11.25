package HomeWork.HW_8_Calculator;

import java.util.Scanner;

public class Menu {


    private String firstValueText = "Введите значение первого числа";
    private String secondValueText = "Введите значение второго числа";
    private String matOperation = "Введите тип операции (+, -, *, /):";

    private String symbolOperation;
    private double one;
    private double two;

    Scanner scanner = new Scanner(System.in);

    public void Finish () {
        choosingProgram();
    }


    private void choosingProgram() {
        while (true) {
            System.out.println("Введите значение 1 или 2:");
            System.out.println("1 - выход из программы");
            System.out.println("2 - начать работу с калькулятором");

            int value = scanner.nextInt();

            switch (value) {
                case 1:
                    System.out.println("Досвидос жопа");
                    return;
                case 2:
                    double result = whichMethod();
                    System.out.println("Результат: " + result);
                    break;

                default:
                    System.out.println("Неверный ввод, попробуйте снова");
            }
        }
    }



    private void symbol () {


        one = readDouble(firstValueText);
        two = readDouble(secondValueText);

        System.out.println(matOperation);

        boolean valid = false;

        while (!valid) {
            char operation = scanner.next().charAt(0);
            {
                switch (operation) {
                    case '+':
                        this.symbolOperation = "Addition";
                        valid = true;
                        break;
                    case '-':
                        this.symbolOperation = "Subtraction";
                        valid = true;
                        break;
                    case '*':
                        this.symbolOperation = "Multiplication";
                        valid = true;
                        break;
                    case '/':
                        this.symbolOperation = "Division";
                        valid = true;
                        break;
                    default:
                        System.out.println("Введите верный мат символ");
                }
            }
        }
    }

    private double whichMethod() {
        symbol();
        String method = this.symbolOperation;

        if (method.equals("Addition")) {
            Addition addition = new Addition();
            return addition.action(one, two);
        } else if (method.equals("Subtraction")) {
            Subtraction subtraction = new Subtraction();
            return subtraction.action(one, two);
        } else if (method.equals("Multiplication")) {
            Multiplication multiplication = new Multiplication();
            return multiplication.action(one, two);
        } else if (method.equals("Division")) {
            Division division = new Division();
            return division.action(one, two);
        }
        throw new RuntimeException("Неизвестный тип операции");
    }


    private double readDouble(String message) {
        System.out.println(message);

        while (!scanner.hasNextDouble()) {
            System.out.println("Ошибка! Введите число:");
            scanner.next(); // очищаем неверный ввод
        }

        return scanner.nextDouble();
    }




}
