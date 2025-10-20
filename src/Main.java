public class Main {
    public static void main(String[] args) {
        int[] zahlen = new int[] {4, 8, 3, 10, 17};
        Operationen opz = new Operationen(zahlen);
        System.out.println("Minimum ist: " + opz.getMin());
        System.out.println("Maximum ist: " + opz.getMax());
        System.out.println("Maximale n-1 Summe ist: " + opz.maxSum());
        System.out.println("Minimale n-2 Summe ist: " + opz.minSum());
    }
}
