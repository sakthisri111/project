package programs;

public class MaxAndMinCharInString {

        public static void main(String[] args) {

            String s = "programming";

            int max = 0;
            int min = s.length();

            char maxChar = ' ';
            char minChar = ' ';

            for (int i = 0; i < s.length(); i++) {

                int count = 0;

                for (int j = 0; j < s.length(); j++) {

                    if (s.charAt(i) == s.charAt(j)) {
                        count++;
                    }
                }

                if (count > max) {

                    max = count;
                    maxChar = s.charAt(i);
                }

                if (count < min) {

                    min = count;
                    minChar = s.charAt(i);
                }
            }

            System.out.println("Maximum occurring character: " + maxChar);
            System.out.println("Maximum frequency: " + max);

            System.out.println("Minimum occurring character: " + minChar);
            System.out.println("Minimum frequency: " + min);
        }

}
