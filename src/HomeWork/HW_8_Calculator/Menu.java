package HomeWork.HW_8_Calculator;

import java.util.Scanner;

public class Menu {


    private String firstValueText = "Введите значение первого числа";
    private String secondValueText = "Введите значение второго числа";
    private String matOperation = "Введите тип операции (+, -, *, /):";

    private String symbolOperation;
    private double one;
    private double two;

    HistoryMetods historyMetods = new HistoryMetods();



    private Scanner scanner = new Scanner(System.in);

    public void Finish () {
        choosingProgram();
    }


    private void choosingProgram() {
        while (true) {
            System.out.println("Введите значение 1 ,2 или 3 :");
            System.out.println("1 - выход из программы");
            System.out.println("2 - начать работу с калькулятором");
            System.out.println("3 - вывести историю калькулятора");

            int value = scanner.nextInt();

            switch (value) {
                case 1:
                    System.out.println("Досвидос жопа");
                    return;
                case 2:
                    double result = whichMethod();
                    historyMetods.addResultToHistory(result);
                    System.out.println("Результат: " + result);
                    break;
                case 3:
                    historyMetods.getFullHistory();
                    break;

                default:
                    System.out.println("Неверный ввод, попробуйте снова");
            }
        }
    }



    private void symbol () throws InvalidCalculatorInputException {


        one = readDouble(firstValueText);
        two = readDouble(secondValueText);

        System.out.println(matOperation);

        // boolean valid = false; // убрал при добавлений исключения

       // while (!valid) { // убрал при добавлений исключения
            char operation = scanner.next().charAt(0);
            {
                switch (operation) {
                    case '+':
                        this.symbolOperation = "Addition";
                        //   valid = true; // убрал при добавлений исключения
                        break;
                    case '-':
                        this.symbolOperation = "Subtraction";
                      //  valid = true; // убрал при добавлений исключения
                        break;
                    case '*':
                        this.symbolOperation = "Multiplication";
                     //   valid = true; // убрал при добавлений исключения
                        break;
                    case '/':
                        this.symbolOperation = "Division";
                     //   valid = true; // убрал при добавлений исключения
                        break;
                    default:
                        // ВОТ ЗДЕСЬ МЫ БРОСАЕМ ТВОЕ ИСКЛЮЧЕНИЕ
                        throw new InvalidCalculatorInputException( /* "Введен неверный символ мат операции."*/);
                }
            }
       // } // убрали при добавлений исключения
    }

    private double whichMethod() {
        // symbol(); // убрал при добавлений исключения

        // Оборачиваем вызов symbol() в цикл и блок try-catch
        while (true) {
            try {
                symbol(); // ПЫТАЕМСЯ прочитать символ
                break; // Если ошибок нет, выходим из цикла и идем дальше
            } catch (InvalidCalculatorInputException e) {
                // Если ошибка есть, блок catch ловит ее.
                // Твои println() внутри исключения уже отработают здесь.
                System.out.println("Попробуйте ввести операцию снова.");
                scanner.nextLine(); // Очищаем буфер сканера, чтобы цикл работал корректно
            }
        }

        // ... (остальной код метода whichMethod() остается без изменений)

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
