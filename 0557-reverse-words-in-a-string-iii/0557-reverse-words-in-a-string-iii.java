class Solution {
    public String reverseWords(String s) {
       String arr[]  = s.split(" ");
       for(int i = 0; i<arr.length; i++){
            StringBuilder sb = new StringBuilder(arr[i]);
            String res = sb.reverse().toString();
            arr[i] = res;
       }
       String result = "";
       for(int i = 0; i<arr.length; i++){
        if(i==0){
            result = result+arr[i];
        }else{
            result = result+" "+arr[i];
        }
       }
       return result;
    }
}