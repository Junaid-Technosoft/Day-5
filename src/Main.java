
public class Main {
    public static void main(String[] args) {

        //Liskov Substiution Principle
       Parent parent = new Parent();
       Child child = new Child();

       doSomething(parent);
       doSomething(child);

       Flyable eagle = new Eagle();

       eagle.fly();
       Eagle e = (Eagle) eagle;

       e.fly();

       Eatable penguin = new Penguin();

       penguin.eat();


       Flyable penguinFLyVersion = (Flyable) penguin; //Error

       penguinFLyVersion.fly();


       //Dependency Inversion Principle
       InputDevice inputDevice = new Keyboard();
       Computer computer = new Computer(inputDevice);

       computer.start();
    }

    public static void doSomething(Parent obj){
        obj.show();
    }
}