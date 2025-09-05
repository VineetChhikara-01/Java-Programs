import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.FileInputStream;
import java.io.FileOutputStream;

class DataStreams {
    public static void main(String[] args) {
        try {
            DataOutputStream dos = new DataOutputStream(new FileOutputStream("/Users/vineet/visual/Java Programs/Java/src/dataStreamsEx.txt"));
            System.out.println("Writing Int");
            dos.writeInt(100);
            System.out.println("Writing Double");
            dos.writeDouble(100.5);
            System.out.println("Writing UTF");
            dos.writeUTF("Hello, World!");
            System.out.println("Writing bool");
            dos.writeBoolean(false);
            System.out.println("Writing char");
            dos.writeChar('B');
            dos.close();
            System.out.println("---------------------");
            DataInputStream dis = new DataInputStream(new FileInputStream("/Users/vineet/visual/Java Programs/Java/src/dataStreamsEx.txt"));
            System.out.println("Reading INT");
            int num = dis.readInt();
            System.out.println(num);
            System.out.println("Reading Double");
            double d = dis.readDouble();
            System.out.println(d);
            System.out.println("Reading String");
            String str = dis.readUTF();
            System.out.println(str);
            System.out.println("Reading Bool");
            boolean b = dis.readBoolean();
            System.out.println(b);
            System.out.println("Reading Char");
            char c = dis.readChar();
            System.out.println(c);
            dis.close();
            System.out.println("---------------------");
            
        } catch(IOException e){
            System.out.println("Exception:"+e.getMessage());
        } catch(Exception e){
            System.out.println("Exception:"+e.getMessage());
        }
    }
}