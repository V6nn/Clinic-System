import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class Dashboard extends JFrame {

    JTextField name,age,gender,contact;
    JTable table;
    DefaultTableModel model;
    int id=1;

    public Dashboard(String user){

        setTitle("Clinic System");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setLayout(new BorderLayout());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // TOP BAR
        JPanel top=new JPanel(new BorderLayout());
        top.setBackground(new Color(33,150,243));
        JLabel title=new JLabel("Clinic Patient Information System");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial",Font.BOLD,20));
        JLabel logged=new JLabel("Welcome "+user);
        logged.setForeground(Color.WHITE);
        top.add(title,BorderLayout.WEST);
        top.add(logged,BorderLayout.EAST);
        add(top,BorderLayout.NORTH);

        // FORM
        JPanel form=new JPanel(new GridLayout(8,1));
        name=new JTextField();
        age=new JTextField();
        gender=new JTextField();
        contact=new JTextField();

        form.add(new JLabel("Name")); form.add(name);
        form.add(new JLabel("Age")); form.add(age);
        form.add(new JLabel("Gender")); form.add(gender);
        form.add(new JLabel("Contact")); form.add(contact);

        // BUTTONS
        JButton add=new JButton("Add");
        JButton update=new JButton("Update");
        JButton delete=new JButton("Delete");
        JButton clear=new JButton("Clear");
        JButton logout=new JButton("Logout");

        JPanel buttons=new JPanel(new GridLayout(1,5));
        buttons.add(add);
        buttons.add(update);
        buttons.add(delete);
        buttons.add(clear);
        buttons.add(logout);

        JPanel left=new JPanel(new BorderLayout());
        left.add(form,BorderLayout.CENTER);
        left.add(buttons,BorderLayout.SOUTH);

        add(left,BorderLayout.WEST);

        // TABLE
        model=new DefaultTableModel(new String[]{"ID","Name","Age","Gender","Contact"},0);
        table=new JTable(model);
        add(new JScrollPane(table),BorderLayout.CENTER);

        // ADD
        add.addActionListener(e->{
            model.addRow(new Object[]{id++,name.getText(),age.getText(),gender.getText(),contact.getText()});
        });

        // UPDATE
        update.addActionListener(e->{
            int r=table.getSelectedRow();
            if(r!=-1){
                model.setValueAt(name.getText(),r,1);
                model.setValueAt(age.getText(),r,2);
                model.setValueAt(gender.getText(),r,3);
                model.setValueAt(contact.getText(),r,4);
            }
        });

        // DELETE
        delete.addActionListener(e->{
            int r=table.getSelectedRow();
            if(r!=-1) model.removeRow(r);
        });

        // CLEAR
        clear.addActionListener(e->{
            name.setText("");
            age.setText("");
            gender.setText("");
            contact.setText("");
        });

        // LOGOUT
        logout.addActionListener(e->{
            dispose();
            new LoginGUI();
        });

        // CLICK TABLE LOAD DATA
        table.getSelectionModel().addListSelectionListener(e->{
            int r=table.getSelectedRow();
            if(r!=-1){
                name.setText(model.getValueAt(r,1).toString());
                age.setText(model.getValueAt(r,2).toString());
                gender.setText(model.getValueAt(r,3).toString());
                contact.setText(model.getValueAt(r,4).toString());
            }
        });

        setVisible(true);
    }
}
