package HomeWork.HW_8_Calculator;

public class HistoryMetods implements ResultOperationHistory{

    private double [] history;
    private int count = 0;

    public HistoryMetods(double[] history) {
        this.history = history;
    }

    public HistoryMetods(){
        this.history = new double[5];
    }

    @Override
    public void addResultToHistory(double resuldd) {
        history[count] = resuldd;
        count++;
        if (count == history.length) {
            count = 0;
        }

    }

    @Override
    public void getFullHistory() {
        for (int i = 0; i < history.length; i ++){
            if (i == 0 && history[i] == 0) {
                System.out.println("История еще не заполнена");
            }
            if (history[i] == 0){
                break;
            }
            else{
                System.out.println(history[i] + " ");
            }
        }

    }
}
