import java.util.Scanner;

public class ex4 {
    public static void main(String[] args) {

        System.out.println(charExpression(66));

    }

    public static char charExpression(int a) {
        return (char) ('\\' + a);
    }

}
