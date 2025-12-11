package HomeWork.HW_8_Calculator;

public class Division implements Calculator {

    @Override
    public double action(double one, double two) {
        return resultDivision(one, two);
    }

    private double resultDivision (double one, double two){
        double result = one / two;
        return result;
    }
}
