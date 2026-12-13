#include <iostream>
using namespace std;

class QuickSelector {
private:
    int* arr;
    int n;

    int quickSelect(int left, int right, int k) {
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

public:
    QuickSelector(int* data, int size) {
        n = size;
        arr = new int[n];
        for (int i = 0; i < n; i++) arr[i] = data[i];
    }

    ~QuickSelector() {
        delete[] arr;
    }

    int select(int k) {
        return quickSelect(0, n - 1, k - 1);
    }
};

int main() {
    int n, k;
    cin >> n >> k;

    int* data = new int[n];
    for (int i = 0; i < n; i++) cin >> data[i];

    QuickSelector selector(data, n);
    cout << selector.select(k) << '\n';

    delete[] data;
    return 0;
}
