import java.util.Scanner;

class QuickSorter {
    private int[] arr;
    private int n;

    public QuickSorter(int[] data) {
        n = data.length;
        arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = data[i];
        }
    }

    private void quickSort(int left, int right) {
        if (left >= right) return;

        int pivot = arr[left + (right - left) / 2];
        int i = left;
        int j = right;

        while (i <= j) {
            while (arr[i] < pivot) i++;
            while (arr[j] > pivot) j--;
            if (i <= j) {
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
                i++;
                j--;
            }
        }

        quickSort(left, j);
        quickSort(i, right);
    }

    public void sort() {
        if (n > 0) quickSort(0, n - 1);
    }

    public void print() {
        for (int i = 0; i < n; i++) {
            if (i > 0) System.out.print(' ');
            System.out.print(arr[i]);
        }
        System.out.println();
    }
}

public class FourthTask {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int[] data = new int[n];
        for (int i = 0; i < n; i++) {
            data[i] = sc.nextInt();
        }

        QuickSorter sorter = new QuickSorter(data);
        sorter.sort();
        sorter.print();
        
        sc.close();
    }
}
