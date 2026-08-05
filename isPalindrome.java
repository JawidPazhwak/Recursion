public class isPalindrome {
    public static void main(String[] args) {
        isPalindrome p = new isPalindrome();
        String str = "abba";
        System.out.println(p.isPalindrome(str, 0, str.length()-1));
    }
    public boolean isPalindrome(String str, int start, int end){
        if(start >= end){
            return true;
        } 
        if (str.charAt(start) != str.charAt(end)){
            return false;
        }
        return isPalindrome(str, start+1, end-1);
    }    
}
