import java.awt.*;
import javax.swing.*;


public class Frameworks {
  JFrame f= new JFrame();
  Frameworks(){
      JButton b1=new JButton("Center");
      JButton b2=new JButton("North");
      JButton b3= new JButton("West");
      JButton b4=new JButton("South");
      JButton b5=new JButton("East");
      f.setLayout(new BorderLayout(20,30));
      f.add(b1,BorderLayout.CENTER);
      f.add(b2,BorderLayout.NORTH);
      f.add(b3,BorderLayout.WEST);
      f.add(b4,BorderLayout.SOUTH);
      f.add(b5,BorderLayout.EAST);
      f.setVisible(true);
      f.setSize(300,300);
  }

  public static void main(String args[]){
      new Frameworks();
  }

}
