import java.math.BigInteger;

public class ex8 {
    public static void main(String[] args) {

    }

/**
 * Calculates factorial of given <code>value</code>.
 *
 * @param value positive number
 * @return factorial of <code>value</code>
 */
    public static BigInteger factorial(int value) {
//
//        int a = 1;
//        BigInteger result = BigInteger.ONE;
//
//        while (a <= value) {
//            result = result.multiply(BigInteger.valueOf(a));
//            a++;
//
//        }

//
//        BigInteger result = BigInteger.ONE;
//
//        for (int a = 1; a <= value; a++) {
//            result = result.multiply(BigInteger.valueOf(a));
//        }
//
//        return result; // your implementation here


        if (value <= 1) {
            return BigInteger.ONE;
        }

        return BigInteger.valueOf(value).multiply(factorial(value - 1));
        }


}
