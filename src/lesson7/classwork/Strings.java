package lesson7.classwork;

import java.util.Arrays;

public class Strings {


    public static void main(String[] args) {

        String str = " This is beginnersBook tutorial";

        System.out.println(str.startsWith(" Th"));

        System.out.println(str.replace('T','L'));

        String [] parts = str.split(" ");
        System.out.println(Arrays.toString(parts));

        parts = str.split( " ");
        System.out.println(String.join("-"));
    }


}
