import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.io.FileOutputStream;
import java.io.FileInputStream;
import java.io.IOException;

class Example implements Serializable {
    int age;
    String Name;

    Example(String name, int age) {
        this.Name = name;
        this.age = age;
        System.out.println("Name:" + name + "\tAge:" + age);
    }
}

public class ObjectStream implements Serializable {
    public static void main(String[] args) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("/Users/vineet/visual/Java Programs/Java/src/ObjectStreamEx.txt"))) {
            System.out.println("written start");
            oos.writeObject(new Example("Vineet", 22));
            System.out.println("written");
            oos.flush();
            oos.close();
        } catch (IOException e) {
            e.printStackTrace();
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("/Users/vineet/visual/Java Programs/Java/src/ObjectStreamEx.txt"))) {
            System.out.println("reading start");
            Example obj = (Example) ois.readObject();
            System.out.println(obj);
            System.out.println(obj.Name);
            System.out.println("read");
        } catch (IOException e) {
            e.printStackTrace();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            System.out.println("End");
        }
    }
}