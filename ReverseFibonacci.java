public class ReverseFibonacci {
    public static void main(String[] args) {
        ReverseFibonacci f = new ReverseFibonacci();
        int n = 5;
        f.fib(n, 0, 1);
    }
    public void fib(int n, int a, int b){
        if(n > 0){
            fib(n-1, b, b+a);
            System.out.print(a + " ");
        }
    }    
}
