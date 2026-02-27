package Binary_search;
//array must be array sorted.,Binary Search is used to find an element in a sorted array.
//Time Complexity
//O(log n)
//Space Complexity
//O(1)
public class Search {
    public static void main(String[] args) {
        int[] arr = {10,20,30,40,50,60,70,80,90};
        int ele = 100;

        int start = 0;
        int end = arr.length-1;


        while(start <= end){
            int mid = (start + end) / 2;

            if(arr[mid] == ele){
                System.out.println("Element found at "+mid+" index");
            }
            if(ele>arr[mid]){
                start = mid+1;
            }else{
                end = mid - 1;
            }
        }
        System.out.println("Elemnt is not present in array");
    }
}
