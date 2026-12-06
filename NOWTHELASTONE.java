import java.util.Scanner;
public class NOWTHELASTONE{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number of elements in the array");
        int n=sc.nextInt();
        int[] arr=new int[n];
        System.out.println("Enter the "+n+" Elements of the array:");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("Enter the number to find indices");
        int x=sc.nextInt();
        allindices(arr,n,x);

    } 
    public static int recursive(int[] input,int size,int x, int output[]){
if(size==0)
    return 0;
int small=recursive(input,size-1,x,output);
if(input[size-1]==x){
    output[small++]=size-1;

}
return small;
    }
    static void allindices(int[] input,int n,int x){
        int[] output=new int[n];
        int size=recursive(input,n,x,output);
        for(int i=0;i<size;i++){
            System.out.println(output[i]+" ");
        }
        
    }
    
}                                                                                                         