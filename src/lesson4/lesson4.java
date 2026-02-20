//package lesson4;
//
//import java.util.Arrays;
//
//public class lesson4 {
//
//    public static final char DOT_X = 'X';
//    public static final char DOT_0 = '0';
//    public static final char DOT_EMPTY = '-';
//
//    public static final int SIZE = 3;
//
//    public static final char [] [] map = new char[SIZE][SIZE];
//
//
//    public static void main(String[] args) {
//        initMap();
//        printMap();
//
//
//    }
//
//    public static void printMap(){
//        printHead();
//        printBody();
//
//    }
//
//    private static void printBody() {
//        for (int i = 0; i < SIZE; i++) {
//            System.out.print((i + 1) + " ");
//            for (int j = 0; j < SIZE; j++) {
//                System.out.println(map [i] [j] + " ");
//            }
//            System.out.println();
//        }
//    }
//
//    private static void printHead() {
//        for (int i = 0; i < SIZE; i++) {
//            System.out.print(i + " ");
//
//        }
//        System.out.println();
//    }
//
//    private static void initMap() {
//        for (int i = 0; i < SIZE; i++){
//            Arrays.fill(map [i],DOT_EMPTY);
////            for (int j = 0; j < SIZE; j++) {
////                map [i][j] = DOT_EMPTY;
//            }
//
//        }
//
//    }
//
