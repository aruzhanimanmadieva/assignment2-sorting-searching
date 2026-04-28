import java.util.Random;
public class Sorter {
    public int[] generateRandomArray(int size){
        int[] arr=new int[size];
        Random rand=new Random();
        for(int i=0;i<size;i++){
            arr[i]=rand.nextInt(100);
        }
        return arr;
    }
    public void printArray(int[]arr){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
    //Bubble
    public void basicSort(int[] arr){
        for(int i=0;i<arr.length-1;i++){
            for (int j = 0; j <arr.length-1-i; j++) {
                if (arr[j] > arr[j+1]){
                    int t=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=t;
                }
                }
            }
        }
        //Heap
    public void advancedSort(int[] arr){
        int n=arr.length;
        for(int i=n/2-1;i>=0;i--){
            heapify(arr,n,i);
        }
        for(int i=n-1;i>0;i--){
            int t=arr[0];
            arr[0]=arr[i];
            arr[i]=t;
            heapify(arr,i,0);
        }
    }
    private void heapify(int[] arr,int n,int i){
        int large=i;
        int left=2*i+1;
        int right=2*i+2;
        if (left < n && arr[left] > arr[large]){
            large=left;
        }
        if(right < n && arr[right] > arr[large]){
            large=right;
        }
        if(large !=i){
            int t=arr[i];
            arr[i]=arr[large];
            arr[large]=t;
            heapify(arr,n,large);
        }
        }
    }


