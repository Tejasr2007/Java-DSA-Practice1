
public class DuplicateAndMissing {
    public static void main(String[] args) {

        int arr[] = {1, 2, 2, 4, 5};

        int n = arr.length;

        int freq[] = new int[n + 1];

        for (int i = 0; i < n; i++) {
            freq[arr[i]]++;
        }

        for (int i = 1; i <= n; i++) {

            if (freq[i] == 2) {
                System.out.println("Duplicate: " + i);
            }

            if (freq[i] == 0) {
                System.out.println("Missing: " + i);
            }
        }
    }
}
