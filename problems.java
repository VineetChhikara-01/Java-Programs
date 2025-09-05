
// import java.util.*;

public class problems {
    public static void main(String[] args){

        //solid rombus
        // int n=5;
        // for(int i=1;i<=n; i++){

        //     for(int j=n; j>i ;j--){
        //         System.out.print(" ");
        //     }
        //     for(int j=1;j<=n; j++){
        //         System.out.print("#");
        //     }
        //     for(int j=1; j<i; j++){
        //         System.out.print(" ");
        //     }
        // System.out.println();
        // }

        //number pyramid
        int n=5;
        int x=1;
        for(int i=1; i<=n; i++){
            for(int j=1; j<=i; j++){
                 for(int k=j; k>=x; k--){
                    System.out.print(" ");
                    
                }

                System.out.print(x);

                
                
            }
            x++;
            System.out.println();
        }

        
    }
    
}
