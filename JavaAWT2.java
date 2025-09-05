import java.awt.*;
import java.awt.event.*;
import java.awt.event.ActionListener;

public class JavaAWT2 extends Frame {
    
    JavaAWT2() {

        setTitle("Java AWT");

        Label lb = new Label("Label",Label.CENTER);
        lb.setBounds(20,20,200,50);
        lb.setBackground(Color.red);
        lb.setForeground(Color.white);
        add(lb);

        Button btn = new Button("Button 1");
        btn.setBounds(20,70,100,50);
        btn.setBackground(Color.white);
        btn.setForeground(Color.red);
        add(btn);

        Panel p = new Panel();
        p.setBounds(20,120,150,150);
        p.setBackground(lb.getBackground());
        p.setForeground(lb.getForeground());

        Button pBtn = new Button("Panel Button");
        pBtn.setBackground(Color.white);
        pBtn.setForeground(Color.red);
        pBtn.setBounds(20,20,50,50);
        p.add(pBtn);
        
        add(p);

        // CheckboxGroup = new CheckboxGroup();
        Checkbox cb1 = new Checkbox("Male",false);
        Checkbox cb2 = new Checkbox("Female",true);
        Checkbox cb3 = new Checkbox("Skip",false);
        cb1.setBackground(Color.white);
        cb2.setBackground(Color.white);
        cb3.setBackground(Color.white);
        cb1.setForeground(Color.red);
        cb2.setForeground(Color.red);
        cb3.setForeground(Color.red);
        add(cb1);
        add(cb2);
        add(cb3);

        TextArea ta = new TextArea("TextArea",5,10);
        add(ta);
        Label lb2 = new Label("Name");
        add(lb2);
        TextField tf = new TextField(20);
        add(tf);

        btn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e){
                btn.setLabel("Button Clicked");
            }
        });

        setLayout(new FlowLayout(FlowLayout.CENTER,20,20));
        setBackground(Color.yellow);
        setSize(400,400);
        setVisible(true);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e){
                System.exit(0);
            }
        });
    }  
    public static void main(String[] args) {
        new JavaAWT2();
    }  
}
