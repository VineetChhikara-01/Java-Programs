
// import java.util.*;

public class patterns{
    public static void main(String[] args){
        // for(int i=0;i<4;i++){
        //     for(int j=0;j<10;j++){
        //         System.out.print("*");
        //     }
        //     System.out.println();
        // }

        // int n=5,m=5;
        // for(int i=1;i<=n;i++){
        //     for(int j=1; j<=m ; j++){
        //         if(j==1 || j==m || i==1 || i==n){
        //             System.out.print(" * ");
        //         }
        //         else{
        //                 System.out.print("   ");
        //             }
        //     }
        //     System.out.println();
        // }
        
        //half upper pyramid
        // int n=11;
        // int x=1;
        // for(int i=1; i<=n; i++){
        //     for(int j=1;j<=i;j++){

        //         System.out.print(x+"  ");
        //         x++;
        //     }
        //     System.out.println();
        // }

        int n=5;
        for(int i=1; i<=n; i++){
            for(int j=1; j<=i; j++){
                if((i+j)%2==0){
                    System.out.print(" 1 ");
                }
                else{
                    System.out.print(" 0 ");
                }
            }
            System.out.println();
        }

        //half lower pyramid
        // int n=4;
        // //outer loop
        // for(int i=1; i<=n; i++){
        //     //inner for soace
        //     for(int j=1; j<=n-i; j++){
        //         System.out.print(" ");
        //     }
        //     //inner for stars
        //     for(int j=1; j<=i; j++){
        //         System.out.print("*");
        //     }
        //     System.out.println();
        // }               
    }
}