#include <iostream>
using namespace std;

class QuickSorter {
private:
    int* arr;
    int n;

    void quickSort(int left, int right) {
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

public:
    QuickSorter(int* data, int size) {
        n = size;
        arr = new int[n];
        for (int i = 0; i < n; i++) arr[i] = data[i];
    }

    ~QuickSorter() {
        delete[] arr;
    }

    void sort() {
        if (n > 0) quickSort(0, n - 1);
    }

    void print() {
        for (int i = 0; i < n; i++) {
            if (i > 0) cout << ' ';
            cout << arr[i];
        }
        cout << '\n';
    }
};

int main() {
    int n;
    cin >> n;

    int* data = new int[n];
    for (int i = 0; i < n; i++) cin >> data[i];

    QuickSorter sorter(data, n);
    sorter.sort();
    sorter.print();

    delete[] data;
    return 0;
}
