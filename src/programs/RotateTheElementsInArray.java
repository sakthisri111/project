package programs;

public class RotateTheElementsInArray {

        public static void main(String[] args) {

            int[] a = {10, 20, 30, 40, 50};
            int n = 2;

            n = n % a.length;

            int[] b = new int[a.length];

            for (int i = 0; i < a.length; i++) {

                b[(i + n) % a.length] = a[i];

            }

            System.out.println("Array after right rotation:");

            for (int i = 0; i < b.length; i++) {
                System.out.print(b[i] + " ");
            }
        }

}
