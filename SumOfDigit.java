public class SumOfDigit {
    public static void main(String[] args) {
        SumOfDigit d = new SumOfDigit();
        int n = 12345;
        System.out.println(d.sum(n));

    }
    public int sum(int n){
        if(n == 0){
            return 0;
        }
        return sum(n/10) + n % 10;
    }
}
