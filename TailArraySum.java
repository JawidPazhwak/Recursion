public class TailArraySum {
    public static void main(String[] args){
        TailArraySum s = new TailArraySum();
        int[] arr = {1,8,9};
        System.out.println(s.sum(arr, arr.length, 0));
    }
    public int sum(int[] arr, int n, int sum){
        if(n == 0){
            return sum;
        }
        return sum(arr, n-1, sum + arr[n-1]);
    }
}