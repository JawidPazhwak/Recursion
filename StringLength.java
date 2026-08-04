public class StringLength {
    public static void main(String[] args) {
        StringLength l = new StringLength();
        String str = "abcd";
        System.out.println(l.find(str, 0));
    }
    public int find(String str, int indx){
        if(indx == str.length()-1){
            return 1;
        }
        return find(str, indx+1) + 1;
    }
}
