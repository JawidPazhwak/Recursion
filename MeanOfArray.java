public class MeanOfArray {
    public static void main(String[] args) {
        MeanOfArray m = new MeanOfArray();
        int[] arr = {1, 2, 3, 4, 5};
        System.out.println(m.mean(arr, 5));
    }
    public double mean(int[] arr, int n){
        if(n == 1){
            return arr[0];
        }
        return (mean(arr, n-1)*(n-1)+arr[n-1])/n;
    }
    
}
