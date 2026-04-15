public class zmeika1 {
    public static void main(String[] args) {

        class Point {
            public int x;
            public int y;

            Point(int x, int y) {
                this.x = x;
                this.y = y;
            }

            void move(int dx, int dy) {
                x = x + dx;
                y = y + dy;
            }
            int sum() {
                return x + y;
            }
            public String toString() {
                return x + "," + y;
            }
        }

        Point p = new Point(5, 10);

        p.move(0, -1);
        System.out.println(p);

        int result = p.sum();
        System.out.println(result);

    }
}
