public class Factorial {
    public static void main(String[] args) {
        Factorial f = new Factorial();
        int n = 5;
        System.out.println(f.fac(n));
    }
    public int fac(int n){
        if(n == 0){
            return 1;
        }
        return fac(n-1) * n;
    }    
}
