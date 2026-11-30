
class Solution {
    public int[] relativeSortArray(int[] arr1, int[] arr2) {
        int[] count = new int[1001];
        int k = 0;

        for (int x : arr1) count[x]++;

        for (int x : arr2) {
            while (count[x]-- > 0)
                arr1[k++] = x;
        }

        for (int i = 0; i < count.length; i++) {
            while (count[i]-- > 0)
                arr1[k++] = i;
        }

        return arr1;
    }
}
