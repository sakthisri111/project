package programs;

public class Third_Largest {

    public static void main(String[] args) {

        int[] a = {10, 50, 30, 90, 40, 70};

        int first = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;
        int third = Integer.MIN_VALUE;

        for (int i = 0; i < a.length; i++) {

            if (a[i] > first) {

                third = second;
                second = first;
                first = a[i];

            } else if (a[i] > second && a[i] != first) {

                third = second;
                second = a[i];

            } else if (a[i] > third && a[i] != second && a[i] != first) {

                third = a[i];
            }
        }

        if (third == Integer.MIN_VALUE) {
            System.out.println("Third largest distinct element does not exist");
        } else {
            System.out.println("Third largest element: " + third);
        }
    }

}
