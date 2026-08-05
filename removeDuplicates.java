public class removeDuplicates {
    public static void main(String[] args) {
        removeDuplicates r = new removeDuplicates();
        String str = "geeksforgeeks";
        boolean[] result = new boolean[26];
        r.remove(str, result,0);
        System.out.println();
        r.removeAdj(str, 0);
    }
    public void remove(String str, boolean[] result, int a){
        if(a == str.length()){
            return;
        }
        if(!result[str.charAt(a)-'a']){
            System.out.print(str.charAt(a));
            result[str.charAt(a)-'a'] = true;
        }
        remove(str, result, a+1);        
    }
    public void removeAdj(String str, int a){
        if(a == str.length()){
            return;
        }
        if(a == 0 || str.charAt(a) != str.charAt(a-1)){
            System.out.print(str.charAt(a));
        }
        removeAdj(str, a+1);
    }
    public void removeAlladj(String str, int a){
        
    }
}
