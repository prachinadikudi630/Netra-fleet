import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class Login {
    Login() {
        JFrame f = new JFrame();
        String sett = "@gmail.com";
        f.getContentPane().setBackground(Color.white);
        f.setLayout(null);
        f.setVisible(true);
        f.setBounds(400, 200, 800, 300);

        JLabel l1 = new JLabel();
        l1.setBounds(200, 50, 100, 30);
        f.add(l1);
        l1.setText("Enter Email:");

        JTextField t1 = new JTextField();
        f.add(t1);
        t1.setBounds(350, 50, 200, 30);


        JLabel l2=new JLabel();
        l2.setBounds(200,100,100,30);
        f.add(l2);
        l2.setText("Enter Password");


        JPasswordField password=new JPasswordField();
        password.setBounds(350,100,200,30);
        f.add(password);
        password.getPassword();


        JButton loginButton = new JButton("Login");
        loginButton.setBounds(350, 200, 100, 30);
        f.add(loginButton);
        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String email = t1.getText();
                if (email.contains(sett)) {
                    JOptionPane.showMessageDialog(null, "Login Successful");
                } else {
                    JOptionPane.showMessageDialog(null, "Invalid Email");
                }
            }
        });

    }

    public static void main(String args[]) {
        new Login();
    }
}
