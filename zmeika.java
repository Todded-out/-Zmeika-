import javax.swing.*;

public class zmeika {
    public static void main(String[] args) {
        Point p = new Point(5, 10);

        System.out.println(p.x);
        System.out.println(p.y);

        p.move(0, -1);

        System.out.println(p.x + " " + p.y);

        System.out.println(Utils.add(2, 3));

        class BankAccount {
            private int balance;

            void deposit(int amount) {
                if (amount > 0) {
                    balance += amount;
                }
            }
            int getBalance() {
                return balance;
            }

        }
        class Point {
            private int x;

            public int getX() {
                return x;
            }
            public void setX(int x) {
                this.x = x;
            }
        }

        Point r = new Point();
        r.setX(3);
        System.out.println("\n" + r.getX() + "\n");

        BankAccount account = new BankAccount();
        account.deposit(-500);
        System.out.println(account.getBalance());
    }
}

    class Point {
        int x;
        int y;

        void move(int dx, int dy) {
            x = x + dx;
            y = y + dy;
        }

        Point (int x, int y) {
            this.x = x;
            this.y = y;

        }
    }

    class Utils {
        static int add(int a, int b) {
            return a + b;
        }
    }