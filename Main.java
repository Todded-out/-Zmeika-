public class Main {
    public static void main(String[] args) {
        System.out.println(booleanExpression(true, true, true, true));
        System.out.println(booleanExpression(false, false, false, false));
        System.out.println(booleanExpression(false,false,true,true));
        System.out.println(booleanExpression(true,false,true,false));
        System.out.println(booleanExpression(true,true,false,true));
    }

    public static boolean booleanExpression(boolean a, boolean b, boolean c, boolean d) {

        int k = 0;

        if (a) {k++;}
        if (b) {k++;}
        if (c) {k++;}
        if (d) {k++;}

        return k == 2;
    }
}
