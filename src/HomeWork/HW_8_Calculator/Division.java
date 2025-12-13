package HomeWork.HW_8_Calculator;

public class Division implements Calculator {

    @Override
    public double action(double one, double two) {
        return resultDivision(one, two);
    }

    private double resultDivision (double one, double two){
        if (two != 0) {
            double result = one / two;
        return result;
            } else {
            System.out.println("Не возможно делить на 0");
        }
        return one;
    }
}
