public class Overload {
    public static int add(int a, int b) {
        return a + b;
    }

    public static int add(int a, int b, int c) {
        return a + b + c;
    }

    public static void main(String[] args) {
        System.out.println(add(2, 3));
        System.out.println(add(2,7,4));

        /*
        Developing multiple methods with the same name but variation in the argument list is called as method overloading.

        variation in the arguments means :
            1. variation in the argument length.
            2. variation in order of occurance.
            3. variation in the data type.

          Rules for Overloading:
            1. Method name should be same and there should be a variation in the argument list.
            2. There is no restriction for access specifier, modifier and return type.
            3. We can overload both static and non-static methods.
         */
    }
}
