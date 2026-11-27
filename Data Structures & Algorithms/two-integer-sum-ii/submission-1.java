class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int n = numbers.length;
        int res[] = new int[2];
        int low = 0;
        int high = n - 1;

        while (low < high) {
            int ele = numbers[low] + numbers[high];

            if (ele == target) {
                res[0] = low+1;
                res[1] = high+1;
                return res;
            } else if (ele < target) {
                low++;
            } else {
                high--;
            }
        }
        return new int[] {-1, -1};
    }
}
