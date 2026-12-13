class Overloading {
    static void greet() {
        System.out.println("Hello");
    }

    static void greetName(String name){
        System.out.println("Hello " + name + ", welcome to the terminal");
    }

    // Method overloading
    static int add(int a, int b) {
        return a + b;
    }

    static double add(double a, double b) {
        return a + b;
    }

    static int add(int a, int b, int c) {
        return a + b + c;
    }

    public static void main(String[] args) {
        greet();
        greetName("Amal");
        System.out.println(add(1, 3));
        System.out.println(add(1.535, 5.6343));
        System.out.println(add(1, 2, 4));
    }
}
