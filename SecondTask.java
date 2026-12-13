import java.util.Scanner;

class QuickSelector {
    private int[] arr;
    private int n;

    public QuickSelector(int[] data) {
        n = data.length;
        arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = data[i];
        }
    }

    private int quickSelect(int left, int right, int k) {
        while (true) {
            if (left == right) return arr[left];

            int pivot = arr[left + (right - left) / 2];
            int i = left;
            int j = right;

            while (i <= j) {
                while (arr[i] > pivot) i++;
                while (arr[j] < pivot) j--;
                if (i <= j) {
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                    i++;
                    j--;
                }
            }

            if (k <= j) {
                right = j;
            } else if (k >= i) {
                left = i;
            } else {
                return arr[k];
            }
        }
    }

    public int select(int k) {
        return quickSelect(0, n - 1, k - 1);
    }
}

public class SecondTask {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();

        int[] data = new int[n];
        for (int i = 0; i < n; i++) {
            data[i] = sc.nextInt();
        }

        QuickSelector selector = new QuickSelector(data);
        System.out.println(selector.select(k));

        sc.close();
    }
}
