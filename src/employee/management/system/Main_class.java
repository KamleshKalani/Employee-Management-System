package employee.management.system;

import java.awt.Button;
import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.*;

public class Main_class extends JFrame {
    Main_class(){
        // Image
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/home.jpg"));
        Image i2 = i1.getImage().getScaledInstance(950, 500, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel img = new JLabel(i3);
        img.setBounds(0, 0, 950, 500);
        add(img);

        // 
        JLabel heading = new JLabel("Employee Management System");
        heading.setBounds(300,120,400,40);
        heading.setFont(new Font("Raleway",Font.BOLD,20));
        img.add(heading);

        // Buttons
        JButton add =new JButton("Add Employee");
        add.setBounds(265,205, 140,40);
        add.setForeground(Color.WHITE);
        add.setBackground(Color.BLACK);
        add.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new AddEmployee();
                setVisible(false);
            }
        });
        img.add(add);

        JButton view =new JButton("View Employee");
        view.setBounds(480,205, 140,40);
        view.setForeground(Color.WHITE);
        view.setBackground(Color.BLACK);
        view.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new View_Employee();
                setVisible(false);
            }
        });
        img.add(view);

        JButton rem =new JButton("Remove Employee");
        rem.setBounds(365,290, 150,40);
        rem.setForeground(Color.WHITE);
        rem.setBackground(Color.BLACK);
        rem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new RemoveEmployee();
                
            }
        });
        img.add(rem);

        // Frame
        setSize(950,500);
        setLocation(200,80);
        setLayout(null);
        setVisible(true);
    }
    public static void main(String[] args) {
         new Main_class();
    }
}
