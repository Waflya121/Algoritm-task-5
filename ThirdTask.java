#include <iostream>
using namespace std;

class IntervalMerger {
private:
    int* starts;
    int* ends;
    int n;

    void quickSort(int left, int right) {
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

public:
    IntervalMerger(int* s, int* e, int size) {
        n = size;
        starts = new int[n];
        ends = new int[n];
        for (int i = 0; i < n; i++) {
            starts[i] = s[i];
            ends[i] = e[i];
        }
    }

    ~IntervalMerger() {
        delete[] starts;
        delete[] ends;
    }

    void merge() {
        if (n == 0) {
            cout << 0 << '\n';
            return;
        }

        quickSort(0, n - 1);

        int* resL = new int[n];
        int* resR = new int[n];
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

        cout << count << '\n';
        for (int i = 0; i < count; i++) {
            cout << resL[i] << ' ' << resR[i] << '\n';
        }

        delete[] resL;
        delete[] resR;
    }
};

int main() {
    int n;
    cin >> n;

    int* starts = new int[n];
    int* ends = new int[n];
    for (int i = 0; i < n; i++) {
        cin >> starts[i] >> ends[i];
    }

    IntervalMerger merger(starts, ends, n);
    merger.merge();

    delete[] starts;
    delete[] ends;
    return 0;
}
