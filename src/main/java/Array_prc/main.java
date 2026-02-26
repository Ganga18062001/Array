package Array_prc;
 class Student{

     void display(){
         int[] arr = {10,20,30,40,50};
//         int[] arr;
//         arr= new int[3];
//         for (int i = 0; i < arr.length; i++) {
//             System.out.print(arr[i] +" ");
//         }
         for(int no : arr){
             System.out.print(no + " ");
         }


     }
 }
public class main {
    public static void main(String[] args) {
        Student student = new Student();
        student.display();

        int[] marks = new int[5];

//        int[] marks ;
//        marks = new int[6];

    }
}
