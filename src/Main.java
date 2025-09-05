import java.util.Arrays;

public class Main {

    public static void main(String[] args) {

        Calculator calc = new Calculator();
        int a = 12;
        int b = 6;
        int c = 4;
        int d = 4;
        String max = calc.max(a, b);
        String min = calc.min(a, b);

        System.out.println("a = " + a + " b = " + b);
        System.out.println(max);
        System.out.println(min);
        System.out.println(a + " + " + b + " = " + calc.addition(a, b));
        System.out.println(a + " - " + b + " = " + calc.subtraction(a, b));
        System.out.println(a + " * " + b + " = " + calc.multiplication(a, b));
        System.out.println(a + " / " + b + " = " + calc.division(a, b));


        StringsService string = new StringsService();
        String firstLine = "Нижний";
        String secondLine = "Новгород";
        String thirdLine = "Нижний";
        System.out.println(firstLine + " - " + secondLine);
        System.out.println(string.compare(firstLine, secondLine));
        System.out.println(firstLine + " - " + thirdLine);
        System.out.println(string.compare(firstLine, thirdLine));

        // Задание 3
        ArrayService array = new ArrayService();
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        System.out.println(Arrays.toString(array.getEvenNumbers(arr)));


    }


}


