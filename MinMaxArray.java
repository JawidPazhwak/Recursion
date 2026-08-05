public class MinMaxArray {
    public static void main(String[] args){
        MinMaxArray m = new MinMaxArray();
        int[] arr = {1,4,3,-5,-4,8,6};
        System.out.println(m.min(arr, 0));
        System.out.println(m.max(arr, 0));

    }
    public int min(int[] arr, int n){
        if(n == arr.length-1){
            return arr[n];
        }
        int next = min(arr, n+1);
        int current = arr[n];
        if(next < current){
            return next;
        }
        return current;
    }
    public int max(int[] arr, int n){
        if(n == arr.length-1){
            return arr[n];
        }
        int next = max(arr, n+1);
        int current = arr[n];
        if(next > current){
            return next;
        }
        return current;
    }
}
