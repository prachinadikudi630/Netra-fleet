import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class Homepage extends JFrame{

    Homepage(){
        final String[] participantName = new String[1];
        setBounds(100,50,1200,500);
        ImageIcon icon = new ImageIcon("C:\\Users\\preet\\Downloads\\login (1).jpeg");
        Image image = icon.getImage();
//        Image resizedImage = image.getScaledInstance(200, 200, Image.SCALE_SMOOTH);
        JLabel label = new JLabel(new ImageIcon(image));
        label.setBounds(0,1,640,480);
        getContentPane().add(label);
        JLabel name=new JLabel();
        name.setBounds(700,50,700,50);
        name.setText("Welcome To Quiz Competation");
        Font newFont = new Font("Comic sans MS", Font.ITALIC, 25);
        name.setFont(newFont);
        add(name);
//        name.setFont(Font.getFont("Monaco (Welcome)"));
        name.setForeground(Color.BLACK);
        JLabel participant =new JLabel();
        participant.setBounds(700,80,300,50);
        participant.setText("Enter Your Name");
        add(participant);
        JTextField partici=new JTextField();
        partici.setBounds(850,100,100,20);
        add(partici);
        JButton StartButton= new JButton();
        StartButton.setBounds(750,150,75,30);
        StartButton.setText("Start");
        add(StartButton);
        StartButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                participantName[0] =partici.getText();
                if( participantName[0].isEmpty()) {
                    JOptionPane.showMessageDialog(null,"Please enter the NAme");
                }
                else if(! participantName[0].isEmpty()){
                    JFrame Quiz = new JFrame();
                    Quiz.setBounds(100, 50, 1200, 500);
                    Quiz.setVisible(true);
                    Quiz.setLayout(null);
                    setVisible(false);
                    JLabel Welcome=new JLabel();
                    Welcome.setBounds(100,60,200,30);
                    String welcomeMsg="Welcome "+participantName[0];
                    Welcome.setText(welcomeMsg);
                    Quiz.add(Welcome);
                    JButton Enter =new JButton();
                    Enter.setBounds(120,120,75,30);
                    Enter.setText("Enter");
                    Quiz.add(Enter);
                    Enter.addActionListener(new ActionListener() {
                        @Override
                        public void actionPerformed(ActionEvent e) {
                            JFrame Questions=new JFrame();
                            Questions.setBounds(100,50,1200,500);
                            Questions.setVisible(true);
                            Questions.setLayout(null);
                            Quiz.setVisible(false);
                        }
                    });
                }
            }
        });
        setLayout(null);
        setVisible(true);
    }
    public static void main(String[]args){
        new Homepage();
    }

}
