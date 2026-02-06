import java.awt.*;
import javax.swing.*;

public class RegisterGUI {

    JFrame frame;

    public RegisterGUI(){

        frame = new JFrame("Register");
        frame.setSize(500,400);
        frame.setLocationRelativeTo(null);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel(null);
        panel.setBackground(Color.WHITE);
        panel.setBounds(0,0,500,400);

        JTextField first = new JTextField();
        JTextField last = new JTextField();
        JPasswordField pass = new JPasswordField();
        JPasswordField confirm = new JPasswordField();

        panel.add(new JLabel("First Name")).setBounds(60,40,100,25);
        first.setBounds(180,40,220,25);
        panel.add(first);

        panel.add(new JLabel("Last Name")).setBounds(60,80,100,25);
        last.setBounds(180,80,220,25);
        panel.add(last);

        panel.add(new JLabel("Password")).setBounds(60,120,100,25);
        pass.setBounds(180,120,220,25);
        panel.add(pass);

        panel.add(new JLabel("Confirm")).setBounds(60,160,100,25);
        confirm.setBounds(180,160,220,25);
        panel.add(confirm);

        JButton create = new JButton("Create Account");
        create.setBounds(80,240,150,35);

        JButton back = new JButton("Back");
        back.setBounds(260,240,150,35);

        panel.add(create);
        panel.add(back);

        frame.add(panel);

        // CREATE ACCOUNT
        create.addActionListener(e->{

            String username = first.getText()+last.getText();
            String password = new String(pass.getPassword());

            if(!password.equals(new String(confirm.getPassword()))){
                JOptionPane.showMessageDialog(frame,"Passwords do not match");
                return;
            }

            UserDatabase.register(username,password);

            JOptionPane.showMessageDialog(frame,
                    "Account Created\nUsername: "+username);

            frame.dispose();
            new LoginGUI();
        });

        // BACK BUTTON
        back.addActionListener(e->{
            frame.dispose();
            new LoginGUI();
        });

        frame.setVisible(true);
    }
}
