package Sorting;
//Time complexity is :O(n*n)  worst case and average case
//Space complexity is : 0(1)
public class Bubble_sort {
    public static void main(String[] args) {
        int[] roll = {1,3,4,5,9,8,2};
        int len = roll.length;
        int temp = 0;

        for (int i = 1; i < len; i++) {
            boolean swap = false;
            for (int j = 0; j < len-i ; j++) {

                if (roll[j] > roll[j+1]) {
                    temp = roll[j];
                    roll[j] = roll[j+1];
                    roll[j+1] = temp;
                    swap = true;

                }

            }
            if(swap==false){
                break;
        }


        }
        for(int ro : roll){
            System.out.print(ro+" ");
        }
    }
}
