import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

class BufferReaderWriter{
    public static void main(String[] args) {
        try{
            BufferedReader bis = new BufferedReader(new FileReader("/Users/vineet/visual/Java Programs/Java/src/bufferReaderWriterEx.txt"));
            String line;
            System.out.println("Reading");
            while((line = bis.readLine())!= null){
                System.out.println(line);
            }
            System.out.println("Reading Ended");
            bis.close();
            System.out.println("----------------------------------------");

            System.out.println("Writing");
            BufferedWriter bw = new BufferedWriter(new FileWriter("/Users/vineet/visual/Java Programs/Java/src/bufferReaderWriterEx.txt"));
            String data = "Line 1\nLine 2\nLine 3\nLine 4\nline 5\nLine 6";
            bw.write(data);
            System.out.println("Writing Completed");
            bw.close();
            
            System.out.println("----------------------------------------");
            System.out.println("Reading Again");
            BufferedReader bis2 = new BufferedReader(new FileReader("/Users/vineet/visual/Java Programs/Java/src/bufferReaderWriterEx.txt"));
            String line2;
            while((line2 = bis2.readLine())!= null){
                System.out.println(line2);
            }
            System.out.println("Reading Finished");
            System.out.println("----------------------------------------");
            
            bis2.close();

        } catch(IOException e){
            System.out.println("Exception :"+e.getMessage());
            e.printStackTrace();
        } finally {
            System.out.println("The End");
        }
    }
}