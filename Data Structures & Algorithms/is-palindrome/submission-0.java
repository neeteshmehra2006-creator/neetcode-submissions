class Solution {

    public boolean isPalin(String c){
        String s = c;
        char arr[] = c.toCharArray();
        int low = 0;
        int high = arr.length-1;

        while(low < high){
            char temp = arr[low];
            arr[low] = arr[high];
            arr[high] = temp;
            low++;
            high--;
        }
        String res = new String(arr);
        return c.equals(res);
    }
    public boolean isPalindrome(String s) {
    String res = s.toLowerCase(); 
    String ch = "";

    for(int i = 0; i<res.length(); i++){
        char c = res.charAt(i);
        if(Character.isLetterOrDigit(c)){
            ch = ch + c;
        }
    }
    return isPalin(ch);
    }
}
