package Array_prc;
// I am trying to add elemnt at index at 2 =100
public class Insert_ele {
    public static void main(String[] args) {
        int[] marks = {50,60,70,80,90,100};

        int[] marksAadd = new int[marks.length+1];
        int index = 2;
        int element = 100;

        //add element 0 to 1 index
        for (int i = 0; i < index; i++) {
            marksAadd[i] = marks[i];
        }
//        for(int ma : marksAadd){
//            System.out.print(ma+" ");
//
//        }

        marksAadd[2] = element;

        //remaining element add to another array

        for(int j = index;j<marks.length;j++){

            marksAadd[j+1] = marks[j];
        }
        System.out.println("original array is :");

        for(int mark : marks){
            System.out.print(mark+" ");
        }

        System.out.println();

        System.out.println("Updated array is :");
        for(int mark : marksAadd){
            System.out.print(mark+" ");
        }


        
    }
}
