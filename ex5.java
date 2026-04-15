public class ex5 {
    public static void main(String[] args){



    }



    /**
     * Checks if given <code>value</code> is a power of two.
     *
     * @param value any number
     * @return <code>true</code> when <code>value</code> is power of two, <code>false</code> otherwise
     */
    public static boolean isPowerOfTwo(int value) {

        value = Math.abs(value);

//        if (value != 0) {
//            while (value % 2 == 0) {
//                value = value / 2;
//                }
//            }
        return ((value != 0) && (value & (value - 1)) == 0);
        }

         // you implementation here
    }