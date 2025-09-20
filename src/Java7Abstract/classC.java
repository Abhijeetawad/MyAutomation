package Java7Abstract;

public class classC extends classB {

    public void hi() {
        System.out.println("Hi");
    }

    public static void main(String[] args) {
        classC obj = new classC();
        obj.test();
        obj.hi();
        obj.demo();
    }
}
