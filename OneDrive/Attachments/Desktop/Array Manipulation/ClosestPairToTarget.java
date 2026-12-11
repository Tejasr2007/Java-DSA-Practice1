
public class ClosestPairToTarget {
    public static void main(String[] args) {

        int arr[] = {10, 22, 28, 29, 30, 40};
        int k = 54;

        int left = 0;
        int right = arr.length - 1;

        int min = Integer.MAX_VALUE;

        int a = 0;
        int b = 0;

        while (left < right) {

            int sum = arr[left] + arr[right];

            int diff = Math.abs(k - sum);

            if (diff < min) {
                min = diff;
                a = arr[left];
                b = arr[right];
            }

            if (sum < k) {
                left++;
            } else {
                right--;
            }
        }

        System.out.println(a + " + " + b + " = " + (a + b));
    }
}
