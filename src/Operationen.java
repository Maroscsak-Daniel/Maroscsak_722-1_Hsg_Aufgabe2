public class Operationen {

    private int[] opArray;

    Operationen(int[] opArray) {
        this.opArray = opArray;
    }

    public int getMax() {
        int max = Integer.MIN_VALUE;
        for  (int i = 0; i < opArray.length; i++) {
            if (opArray[i] > max) {
                max = opArray[i];
            }
        }
        return max;
    }

    public int getMin() {
        int min = Integer.MAX_VALUE;
        for  (int i = 0; i < opArray.length; i++) {
            if (opArray[i] < min) {
                min = opArray[i];
            }
        }
        return min;
    }

    public int maxSum() {
        int sum = 0;
        for (int j : opArray) {
            sum += j;
        }
        return sum - getMin();
    }

    public int minSum() {
        return maxSum() + getMin() - getMax();
    }
}
