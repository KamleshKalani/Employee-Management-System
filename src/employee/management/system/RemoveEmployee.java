package employee.management.system;

import javax.swing.JFrame;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.sql.ResultSet;

public class RemoveEmployee extends JFrame implements ActionListener{
    Choice choiceEMPID;
    JButton delete , back;
    RemoveEmployee(){

        JLabel label = new JLabel("Employee ID");
        label.setBounds(50,40,100,30);
        label.setFont(new Font("Tahoma",Font.BOLD,15));
        add(label);

        choiceEMPID =new Choice();
        choiceEMPID.setBounds(200,40,150,30);
        add(choiceEMPID);

        // FatCH DATA

        try {
            conn c  = new conn();
            ResultSet resultSet = c.statement.executeQuery("select * from employee");
            while (resultSet.next()) {
                choiceEMPID.add(resultSet.getString("empId"));

            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        JLabel labelName = new JLabel("Name");
        labelName.setBounds(50,80,100,30);
        labelName.setFont(new Font("Tahoma",Font.BOLD,15));
        add(labelName);

        JLabel textName  = new JLabel();
        textName.setBounds(200,80,100,30);
        add(textName);

        JLabel labelPhone = new JLabel("Phone");
        labelPhone.setBounds(50,120,100,30);
        labelPhone.setFont(new Font("Tahoma",Font.BOLD,15));
        add(labelPhone);

        JLabel textPhone  = new JLabel();
        textPhone.setBounds(200,120,100,30);
        add(textPhone);

        JLabel labelemail= new JLabel("Email");
        labelemail.setBounds(50,160,100,30);
        labelemail.setFont(new Font("Tahoma",Font.BOLD,15));
        add(labelemail);

        JLabel textEmail  = new JLabel();
        textEmail.setBounds(200,160,100,30);
        add(textEmail);

        // Fatch Data
        try {
            conn c = new conn();
            ResultSet resultSet = c.statement.executeQuery("select * from employee where empId ='"+choiceEMPID.getSelectedItem()+"'");
            while (resultSet.next()) {
                textName.setText(resultSet.getString("name"));
                textPhone.setText(resultSet.getString("phone"));
                textEmail.setText(resultSet.getString("email"));

            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        // 
        choiceEMPID.addItemListener(new ItemListener() {

            @Override
            public void itemStateChanged(ItemEvent e) {
                try {
                    
                    conn c = new conn();
                    ResultSet resultSet = c.statement.executeQuery("select * from employee where empId ='"+choiceEMPID.getSelectedItem()+"'");
                    
                    while (resultSet.next()) {
                        textName.setText(resultSet.getString("name"));
                        textPhone.setText(resultSet.getString("phone"));
                        textEmail.setText(resultSet.getString("email"));
                    }

                } catch (Exception E) {
                    E.printStackTrace();
                }
                // throw new UnsupportedOperationException("Unimplemented method 'itemStateChanged'");
            }
            
        });

        // Buttons
        delete = new JButton("DELETE");
        delete.setBounds(200, 250, 100, 30);
        delete.setBackground(Color.BLACK);
        delete.setForeground(Color.WHITE);
        delete.addActionListener(this);
        add(delete);

        back = new JButton("BACK");
        back.setBounds(80, 250, 100, 30);
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.addActionListener(this);
        add(back);

        // Image Icon
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/delete.png"));
        Image i2 =i1.getImage().getScaledInstance(160, 160, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2); 
        JLabel img = new JLabel(i3);
        img.setBounds(570,80,160,160);
        add(img);

        // Image Icon
        ImageIcon i11 = new ImageIcon(ClassLoader.getSystemResource("icons/rback.png"));
        Image i22 =i11.getImage().getScaledInstance(900, 530, Image.SCALE_DEFAULT);
        ImageIcon i33 = new ImageIcon(i22); 
        JLabel image = new JLabel(i33);
        image.setBounds(0,0,900,530);
        add(image);
        
        // Frame 
        setSize(800, 350);
        setLayout(null);
        setLocation(250,50);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource()==delete) {
            try {
                conn c  = new conn();
                String query = "delete from employee where empId='"+choiceEMPID.getSelectedItem()+"'";
                c.statement.executeUpdate(query);
                JOptionPane.showMessageDialog(null, "Employee Deleted Successfully");
                setVisible(false);
                new Main_class();
            } catch (Exception E) {
                E.printStackTrace();  // TODO: handle exception
            }
        }else{
            setVisible(false);
        }
    }
    public static void main(String[] args) {
        new RemoveEmployee();
    }
}
