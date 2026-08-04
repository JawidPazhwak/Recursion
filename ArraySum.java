public class ArraySum {
    public static void main(String[] args) {
        int[] arr = {1,2,3};
        ArraySum a = new ArraySum();
        System.out.println(a.sum(arr, arr.length));
    }   
    public int sum(int[] arr, int n){
        if(n<=0){
            return 0;
        }
        return sum(arr, n-1) + arr[n-1];
    }    
}
