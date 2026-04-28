public class Experiment {
    Sorter sorter=new Sorter();
    Searcher searcher=new Searcher();
    public long measureSort(int[] arr,String type){
        int[] copy=arr.clone();
        long start=System.nanoTime();
        if(type.equals("basic")){
            sorter.basicSort(copy);
        }else{
            sorter.advancedSort(copy);
        }
        long end=System.nanoTime();
        return end-start;
    }
    public long measureSearch(int[] arr,int target){
        int[] copy=arr.clone();
        sorter.advancedSort(copy);
        long start=System.nanoTime();
        searcher.search(copy,target);
        long end=System.nanoTime();
        return end-start;
    }
    public void runAllExperiment(){
        int[] sizes={10,100,1000};
        for(int i=0;i<sizes.length;i++){
            int size=sizes[i];
            int[] randomArr=sorter.generateRandomArray(size);
            int[] sortedArr=randomArr.clone();
            sorter.advancedSort(sortedArr);
            System.out.println("Size: " + size);
            long bubbleRandom=measureSort(randomArr,"basic");
            long heapRandom=measureSort(randomArr,"advanced");
            long bubbleSorted=measureSort(sortedArr,"basic");
            long heapSorted=measureSort(sortedArr,"advanced");
            int target=randomArr[size/2];
            long searchTime=measureSearch(randomArr,target);
            System.out.println("Random Bubble: " + bubbleRandom);
            System.out.println("Random Heap: " + heapRandom);
            System.out.println("Sorted Bubble: " + bubbleSorted);
            System.out.println("Sorted Heap: " + heapSorted);
            System.out.println("Binary Search: " + searchTime);
            System.out.println("---------------");
        }
    }
}
