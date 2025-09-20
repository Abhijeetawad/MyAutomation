package Java7Abstract;

public abstract class classA {
    int a = 10;

    public classA() {
        System.out.println("User defined constructor");
    }

    public void demo() {
        System.out.println("Demo method");
    }

    public abstract void test();  // abstract method//incomplete

    public abstract void hi();    // abstract method

    public static void main(String[] args) {
        // ClassA obj = new ClassA(); // Cannot instantiate abstract class
    }
}

