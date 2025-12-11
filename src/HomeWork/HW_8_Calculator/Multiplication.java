package HomeWork.HW_8_Calculator;

public class Multiplication implements Calculator {


    @Override
    public double action(double one, double two) {
        return resultMultiplication(one, two);
    }

    private double resultMultiplication (double one, double two) {
        double result = one * two;
        return  result;
    }
}
