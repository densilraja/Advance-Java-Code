public class Cons {

    int id;
    String name;
    int age;

//    static int id = 10;
//    static String name;
//    static int age;

    Cons(int id, String name, int age){
        super();
        this.id = id;
        this.name = name;
        this.age = age;
    }

    public static void main(String[] args) {
//        System.out.println(id);
        Cons c = new Cons(101, "Densil", 21);
        System.out.println(c.id);
        Cons c1 = new Cons(102, "Raja", 22);
        System.out.println(c1.id);
    }
}
