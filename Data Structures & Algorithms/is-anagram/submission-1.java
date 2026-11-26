class Solution {
    public boolean isAnagram(String s, String t) {
        char arr[] = s.toCharArray();
        char nums[] = t.toCharArray();
        Arrays.sort(arr);
        Arrays.sort(nums);

        if(arr.length != nums.length)return false;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != nums[i]) {
                return false;
            }
        }
        return true;
    }
}
