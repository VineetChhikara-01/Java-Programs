import java.awt.*;
import java.awt.event.*;

public class JavaAwt extends Frame {
    JavaAwt(String name){
        setLayout(new BorderLayout());
        // Frame f = new Frame("AWT Example");
        Label lb=new Label(name);
        lb.setBackground(Color.blue);
        // lb.setBounds(0,250,280,50);
        add(lb,"North");
        Button btn = new Button("Button");
        btn.setBackground(Color.red);
        // btn.setBounds(0,200,100,30);
        add(btn,"West");
        Choice ch = new Choice();
        ch.add("Yes");
        ch.add("No");
        ch.add("Skip");
        // ch.setBounds(0,100,300,100);
        ch.setBackground(Color.GRAY);
        add(ch,"Center");
        Panel p = new Panel();
        p.setBackground(Color.yellow);
        // p.setBounds(0,0,300,100);
        Button btn2 = new Button("Panel Button");
        // btn2.setBounds(20,20,30,30);
        p.add(btn2);
        add(p,"South"); 
        setTitle("AWT Example");
        setSize(500,500);
        setVisible(true);

        addWindowListener(new WindowAdapter(){
        public void windowClosing(WindowEvent e){
            System.exit(0);
            }
        });
    }

    public static void main(String[] args) {
        JavaAwt ja= new JavaAwt("Label");
        System.out.println(ja);
    }
}
