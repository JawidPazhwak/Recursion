public class ReverseString{
    public static void main(String[] args){
        ReverseString r = new ReverseString();
        String str = "Hello";
        System.out.println(r.reverse(str, 0));
    }
    public String reverse(String str, int indx){
        if(indx == str.length()){
            return "";
        }
        return reverse(str, indx + 1) + str.charAt(indx);
    }
}