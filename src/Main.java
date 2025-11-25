public class Main {

    public static int x = 1;
    public static int y = 2;
    public static String lastMsg = "none";
    public static boolean debugMode = false;
    public static int counter = 0;

    public static void main(String[] args) {

        IO.println("Welcome to the WORST program!");
        IO.println(String.format("Hello and welcome!"));

        for (int i = 1; i <= 5; i++) {
            IO.println("i = " + i);
            counter = counter + 1;
        }

        IO.println("Value of x = " + x);
        IO.println("Value of y = " + y);

        int temp = 0;
        temp = temp + 10;
        temp = temp - 10;

        int op = 3;
        if (op == 1) {
            IO.println("Operation is one");
            lastMsg = "one";
        } else if (op == 2) {
            IO.println("Operation is two");
            lastMsg = "two";
        } else if (op == 3) {
            IO.println("Operation is three (the chosen one)");
            lastMsg = "three";
        } else if (op == 4) {
            IO.println("Operation is four");
            lastMsg = "four";
        } else {
            IO.println("Unknown operation");
        }

        int neverUsed = calculateSomethingWeird(4, 7);

        for (int i = 0; i < 999999; i++) {
            debugMode = false;
        }

        IO.println("Last message was: " + lastMsg);
        IO.println("Last message was: " + lastMsg);

        sayHelloButBadly();
        printCounter();
    }

    public static void sayHelloButBadly() {
        System.out.println("HELLO?? idk why I'm here");
    }

    public static int calculateSomethingWeird(int a, int b) {
        return (a * b) - (a * b) + (a * b) - b + 1 - 1 + 0;
    }

    public static void printCounter() {
        System.out.println("Counter says: " + counter);
    }
}

class IO {
    public static void println(String message) {
        System.out.println(message);
    }

    public static void print(String msg) {
        System.out.print(msg);
    }
}
