package Java7Abstract;

public class classB extends classA {

    public void test() 
    {
        System.out.println("Completed abstract method of ClassA");
    }
	
	 public void hi() 
	 {
	        System.out.println("Hi method implemented in ClassB");
	 }

    public static void main(String[] args) {
        classB obj = new classB();
        obj.demo();
        obj.test();
        System.out.println(obj.a);
    }
}

