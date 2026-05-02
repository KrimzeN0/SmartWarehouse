public class Main{
    public static void main(String[] args) {
        System.out.printf("%-5s %5s %8s\n", "Name", "Age", "Score");
        System.out.printf("%-5s %5d %8.2f\n", "Alex", 18, 95.50);
        System.out.printf("%-5s %5d %8.2f", "Bob", 21, 88.25);
    }
}