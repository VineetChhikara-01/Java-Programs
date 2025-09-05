// package programs;
// import java.util.*;

// public class loops{
//     public static void main(String[] args){
//         Scanner sc=new Scanner(System.in);
//         // int x=sc.nextInt();
//         // for(int i=0; i<=x ; i++)
//         // {
//         //     if(i%2==0){
//         //         System.out.println(i);
//         //     }
//         // }
//         // for(;;){
//         //     System.out.println("Vineet");
//         // }

//         int x;
//         System.out.println("Enter either 1 or 0:");
//         x=sc.nextInt();
//         for(int i=0;;i++){
//             if(x==0){
//             break;
//         }
//         else if(x==1){
//             break;
//         }
//         else{
//             System.out.println("Invalid Number:");
//             x=sc.nextInt();
//         }
//         }
//          do{
//             System.out.println("Enter the marks ");
//             int marks=sc.nextInt();
//             for(int i=0;;i++){
//                 if(marks<0){
//                 System.out.println("Enter marks above 0 or 0.");
//                 marks=sc.nextInt();
//             }
//             else if(marks>100){
//                 System.out.println("Enter marks out of 100:");
//                 marks=sc.nextInt();
//             }
//             else{
//                 break;
//             }
//         }
//             if(marks>=90){
//                 System.out.println("this is good");
//             }
//             else{
//                 if(marks>=60){
//                         System.out.println("This is also good.");
//                 }
//                 else{
//                     System.out.println("This is good as well");
//                 }
//             }
//             System.out.println("Enter Input either exit(0) or enter(1) :");
//             x=sc.nextInt();
//         }while(x==1);
//         System.out.println("Successfully Exited");
//         sc.close();
//     }
// }