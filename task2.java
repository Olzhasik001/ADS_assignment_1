import java.util.Scanner;
public class task2 {
    public static void main(String[] args){
        Scanner n=new Scanner(System.in);
        System.out.println("how many number you will write?");
        int num= n.nextInt();
        int[] arr= new int[num];
        System.out.println("your numbers:");
        for(int i=0;i<num;i++){
            arr[i]=n.nextInt();
        }
        int count=0;
        for(int i=0;i<num;i++){
            count+=arr[i];
            //double avg=(double) count/num;
        }
        double avg=(double) count/num;
        System.out.println("result: "+avg);
    }
}
