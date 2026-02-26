package Array_prc;

public class Update_ele {
    public static void main(String[] args) {
        int[] score = {10,20,30,40,50};
        int upIndex = 3;
        int ele = 400;
        score[upIndex] = ele;

        for (int upScore : score){
            System.out.print(upScore+" ");
        }

    }
}
