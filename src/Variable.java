public class Variable {

    //that swaps two int variables, first with temporary variable and then without one. what coudl go wrong with second method?
    public static void main(String[] args) {
        int a = 10;
        int b = 20;

        //first with temporary variable
        int temp = a;

        a = b;
        b = temp;

        System.out.println("a: " + a + " b: " + b);

        //Second without temporary variable using arithmetic variable
        int num1 = 10000000;
        int num2 = 20000000;

        num1 = num1 + num2;
        num2 = num1 - num2;
        num1 = num1 - num2;

        System.out.println("a: " + num1 + " b: " + num2);

        //console error in high integer
    }
}
