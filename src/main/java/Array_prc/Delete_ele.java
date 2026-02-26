package Array_prc;

public class Delete_ele {
    public static void main(String[] args) {
        int[] arr = {10,20,30,40,50,60};

        int[] newArr = new int[arr.length-1];
        int j = 0;

        int deleIndex = 1;

        for (int i = 0; i < arr.length; i++) {
            if(i==deleIndex){
                continue;
            }
            newArr[j] = arr[i];
            j++;

        }
        for (int ar : newArr){
            System.out.print(ar+" ");
        }
    }
}
