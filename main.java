import java.util.Scanner;
import java.util.Arrays;
public class main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n-1];
        /*int max=0;
        int second=0;
        */
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
       /* for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr.length;j++){
                if(arr[i]>max){
                    max=arr[i];
                }
                if(arr[j]>second && arr[j]<max){
                    second=arr[j];
                }
            }
        }
        System.out.println("Second largest:" + second);
        */
        /*int odd=0;
        int even=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]%2==0){
                even++;
            }
            else{
                odd++;
            }
        }
        System.out.print("Even:"+even);
        System.out.println("Odd:"+odd);*/
        /*for (int i = 0; i < arr.length; i++) {
            for (int j = arr.length-1-i; j > i; j--) {
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
                break;
            }
        }
        System.out.println("Reversed array:"+Arrays.toString(arr));*/
        int missing=n;
        for(int i=0;i<arr.length;i++){
            if(arr[i]!=i+1){
                missing = i+1;
                break;
            }
        }
        System.out.print("Missing:"+ missing);
    }
}
