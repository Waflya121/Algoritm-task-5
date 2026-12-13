import java.util.Scanner;

class IntervalMerger {
    private int[] starts;
    private int[] ends;
    private int n;

    public IntervalMerger(int[] s, int[] e) {
        n = s.length;
        starts = new int[n];
        ends = new int[n];
        for (int i = 0; i < n; i++) {
            starts[i] = s[i];
            ends[i] = e[i];
        }
    }

    private void quickSort(int left, int right) {
        if (left >= right) return;

        int pivotL = starts[left + (right - left) / 2];
        int pivotR = ends[left + (right - left) / 2];
        int i = left;
        int j = right;

        while (i <= j) {
            while (starts[i] < pivotL || (starts[i] == pivotL && ends[i] < pivotR)) i++;
            while (starts[j] > pivotL || (starts[j] == pivotL && ends[j] > pivotR)) j--;
            if (i <= j) {
                int tl = starts[i]; starts[i] = starts[j]; starts[j] = tl;
                int tr = ends[i]; ends[i] = ends[j]; ends[j] = tr;
                i++;
                j--;
            }
        }

        quickSort(left, j);
        quickSort(i, right);
    }

    public void merge() {
        if (n == 0) {
            System.out.println(0);
            return;
        }

        quickSort(0, n - 1);

        int[] resL = new int[n];
        int[] resR = new int[n];
        int count = 0;

        resL[0] = starts[0];
        resR[0] = ends[0];
        count = 1;

        for (int i = 1; i < n; i++) {
            if (starts[i] <= resR[count - 1]) {
                if (ends[i] > resR[count - 1]) {
                    resR[count - 1] = ends[i];
                }
            } else {
                resL[count] = starts[i];
                resR[count] = ends[i];
                count++;
            }
        }

        System.out.println(count);
        for (int i = 0; i < count; i++) {
            System.out.println(resL[i] + " " + resR[i]);
        }
    }
}

public class ThirdTask {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int[] starts = new int[n];
        int[] ends = new int[n];
        for (int i = 0; i < n; i++) {
            starts[i] = sc.nextInt();
            ends[i] = sc.nextInt();
        }

        IntervalMerger merger = new IntervalMerger(starts, ends);
        merger.merge();

        sc.close();
    }
}
