public class CountSetBits {
    public static void main(String[] args) {
        CountSetBits b = new CountSetBits();
        int n = 21;
        System.out.println(b.count(n));
    }
    public int count(int n){
        if(n / 2 == 0){
            return n % 2;
        }
        return count(n/2) + n % 2;
    }
}
