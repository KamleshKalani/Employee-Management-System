package employee.management.system;

import javax.swing.JFrame;

import com.toedter.calendar.JDateChooser;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

import javax.swing.*;

public class AddEmployee extends JFrame implements ActionListener{
    Random ran  = new Random();
    int number = ran.nextInt(999999);
    JTextField tname , tfname ,taddress , tphone , tcnic, temail, tsalary,tdesignation;
    JLabel tempid;
    JDateChooser tdob;
    JComboBox Boxeducation;
    JButton add ,back;
    AddEmployee(){
        // Heading
        getContentPane().setBackground(new Color(163,255,188));
        JLabel heading = new JLabel("Add Employee Details");
        heading.setBounds(300, 25,500,50);
        heading.setFont(new Font("Serif",Font.BOLD,20));
        add(heading);

        // Name
        JLabel name = new JLabel("Name");
        name.setBounds(40,120,150,25);
        name.setFont(new Font("SAN_SARIF",Font.BOLD,16));
        add(name);

        tname = new JTextField();
        tname.setBounds(180,120,150,25);
        tname.setBackground(new Color(177,252,197));
        add(tname);

        // Father name
        JLabel fname = new JLabel("Father's Name");
        fname.setBounds(390,120,150,25);
        fname.setFont(new Font("SAN_SARIF",Font.BOLD,16));
        add(fname);

        tfname = new JTextField();
        tfname.setBounds(580,120,150,25);
        tfname.setBackground(new Color(177,252,197));
        add(tfname);

        // Date Of Birth
        JLabel dob = new JLabel("Date Of Birth");
        dob.setBounds(40,160,150,25);
        dob.setFont(new Font("SAN_SARIF",Font.BOLD,16));
        add(dob);

        tdob =new JDateChooser();
        tdob.setBounds(180, 160, 150, 25);
        tdob.setBackground(new Color(177,252,197));
        add(tdob);

        // Salary
        JLabel salary = new JLabel("Salary");
        salary.setBounds(390,160,150,25);
        salary.setFont(new Font("SAN_SARIF",Font.BOLD,16));
        add(salary);

        tsalary = new JTextField();
        tsalary.setBounds(580,160,150,25);
        tsalary.setBackground(new Color(177,252,197));
        add(tsalary);
        
        // Address
        JLabel address = new JLabel("Address");
        address.setBounds(40,200,150,25);
        address.setFont(new Font("SAN_SARIF",Font.BOLD,16));
        add(address);

        taddress = new JTextField();
        taddress.setBounds(180,200,150,25);
        taddress.setBackground(new Color(177,252,197));
        add(taddress);

        // Phone Number
        JLabel phone = new JLabel("Phone Number");
        phone.setBounds(390,200,150,25);
        phone.setFont(new Font("SAN_SARIF",Font.BOLD,16));
        add(phone);

        tphone = new JTextField();
        tphone.setBounds(580,200,150,25);
        tphone.setBackground(new Color(177,252,197));
        add(tphone);

        // Email
        JLabel email = new JLabel("Email");
        email.setBounds(40,240,150,25);
        email.setFont(new Font("SAN_SARIF",Font.BOLD,16));
        add(email);

        temail = new JTextField();
        temail.setBounds(180,240,150,25);
        temail.setBackground(new Color(177,252,197));
        add(temail);
        
        // Education 
        JLabel education = new JLabel("Highest Education");
        education.setBounds(390,240,150,25);
        education.setFont(new Font("SAN_SARIF",Font.BOLD,16));
        add(education);

        String items[]={"BBA","B.Tech","BCA","BA","BSC","B.COM","MBA","MBA","MCA","MA","MTech","MSC","PHD"};
        Boxeducation = new JComboBox(items);
        Boxeducation.setBackground(new Color(177,252,197));
        Boxeducation.setBounds(580,240,150,25);
        add(Boxeducation);

        // Designation

        JLabel designation = new JLabel("Designation");
        designation.setBounds(40,280,150,25);
        designation.setFont(new Font("SAN_SARIF",Font.BOLD,16));
        add(designation);

        tdesignation = new JTextField();
        tdesignation.setBounds(180,280,150,25);
        tdesignation.setBackground(new Color(177,252,197));
        add(tdesignation);

        // CNIC 
        JLabel cnic = new JLabel("CNIC Number");
        cnic.setBounds(390,280,150,25);
        cnic.setFont(new Font("SAN_SARIF",Font.BOLD,16));
        add(cnic);

        tcnic = new JTextField();
        tcnic.setBounds(580,280,150,25);
        tcnic.setBackground(new Color(177,252,197));
        add(tcnic);

        // Employee ID

        JLabel empid = new JLabel("Employee ID");
        empid.setBounds(40,320,150,25);
        empid.setFont(new Font("SAN_SARIF",Font.BOLD,16));
        add(empid);

        tempid = new JLabel(""+number);
        tempid.setBounds(180,320,150,25);
        tempid.setFont(new Font("SANIS_SARIF",Font.BOLD,16));
        tempid.setForeground(Color.RED);
        add(tempid);

        // Buttons
        add = new JButton("ADD");
        add.setBounds(400,420,130,35);
        add.setBackground(Color.BLACK);
        add.setForeground(Color.WHITE);
        add.addActionListener(this);
        add(add);

        back = new JButton("BACK");
        back.setBounds(220,420,130,35);
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.addActionListener(this);
        add(back);

        // Frame 
        setSize(800, 550);
        setLayout(null);
        setLocation(250,50);
        setVisible(true);
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==add){
            String name = tname.getText();
            String fname = tfname.getText();
            String dob =((JTextField) tdob.getDateEditor().getUiComponent()).getText();
            String salary = tsalary.getText();
            String address = taddress.getText();
            String phone = tphone.getText();
            String email = temail.getText();
            String cnic = tcnic.getText();
            String education = (String) Boxeducation.getSelectedItem();
            String designation = tdesignation.getText();
            String empID = tempid.getText();

            try {
                conn c = new conn();
                String query = "insert into employee values ('"+name+"','"+fname+"','"+dob+"','"+salary+"','"+address+"','"+phone+"','"+email+"','"+education+"','"+designation+"','"+cnic+"','"+empID+"')";
                c.statement.executeUpdate(query);
                JOptionPane.showMessageDialog(null, "Details Added Successfully");
                setVisible(false);
                new Main_class();

            } catch (Exception E) {
                E.printStackTrace();
            }

        } else{
            setVisible(false);
            new Main_class();
        }
        
    }
    public static void main(String[] args) {
        new AddEmployee();
    }
}
