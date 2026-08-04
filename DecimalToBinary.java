public class DecimalToBinary {
    public static void main(String[] args) {
        DecimalToBinary d = new DecimalToBinary();
        System.out.println(d.convert(10));    
    }
    public String convert(int n){
        if(n == 0){
            return "0";
        }
        if(n == 1){
            return "1";
        }
        return (convert(n/2) + n%2);
    }    
}
