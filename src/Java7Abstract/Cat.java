package Java7Abstract;
class Cat extends Animal {
    @Override
    void sound() {
        System.out.println("Meow");
    } 
        public static void main(String[] args) {
            Dog dog = new Dog();
            dog.sound();
            dog.sleep();

            Cat cat = new Cat();
            cat.sound();
            cat.sleep();
        }
    }


