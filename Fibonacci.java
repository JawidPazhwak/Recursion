public class Fibonacci {
    public static void main(String[] args) {
        Fibonacci f = new Fibonacci();
        int n = 3;
        System.out.println(f.fib(n));
        f.show(n);
    }
    public int fib(int n){
        if(n == 0){
            return 0;
        }
        if(n == 1){
            return 1;
        }
        return fib(n-1) + fib(n-2);
    }
    public void show(int n){
        for(int i = 0; i < n; i ++){
            System.out.print(fib(i) + " ");
        }
    }
}
