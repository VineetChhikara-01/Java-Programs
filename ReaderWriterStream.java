import java.io.IOException;
import java.io.FileReader;
import java.io.FileWriter;

public class ReaderWriterStream {
    public static void main(String[] args) {
        try{
            FileWriter fw = new FileWriter("/Users/vineet/visual/Java Programs/Java/src/ReaderWriterStreamEx.txt");
            String str = "This is an Example of the Reader and Writer Stream\n\"Hello World\"\nlast Line";
            fw.write(str);
            System.out.println("Writing Successful");
            fw.close();
            System.out.println("----------------------------------------");
            System.out.println("Reading the file content:");
            FileReader fr = new FileReader("/Users/vineet/visual/Java Programs/Java/src/ReaderWriterStreamEx.txt");
            int data;
            while((data = fr.read() ) !=-1){
                System.out.println((char)data+"\t"+data);
            }
            System.out.println("Reading Successful");
            
            fr.close();
        } catch(IOException e){
            System.out.println("Exception : "+ e.getMessage());
            e.printStackTrace();
        } finally{
            System.out.println("The End");
        }
    }
}
