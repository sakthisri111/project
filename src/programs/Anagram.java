package programs;

import java.util.Arrays;

public class Anagram {
    public static void main(String[] args) {

        String s1 = "listen";
        String s2 = "silent";

        if (s1.length() != s2.length()) {

            System.out.println("Strings are not Anagrams");

        } else {

            char[] a = s1.toCharArray();
            char[] b = s2.toCharArray();

            Arrays.sort(a);
            Arrays.sort(b);

            if (Arrays.equals(a, b)) {

                System.out.println("Strings are Anagrams");

            } else {

                System.out.println("Strings are not Anagrams");
            }
        }
    }
}

