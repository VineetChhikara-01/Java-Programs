import java.awt.*;
import java.awt.event.*;

public class JavaAWT3 extends Frame{
    JavaAWT3(){
        // setSize(500,500);
        setBounds(100,100,500,500);
        setVisible(true);
        setLayout(new GridLayout(3,3,10,10));

        Label lb = new Label("Label");
        // lb.setBounds(0,0,50,50);
        lb.setBackground(Color.red);
        lb.setSize(10,10);
        add(lb);

        Choice ch = new Choice();
        ch.add("Name");
        ch.add("UserName");
        ch.add("hello");
        ch.setSize(20,20);
        // ch.setBounds(00,0,70,70);
        ch.setBackground(Color.yellow);
        add(ch);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e){
                System.exit(0);
            }
        });
    }
    public static void main(String[] args) {
        new JavaAWT3();
    }
}
