//package lesson4;
//
//import java.util.Arrays;
//import java.util.Random;
//import java.util.Scanner;
//
//public class TicTacToe {
//    public static final int SIZE = 5;
//
//    public static final char DOT_EMPTY = '-';
//    public static final char DOT_X = 'X';
//    public static final char DOT_0 = '0';
//    public static final char DOTS_TO_WIN = 4;
//
//    public static final char [] [] map = new char [SIZE] [SIZE];
//
//
//
//    public static void main(String[] args) {
//        initMap();
//        printMap();
//
//        while (true) {
//            humanTurn();
//            printMap();
//            if (isWin(DOT_X)) {
//                System.out.println("Человек победил");
//                break;
//            }
//            if (isMapFull()) {
//                System.out.println("Ничья");
//                break;
//            }
//
//
//            computerTurn();
//            printMap();
//            if (isWin(DOT_0)) {
//                System.out.println("Компьютер победил");
//                break;
//            }
//            if (isMapFull()) {
//                System.out.println("Ничья");
//                break;
//            }
//        }
//    }
//
//
//
//
//
//    private static boolean isMapFull () {
//        for (int i = 0; i < SIZE; i ++){
//            for (int j = 0; j < SIZE; j++) {
//                if (map [i] [j] == DOT_EMPTY){
//                    return false;
//                }
//            }
//        }
//        return true;
//    }
//
//    private static boolean isWin ( char symbol) {
//        if (checkRowsandCols(symbol)) return true;
//        return checkDiagonals(symbol);
//    }
//
//    private static boolean checkDiagonals (char symbol) {
//        for (int i = 0; i < SIZE; i++) {
//            int mainDiagonal = 0;
//            int sideDiagonal = 0;
//            for (int j = 0; j < SIZE; j++) {
//                mainDiagonal = (map [i] [i] == symbol) ? mainDiagonal + 1 : 0;
//                sideDiagonal = (map [i] [map.length - 1 - i] == symbol) ? sideDiagonal + 1 : 0;
//                if (mainDiagonal == DOTS_TO_WIN || sideDiagonal == DOTS_TO_WIN)
//                    return true;
//            }
//        }
//        return false;
//    }
//
//    private static boolean checkRowsandCols (char symbol){
//
//        for (int i = 0; i < SIZE; i++) {
//            int rowCounter = 0;
//            int colCounter = 0;
//            for (int j = 0; j < SIZE; j++) {
//                rowCounter = (map [i] [j] == symbol) ? rowCounter + 1 : 0;
//                colCounter = (map [i] [j] == symbol) ? colCounter + 1 : 0;
//                if (rowCounter == DOTS_TO_WIN || colCounter == DOTS_TO_WIN)
//                return true;
//            }
//
//        }
//            return false;
//    }
////        if (map [0][0] == symbol && map [0][1] == symbol && map [0][2] == symbol ) return true;
////        if (map [1][0] == symbol && map [1][1] == symbol && map [1][2] == symbol ) return true;
////        if (map [2][0] == symbol && map [2][1] == symbol && map [2][2] == symbol ) return true;
////
////        if (map [0][0] == symbol && map [1][2] == symbol && map [2][0] == symbol ) return true;
////        if (map [0][1] == symbol && map [1][1] == symbol && map [2][1] == symbol ) return true;
////        if (map [0][2] == symbol && map [1][2] == symbol && map [2][2] == symbol ) return true;
////
////        if (map [0][0] == symbol && map [1][1] == symbol && map [2][2] == symbol ) return true;
////        if (map [0][2] == symbol && map [1][1] == symbol && map [2][0] == symbol ) return true;
////
////        return false;
//
//
//
//
//    private static void computerTurn(){
//        int x;
//        int y;
//
//        Random random = new Random();
//
//        do {
//            x = random.nextInt(SIZE);
//            y = random.nextInt(SIZE);
//        } while (map [x] [y] != DOT_EMPTY);
//
//        map [x] [y] = DOT_0;
//    }
//
//
//    public static void printMap() {
//        printHeader();
//        printBody();
//        System.out.println();
//
//    }
//
//    private static void humanTurn () {
//
//        Scanner scanner = new Scanner(System.in);
//        int x;
//        int y;
//
//        do {
//            System.out.println("Введите координаты в формате X Y");
//            x = readInt(scanner) -1;
//            y = readInt(scanner) -1;
//
//            if (x == -1 || y == -1) {
//                System.out.println("Координаты должны быть числом");
//                scanner.nextLine();
//            } else if (x < 0 || x >= SIZE || y < 0 || y >= SIZE) {
//                System.out.println(" Данные введены некорректно.");
//
//            } else if (map[x][y] != DOT_EMPTY) {
//                System.out.println("Клетка уже заполнена.");
//            } else {
//                break;
//
//            }
//
//        } while (true);
//
//        map[x][y] = DOT_X;
//
//    }
//
//        private static int readInt (Scanner scanner) {
//            return scanner.hasNextInt() ? scanner.nextInt() : -1;
////            if (scanner.hasNextInt()){
////                return scanner.nextInt();
////            } else {
////                return -1;
////            }
//        }
//
//
//
////        String coordinatesText = scanner.nextLine();
////        String[] cords = coordinatesText.split(" ", 2);
////        int x = Integer.parseInt(cords[0]);
////        int y = Integer.parseInt(cords[1]);
//
//
//
//    private static void printBody() {
//        for (int i = 0; i < SIZE; i++) {
//            System.out.print((i + 1)+ " ");
//            for (int j = 0; j < SIZE; j++) {
//                System.out.print(map [i] [j] + " ");
//            }
//            System.out.println();
//
//        }
//    }
//
//    private static void printHeader () {
//        for (int i = 0; i <= SIZE; i++) {
//            System.out.print(i + " ");
//        }
//        System.out.println();
//
//    }
//
//    private static void initMap() {
//        for (int i = 0; i < SIZE; i++) {
//            Arrays.fill(map [i],DOT_EMPTY);
////            for (int j = 0; j < SIZE; j++) {
////                map [i] [j] = DOT_EMPTY;
//
//            }
//
//        }
//    }
//
//
//
//
//
//
//
//
