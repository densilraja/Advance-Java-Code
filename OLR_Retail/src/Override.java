public class Override {
    public static void main(String[] args) {
        Dad d = new Dad();
        Son s = new Son();
        Dad dad = new Son();  // Upcasting
        Son son = (Son) dad;  // Downcasting
//        d.display();
//        s.display();
//        Dad.hello();
//        Son.hello();
        dad.display();
//        son.display();
    }
}
class Dad{
    void display(){
        System.out.println("Dad");
    }
    static void hello(){
        System.out.println("Hello Dad");
    }
}

class Son extends Dad{
    @java.lang.Override
    void display(){
        super.display();
        System.out.println("Son");
    }
    static void hello(){
        System.out.println("Hello Son");
    }
}