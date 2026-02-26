package Array_prc;

public class Search_ele {
    public static void main(String[] args) {
        int[] score = {100,20,30,40,50,60,90};

        int find = 60;

        boolean check = false;


        for (int i = 0; i < score.length; i++) {

            if (score[i]== find){
                System.out.println("Element present at index : "+i);
                check = true;
                break;

            }
        }
        if(check == false){
            System.out.println("Element not found in array");
        }
    }
}
