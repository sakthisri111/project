package programs;

public class LeftRotate {
    public static void main(String[] args) {
        int[] a = {10, 20, 30, 40, 50};
        int n = 2;
        int length = a.length;
        n = n % length;
        int[] temp = new int[length];
        for (int i = 0; i < length; i++) {
        temp[i] = a[(i + n) % length];
                }
                System.out.println("Array after left rotation:");
                for (int i = 0; i < length; i++) {
                System.out.print(temp[i] + " ");

                }
            }
        }


