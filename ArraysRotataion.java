// import java.util.*;
// public class ArraysRotataion 
// {
//     public static void main(String[] args) 
//     {
//         Scanner sc=new Scanner(System.in);
//         int n=sc.nextInt();
//         int[] arr=new int[n];
//         for(int i=0;i<n;i++)
//         {
//             arr[i]=sc.nextInt();
//         }    
//         int d=sc.nextInt();
//         sc.close();
//         d=d%n;
//         for(int i=1;i<=d;i++)
//         {
//             int temp=arr[0];
//             for(int j=0;j<n-1;j++)
//             {
//                 arr[j]=arr[j+1];
//             }
//             arr[n-1]=temp;
//         }
//         System.out.print(Arrays.toString(arr));
//     }
// }



// import java.util.*;
// public class BatchSeparationFeb27 
// {
//     public static void main(String[] args)
//     {
//         Scanner sc=new Scanner(System.in);
//         int n=sc.nextInt();
//         int[] arr=new int[n];
//         for(int i=0;i<n;i++)
//         {
//             arr[i]=sc.nextInt();
//         }
//         int d=sc.nextInt();
//         sc.close();
//         d=d%n;
//         //left rotation of an array
//         for(int i=1;i<=d;i++)
//         {
//             int temp=arr[0];
//             for(int j=0;j<n-1;j++)
//             {
//                 arr[j]=arr[j+1];
//             }

//             arr[n-1]=temp;
//         }
//         for(int k=0;k<n;k++)
//         {
//             System.out.print(arr[k]+" ");
//         }
//     }    
// }

// import java.util.*;
// class Main{
//     public static void main(String[] args) {
//         Scanner in = new Scanner(System.in);
//         int s=in.nextInt();
//         int[] arr = new int[s];
//         for(int i=0;i<s;i++){
//             arr[i]=in.nextInt();
//         }
//         int d=in.nextInt();
//         d=d%s;
//         for(int i=1;i<=d;i++){
//             int temp=arr[0];
//             for(int j=0;j<s-1;j++){
//                 arr[j]=arr[j+1];
//             }
//             arr[s-1]=temp;
//         }
//         for(int k=0;k<s;k++){
//             System.out.print(arr[k]+" ");

//         }
//     }
// }

// import java.util.*;
// class ArraysRotataion{
//     public static void main(String[] args) {
//         Scanner in = new Scanner(System.in);
//         int s=in.nextInt();
//         int []arr= new int[s];
//         for(int i=0;i<s;i++){
//             arr[i]=in.nextInt();
//         }
//         int d=in.nextInt();
//         d=d%s;
//         for(int i=1;i<=d;i++){
//             int temp=arr[0];
//             for(int j=0;j<s-1;j++){
//                 arr[j]=arr[j+1];
//             }
//             arr[s-1]=temp;
//         }
//         for(int k=0;k<s;k++){
//             System.out.print(arr[k]+" ");
//         }
//     }
// }