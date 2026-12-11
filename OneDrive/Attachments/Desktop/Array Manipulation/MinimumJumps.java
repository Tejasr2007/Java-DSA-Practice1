
public class MinimumJumps {
    public static void main(String[] args) {

        int arr[] = {2, 3, 1, 1, 4};

        int n = arr.length;

        int jumps = 0;
        int end = 0;
        int far = 0;

        for (int i = 0; i < n - 1; i++) {

            far = Math.max(far, i + arr[i]);

            if (i == end) {

                jumps++;
                end = far;

                if (end >= n - 1) {
                    break;
                }

                if (i >= far) {
                    jumps = -1;
                    break;
                }
            }
        }

        System.out.println(jumps);
    }
}
