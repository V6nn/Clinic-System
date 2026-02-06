import java.awt.*;
import javax.swing.*;

public class LoginGUI {

    JFrame frame;
    JTextField txtUser;
    JPasswordField txtPass;

    public LoginGUI(){

        frame = new JFrame("Clinic Login");
        frame.setSize(500,350);
        frame.setLocationRelativeTo(null);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel(null);
        panel.setBackground(new Color(230,240,255));
        panel.setBounds(0,0,500,350);

        JLabel title = new JLabel("Clinic System Login");
        title.setFont(new Font("Arial",Font.BOLD,20));
        title.setBounds(140,20,300,30);

        panel.add(title);

        panel.add(new JLabel("Username")).setBounds(80,90,100,25);
        txtUser = new JTextField();
        txtUser.setBounds(180,90,200,25);
        panel.add(txtUser);

        panel.add(new JLabel("Password")).setBounds(80,130,100,25);
        txtPass = new JPasswordField();
        txtPass.setBounds(180,130,200,25);
        panel.add(txtPass);

        JButton login = new JButton("Login");
        login.setBounds(100,200,120,35);

        JButton register = new JButton("Register");
        register.setBounds(260,200,120,35);

        panel.add(login);
        panel.add(register);

        frame.add(panel);

        // LOGIN BUTTON
        login.addActionListener(e->{
            String user = txtUser.getText();
            String pass = new String(txtPass.getPassword());

            if(UserDatabase.login(user,pass)){
                frame.dispose();
                new Dashboard(user);
            }else{
                JOptionPane.showMessageDialog(frame,"Invalid Login");
            }
        });

        // REGISTER BUTTON
        register.addActionListener(e->{
            frame.dispose();
            new RegisterGUI();
        });

        frame.setVisible(true);
    }

    public static void main(String[] args){
        new LoginGUI();
    }
}
