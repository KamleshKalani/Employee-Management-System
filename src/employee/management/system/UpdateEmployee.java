package employee.management.system;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

import javax.swing.*;
import javax.swing.JLabel;
import javax.swing.JTextField;

import com.toedter.calendar.JDateChooser;

public class UpdateEmployee extends JFrame implements ActionListener{

    JTextField tfname ,taddress , tphone , tcnic, temail, tsalary,tdesignation,teducation;
    
    JLabel tempid;
    
    JButton add ,back;

    String number;

    UpdateEmployee(String number){

        this.number =number;

        // Heading
        getContentPane().setBackground(new Color(163,255,188));
        JLabel heading = new JLabel("Update Employee Details");
        heading.setBounds(300, 25,500,50);
        heading.setFont(new Font("Serif",Font.BOLD,20));
        add(heading);

        // Name
        JLabel name = new JLabel("Name");
        name.setBounds(40,120,150,30);
        name.setFont(new Font("SAN_SARIF",Font.BOLD,16));
        add(name);

        JLabel tname = new JLabel();
        tname.setBounds(180,120,150,25);
        tname.setBackground(new Color(177,252,197));
        add(tname);

        // Father name
        JLabel fname = new JLabel("Father's Name");
        fname.setBounds(390,120,150,30);
        fname.setFont(new Font("SAN_SARIF",Font.BOLD,16));
        add(fname);

        tfname = new JTextField();
        tfname.setBounds(580,120,150,25);
        tfname.setBackground(new Color(177,252,197));
        add(tfname);

        // Date Of Birth
        JLabel dob = new JLabel("Date Of Birth");
        dob.setBounds(40,160,150,30);
        dob.setFont(new Font("SAN_SARIF",Font.BOLD,16));
        add(dob);

        JLabel tdob =new JLabel();
        tdob.setBounds(180, 160, 150, 25);
        // tdob.setFont(new Font("Tahoma",Font.BOLD,20));
        tdob.setBackground(new Color(177,252,197));


        add(tdob);

        // Salary
        JLabel salary = new JLabel("Salary");
        salary.setBounds(390,160,150,30);
        salary.setFont(new Font("SAN_SARIF",Font.BOLD,16));
        add(salary);

        tsalary = new JTextField();
        tsalary.setBounds(580,160,150,25);
        tsalary.setBackground(new Color(177,252,197));
        add(tsalary);
        
        // Address
        JLabel address = new JLabel("Address");
        address.setBounds(40,200,150,30);
        address.setFont(new Font("SAN_SARIF",Font.BOLD,16));
        add(address);

        taddress = new JTextField();
        taddress.setBounds(180,200,150,25);
        taddress.setBackground(new Color(177,252,197));
        add(taddress);

        // Phone Number
        JLabel phone = new JLabel("Phone Number");
        phone.setBounds(390,200,150,30);
        phone.setFont(new Font("SAN_SARIF",Font.BOLD,16));
        add(phone);

        tphone = new JTextField();
        tphone.setBounds(580,200,150,25);
        tphone.setBackground(new Color(177,252,197));
        add(tphone);

        // Email
        JLabel email = new JLabel("Email");
        email.setBounds(40,240,150,30);
        email.setFont(new Font("SAN_SARIF",Font.BOLD,16));
        add(email);

        temail = new JTextField();
        temail.setBounds(180,240,150,25);
        temail.setBackground(new Color(177,252,197));
        add(temail);
        
        // Education 
        JLabel education = new JLabel("Highest Education");
        education.setBounds(390,240,150,30);
        education.setFont(new Font("SAN_SARIF",Font.BOLD,16));
        add(education);

        teducation = new JTextField();
        teducation.setBounds(580,240,150,25);
        teducation.setBackground(new Color(177,252,197));
        add(teducation);

        // Designation

        JLabel designation = new JLabel("Designation");
        designation.setBounds(40,280,150,30);
        designation.setFont(new Font("SAN_SARIF",Font.BOLD,16));
        add(designation);

        tdesignation = new JTextField();
        tdesignation.setBounds(180,280,150,25);
        tdesignation.setBackground(new Color(177,252,197));
        add(tdesignation);

        // CNIC 
        JLabel cnic = new JLabel("CNIC Number");
        cnic.setBounds(390,280,150,30);
        cnic.setFont(new Font("SAN_SARIF",Font.BOLD,16));
        add(cnic);

        JLabel tcnic = new JLabel();
        tcnic.setBounds(580,280,150,25);
        tcnic.setBackground(new Color(177,252,197));
        add(tcnic);

        // Employee ID

        JLabel empid = new JLabel("Employee ID");
        empid.setBounds(40,320,150,30);
        empid.setFont(new Font("SAN_SARIF",Font.BOLD,16));
        add(empid);

        tempid = new JLabel();
        tempid.setBounds(180,320,150,25);
        tempid.setFont(new Font("SANIS_SARIF",Font.BOLD,16));
        tempid.setForeground(Color.RED);
        add(tempid);

        //  Factch Data
        try {
            conn c =new conn();
            String query = "Select * from employee where empId ='"+number+"'";
            ResultSet resultSet = c.statement.executeQuery(query);
            while (resultSet.next()) {
                tname.setText(resultSet.getString("name"));
                tfname.setText(resultSet.getString("fname"));
                tdob.setText(resultSet.getString("dob"));
                taddress.setText(resultSet.getString("address"));
                tsalary.setText(resultSet.getString("salary"));
                tphone.setText(resultSet.getString("phone"));
                temail.setText(resultSet.getString("email"));
                teducation.setText(resultSet.getString("education"));
                tcnic.setText(resultSet.getString("cnic"));
                tempid.setText(resultSet.getString("empId"));
                tdesignation.setText(resultSet.getString("designation"));

            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Buttons
        add = new JButton("UPDATE");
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
            String fname = tfname.getText();
            String salary = tsalary.getText();
            String address = taddress.getText();
            String phone = tphone.getText();
            String email = temail.getText();
            String education = teducation.getText();
            String designation = tdesignation.getText();

            try {
                conn c = new conn();
                String query = "update employee set fname = '"+fname+"',salary='"+salary+"' , address = '"+address+"',phone ='"+phone+"',email='"+email+"',education ='"+education+"',designation='"+designation+"' where empId ='"+number+"'";
                c.statement.executeUpdate(query);
                JOptionPane.showMessageDialog(null, "Details Updated Successfullt");
                setVisible(false);
                new Main_class();
            } catch (Exception E) {
                E.printStackTrace();
            }
        }else{
            setVisible(false);
            new View_Employee();
        }
    }
    public static void main(String[] args) {
        new UpdateEmployee("");
    }

}
