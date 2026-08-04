public class Print {
    public static void main(String[] args){
        Print p = new Print();
        print(1);
        System.out.println(p.sum(5));
        System.out.println(p.factorial(5));
    }
    public static void print(int a){
        if(a == 6){
            return;
        }
        System.out.println(a);
        print(a+1);
    }
    public int sum(int a){
        if(a == 0){
            return 0;
        }
        return a + sum(a-1);
    }
    public int factorial(int n){
        if(n == 1){
            return 1;
        }
        return n * (factorial(n-1));
    }
}