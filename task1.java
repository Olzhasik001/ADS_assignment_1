import java.util.Scanner;
public class task1 {
    public static void main(String[] args){
        Scanner n=new Scanner(System.in);
        System.out.println("how many number you will write?");
        int num=n.nextInt();
        int[] arr= new int[num];
        System.out.println("elements:");
        for(int i=0;i<num;i++){
            arr[i]=n.nextInt();
        }
        int min=arr[0];
        for(int i=1;i<num;i++){
            if(arr[i]<min){
                min=arr[i];
            }
        }
        System.out.println(min);
    }
}
