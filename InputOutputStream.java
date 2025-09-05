import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;


public class InputOutputStream {
    public static void main(String[] args) {
        try{
            System.out.println("Output");
            FileOutputStream fos = new FileOutputStream("/Users/vineet/visual/Java Programs/Java/src/inputOutputStreamEx.txt");
            String str = "Chhikara Vineet Name\tWorld Hello";
            System.out.println(str.getBytes());
            fos.write(str.getBytes());
            System.out.println("Successful Writing to File");
            FileInputStream fis = new FileInputStream("/Users/vineet/visual/Java Programs/Java/src/inputOutputStreamEx.txt");
            int data;
            while((data = fis.read())!=-1){
                System.out.print((char)data+"\t"+data+"\n");
            }
            fos.close();
            fis.close();
        } catch(IOException e){
            System.out.println("Exception Occured:"+e.getMessage());
        } finally{
            System.out.println("End of File Reading and writing");
        }
    }
}
