public class SortQueue {
    public int[] arr = new int[6];
    public int front = 0;
    public int rear = -1;
    public int size = 0;
    public static void main(String[] args) {
        SortQueue s = new SortQueue();
        s.add(10);
        s.add(7);
        s.add(16);
        s.add(9);
        s.add(20);
        s.add(5);
        s.show();
    }
    public void add(int a){
        if(rear == arr.length-1){
            System.out.println("Full");
            return;
        }
        rear ++;
        arr[rear] = a;
        size ++;
    }
    public void show(){
        if(isEmpty()){
            System.out.println("Empty");
            return;
        }
        for(int i = front; i <= rear; i ++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
    public boolean isEmpty(){
        return size == 0;
    }
    public int remove(){
        if(isEmpty()){
            return 0;
        }
        int temp = arr[front];
        for(int i = front; i < rear; i ++){
            arr[i] = arr[i+1];
        }
        rear --;
        size --;
        return temp;
    }
    public int peek(){
        return arr[front];
    }
}