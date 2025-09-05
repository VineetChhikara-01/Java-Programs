import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class BufferdInputOutputStream {
    public static void main(String[] args) {
        try{
            BufferedOutputStream bos = new BufferedOutputStream(new FileOutputStream("/Users/vineet/visual/Java Programs/Java/src/bufferInputOutputEx.txt"));
            String data = "Ram Ram\nSiya Ram";
            bos.write(data.getBytes());
            bos.flush();
            bos.close();
            System.out.println("-------------------------------");
            BufferedInputStream bis = new BufferedInputStream(new FileInputStream("/Users/vineet/visual/Java Programs/Java/src/bufferInputOutputEx.txt"));
            int dataread;
            while((dataread = bis.read())!=-1){
                System.out.println((char)dataread+"\t"+dataread);
            }
            bis.close();
        } catch(IOException e){
            System.out.println("Exception :" + e.getMessage());
        } finally{
            System.out.println("---------The End----------");
        }
    }
}
