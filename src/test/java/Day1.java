
public class Main {

    public static void main(String[] args) {
        System.out.println("Hello from IntelliJ!");

        int a = 10;
        int b = 20;
        int sum = addNumbers(a, b);

        System.out.println("The sum of " + a + " and " + b + " is: " + sum);
    }

    // Simple method to add two numbers
    public static int addNumbers(int x, int y) {
        return x + y;
    }
}
