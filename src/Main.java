public class Main {

    static void change() {
        System.out.println("Hello");
    }

    static void change(int a, int b) {
        System.out.println("a: " + a + " b: " + b);
    }
    public static void main(String[] args) {
        int age = 22;
        System.out.printf("Hello world! My age is: %d", age);

        double price = 298.50f;
        int result = (int) price;
        System.out.println();
        System.out.println(result);

        int day = 2;

        String result1 = switch(day) {
            case 1-> "Sunday";
            case 2-> "Monday";
            case 3-> "Tuesday";
            case 4-> "Wednesday";
            case 5-> "Thursday";
            case 6-> "Friday";
            case 7-> "Saturday";
            default-> "Wrong input";
        };

        System.out.println(result1);

        String s1 = "Ja";
        String s2 = s1 + "va";

        System.out.println(s2);

        change();
        change(5, 6);
    }
}