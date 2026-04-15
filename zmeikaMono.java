import java.util.Scanner;
import java.io.IOException;
import java.util.Random;

public class zmeikaMono {
    public static void main(String[] args) {

        int upDown = 8;
        int leftRight = 20;

        char[][] field = new char[upDown][leftRight];

        boolean gameStatus = true;

        int[] snakeX = new int[100];
        int[] snakeY = new int[100];

        int length = 3;

        snakeY[0] = 3;
        snakeX[0] = 7;
        snakeY[1] = 3;
        snakeX[1] = 6;
        snakeY[2] = 3;
        snakeX[2] = 5;

        char snakeHead = '●';
        char snakeBody = '◌';
        char apple = '\uF8FF';

        Random random = new Random();

        System.out.println(ANSI_RED + "\n             Правила игры:" + ANSI_RESET);
        System.out.println("a + Enter - влево  d + Enter - вправо");
        System.out.println("w + Enter - вверх  s + Enter - вниз");
        System.out.println("\nЖми ENTER!!!");

        Scanner privet = new Scanner(System.in);
        privet.nextLine();

        int appleX = 0;
        int appleY = 0;

        enum direction {
            up,
            down,
            left,
            right
        }
        char postdvij = 'd';

        Scanner dvij = privet;

//        for (int i = 0; i < upDown - 1; i++) {
//            for (int j = 0; j < leftRight - 1; j++) {
//                field[i][j] = '#';
//                field[0][0] = 'e';
//                field[1][2] = '|';
//                System.out.print(field[i][j]);
//            }
//            System.out.println();
//        }
//        System.out.println();
        boolean appGood = false;
        while (appGood == false){
            appleY = 1 + random.nextInt(upDown - 2);
            appleX = 1 + random.nextInt(leftRight - 2);
            appGood = true;
            for (int k = length - 1; k >= 0; k--) {
                if (snakeY[k] == appleY && snakeX[k] == appleX) {
                    appGood = false;
                    break;
                }
            }
        }
        while (gameStatus) {
            for (int i = 0; i < upDown; i++) {
                for (int j = 0; j < leftRight; j++) {
                    int yes = 0;
                    for (int k = 0; k < length; k++) {
                        if (i == snakeY[k] && j == snakeX[k] && k == 0) {
                            yes = 1;
                            break;
                        }
                        else if (i == snakeY[k] && j == snakeX[k] && k != 0) {
                            yes = 2;
                            break;
                        }
                    }
                    if (yes == 1) {
                        System.out.print(ANSI_GREEN + snakeHead + "  " + ANSI_RESET);
                        continue;
                    }
                    else if (yes == 2) {
                        System.out.print(ANSI_GREEN + snakeBody + "  " + ANSI_RESET);
                        continue;
                    }
//                    if (i == snakeY[0] && j == snakeX[0]) {
//                        System.out.print(snakeHead);
//                        continue;
//                    }
//                    if (i == snakeY[1] && j == snakeX[1]) {
//                        System.out.print(snakeBody);
//                        continue;
//                    }
//                    if (i == snakeY[2] && j == snakeX[2]) {
//                        System.out.print(snakeBody);
//                        continue;
//                    }
                    if (i == appleY && j == appleX) {
                        System.out.print(ANSI_BRIGHT_YELLOW + apple + "  " + ANSI_RESET);
                        continue;
                    }
                    if (i == 0 || i == upDown - 1) {
                        field[i][j] = '=';
                    } else if (j == 0 || j == (leftRight - 1)) {
                        field[i][j] = '|';
                    } else {
                        field[i][j] = ' ';
                    }

//                    if ((i == (upDown / 2)) && (j == (leftRight / 2))) {
//                        field[i][j] = '●';
//                    }
//                    int snakeHead = field[snakeY[0]][snakeX[0]];
                    System.out.print(field[i][j] + "  ");
                }
                System.out.println();
            }
            try {
                Thread.sleep(1300);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            try {
                int n = System.in.available();
                if (n > 0) {
                    String input = dvij.nextLine();

                    switch (input) {
                        case "w":
//                    for (int k = length; k > 0; k--) {
//                        snakeY[2] = snakeY[1];
//                        snakeY[1] = snakeY[0];
//                        snakeX[2] = snakeX[1];
//                        snakeX[1] = snakeX[0];
//                        snakeY[0]--;
                            if (postdvij != 's') {postdvij = 'w';}
//                        break;
//                    }
                            break;
                        case "a":
//                    for (int k = length; k > 0; k--) {
//                        snakeX[2] = snakeX[1];
//                        snakeX[1] = snakeX[0];
//                        snakeY[2] = snakeY[1];
//                        snakeY[1] = snakeY[0];
//                        snakeX[0]--;
                            if (postdvij != 'd') {postdvij = 'a';}
//                        break;
//                    }
                            break;
                        case "s":
//                    for (int k = length; k > 0; k--) {
//                        snakeY[2] = snakeY[1];
//                        snakeY[1] = snakeY[0];
//                        snakeX[2] = snakeX[1];
//                        snakeX[1] = snakeX[0];
//                        snakeY[0]++;
                            if (postdvij != 'w') {postdvij = 's';}
//                        break;
//                    }
                            break;
                        case "d":
//                    for (int k = length; k > 0; k--) {
//                        snakeX[2] = snakeX[1];
//                        snakeX[1] = snakeX[0];
//                        snakeY[2] = snakeY[1];
//                        snakeY[1] = snakeY[0];
//                        snakeX[0]++;
                            if (postdvij != 'a') {postdvij = 'd';}
//                        break;
//                    }
                            break;
                        default:
                            break;
                    }
                }
            }
            catch (IOException e) {
                e.printStackTrace();
            }

            if (postdvij == 'w') {
                for (int k = length - 1; k > 0; k--) {
                    snakeX[k] = snakeX[k - 1];
                    snakeY[k] = snakeY[k - 1];
                }
                snakeY[0]--;
            } else if (postdvij == 'a') {
                for (int k = length - 1; k > 0; k--) {
                    snakeX[k] = snakeX[k - 1];
                    snakeY[k] = snakeY[k - 1];
                }
                snakeX[0]--;
            } else if (postdvij == 's') {
                for (int k = length - 1; k > 0; k--) {
                    snakeX[k] = snakeX[k - 1];
                    snakeY[k] = snakeY[k - 1];
                }
                snakeY[0]++;
            } else if (postdvij == 'd') {
                for (int k = length - 1; k > 0; k--) {
                    snakeX[k] = snakeX[k - 1];
                    snakeY[k] = snakeY[k - 1];
                }
                snakeX[0]++;
            }


            if (snakeY[0] == appleY && snakeX[0] == appleX) {
                length++;
                boolean appGood1 = false;
                while (appGood1 == false){
                    appleY = 1 + random.nextInt(upDown - 2);
                    appleX = 1 + random.nextInt(leftRight - 2);
                    appGood1 = true;
                    for (int k = length - 1; k >= 0; k--) {
                        if (snakeY[k] == appleY && snakeX[k] == appleX) {
                            appGood1 = false;
                            break;
                        }
                    }
                }

            }
            if (snakeX[0] == leftRight - 1 || snakeX[0] == 0 ||
            snakeY[0] == 0 || snakeY[0] == upDown - 1) {
                gameStatus = false;
            }
            for (int k = length - 1; k > 0;k--) {
                if (snakeX[0] == snakeX[k] && snakeY[0] == snakeY[k]) {
                    gameStatus = false;
                }
            }
//            for (int k = length;k > 0; k--) {
//                snakeX[2] = snakeX[1];
//                snakeX[1] = snakeX[0];
//                snakeX[0]++;
//                break;
//            }

//            for (int k = 0; k < length - 1; k++) {
//                if (int[] i == snakeX[0]) {
//
//                }
                    }
//                    System.out.print("GAME OVER");
                    System.out.println(ANSI_RED + "GAME OVER" + ANSI_RESET);
                }

//    System.out.println("●~~~~~");
    static final String ANSI_RED = "\u001B[31m";
    static final String ANSI_GREEN = "\u001B[32m";
    static final String ANSI_RESET = "\u001B[0m";
    static final String ANSI_BRIGHT_YELLOW = "\u001B[93m";
//
//// Печать головы
//    System.out.println(ANSI_GREEN + "●~~~~~" + ANSI_RESET);
//    System.out.println(ANSI_GREEN + "֎◌◌◌◌" + ANSI_RESET);
//    System.out.println(ANSI_GREEN + "\u06DD◌◌◌◌" + ANSI_RESET);
//    System.out.println(ANSI_GREEN + "⚉~~~~" + ANSI_RESET);
//    System.out.println(ANSI_GREEN + "●○○○○○" + ANSI_RESET);

}
//
//public class d (int[] snakeX ) {
//            for (int k = length;k > 0; k--) {
//        snakeX[2] = snakeX[1];
//        snakeX[1] = snakeX[0];
//        snakeX[0]++;
//        break;
//    }
//}
