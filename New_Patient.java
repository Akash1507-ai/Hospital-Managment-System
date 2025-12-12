package hospital.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.util.Date;

public class New_Patient extends JFrame implements ActionListener {

    JComboBox comboBox;

    JTextField textFieldNumber, textFieldName,textFieldDisease, textFieldDeposite;
    JRadioButton r1, r2;
    Choice c1;
    JLabel date;
    JButton b1,b2;





    New_Patient() {

        JPanel panel = new JPanel();
        panel.setBounds(5,5,840,540);
        panel.setBackground(new Color(90,156,163));
        panel.setLayout(null);
        panel.setForeground(Color.WHITE);
        add(panel);

        JLabel labelName  = new JLabel("NEW PATIENT FORM");
        labelName.setBounds(118,11,260,53);
        labelName.setFont(new Font("Tahoma", Font.PLAIN,16));
        labelName.setForeground(Color.BLACK);
        panel.add(labelName);

        JLabel labelID  = new JLabel("ID:");
        labelID.setBounds(35,80,200,14);
        labelID.setFont(new Font("Tahoma", Font.PLAIN,16));
        labelID.setForeground(Color.white);
        panel.add(labelID);



        comboBox = new JComboBox(new String[]{"Aadhar Card","Voter ID","Driving License"});
        comboBox.setBounds(150,76,150,25);
        comboBox.setBackground(new Color(3,45,48));
        comboBox.setForeground(Color.white);
        comboBox.setFont(new Font("Tahoma", Font.PLAIN,16));
        panel.add(comboBox);


        JLabel labelNumber  = new JLabel("NUMBER :");
        labelNumber.setBounds(35,123,200,14);
        labelNumber.setFont(new Font("Tahoma", Font.PLAIN,16));
        labelNumber.setForeground(Color.white);
        panel.add(labelNumber);

        textFieldNumber = new JTextField();
        textFieldNumber.setBounds(150,116,150,25);
        panel.add(textFieldNumber);

        JLabel labelName1  = new JLabel("Name :");
        labelName1.setBounds(35,157,200,25);
        labelName1.setFont(new Font("Tahoma", Font.PLAIN,16));
        labelName1.setForeground(Color.white);
        panel.add(labelName1);

        textFieldName = new JTextField();
        textFieldName.setBounds(150,156,150,25);
        panel.add(textFieldName);

        JLabel labelGender  = new JLabel("Gender :");
        labelGender.setBounds(35,199,200,25);
        labelGender.setFont(new Font("Tahoma", Font.PLAIN,16));
        labelGender.setForeground(Color.white);
        panel.add(labelGender);

        r1 = new JRadioButton("Male");
        r1.setBounds(151,199,80,25);
        r1.setBackground(Color.green);
        r1.setFont(new Font("Tahoma", Font.PLAIN,16));
        r1.setForeground(Color.white);
        panel.add(r1);

        r2 = new JRadioButton("Female");
        r2.setBounds(231,199,80,25);
        r2.setBackground(Color.green);
        r2.setFont(new Font("Tahoma", Font.PLAIN,16));
        r2.setForeground(Color.white);
        panel.add(r2);

        JLabel labelDisease  = new JLabel("Disease :");
        labelDisease.setBounds(35,240,200,25);
        labelDisease.setFont(new Font("Tahoma", Font.PLAIN,16));
        labelDisease.setForeground(Color.white);
        panel.add(labelDisease);

        textFieldDisease = new JTextField();
        textFieldDisease.setBounds(150,240,150,25);
        panel.add(textFieldDisease);

        JLabel labelRoom  = new JLabel("Room :");
        labelRoom.setBounds(35,280,100,25);
        labelRoom.setFont(new Font("Tahoma", Font.PLAIN,16));
        labelRoom.setForeground(Color.white);
        panel.add(labelRoom);

        c1=new Choice();
        try {
            conn c = new conn();
            ResultSet resultSet = c.statement.executeQuery("select * from Room");
            while (resultSet.next()) {
                c1.add(resultSet.getString("room_no"));
            }
        }catch(Exception e){
            e.printStackTrace();
        }
        c1.setBounds(150,274,150,35);
        c1.setFont(new Font("Tahoma", Font.PLAIN,16));
        c1.setForeground(Color.white);
        c1.setBackground(Color.green);
        panel.add(c1);


        JLabel labelDate  = new JLabel("Time :");
        labelDate.setBounds(35,320,200,25);
        labelDate.setFont(new Font("Tahoma", Font.PLAIN,16));
        labelDate.setForeground(Color.white);
        panel.add(labelDate);

        Date date1 = new Date();
         date = new JLabel(""+date1);
         date.setBounds(150,320,250,25);
         date .setFont(new Font("Tahoma", Font.PLAIN,16));
         date .setForeground(Color.white);
         panel.add(date);

        JLabel labelDeposite  = new JLabel("Deposite :");
        labelDeposite.setBounds(35,360,200,25);
        labelDeposite.setFont(new Font("Tahoma", Font.PLAIN,16));
        labelDeposite.setForeground(Color.white);
        panel.add(labelDeposite);

        textFieldDeposite = new JTextField();
        textFieldDeposite.setBounds(150,360,150,25);
        panel.add(textFieldDeposite);

        b1 = new JButton("ADD");
        b1.setBounds(50,430,120,25);
        b1.setFont(new Font("Tahoma", Font.PLAIN,16));
        b1.setForeground(Color.white);
        b1.setBackground(Color.black);
        b1.addActionListener(this);
        panel.add(b1);

        b2 = new JButton("Back");
        b2.setBounds(200,430,120,25);
        b2.setFont(new Font("Tahoma", Font.PLAIN,16));
        b2.setForeground(Color.white);
        b2.setBackground(Color.black);
        b2.addActionListener(this);
        panel.add(b2);










        setSize(850,550);
        setLayout(null);
        setLocation(300,250);
        setVisible(true);


    }



    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==b1){
            conn c=new conn();
            String radioBTN = null;
            if(r1.isSelected()){
                radioBTN="Male";

            }else if(r2.isSelected()){
                radioBTN="Female";
            }
            String s1 =(String) comboBox.getSelectedItem();
            String s2 =(String) textFieldNumber.getText();
            String s3 =(String) textFieldName.getText();
            String s4 = radioBTN;
            String s5 = textFieldDisease.getText();
            String s6 = c1.getSelectedItem();
            String s7 =date.getText();
            String s8 = textFieldDeposite.getText();

            try {
                String q = "insert into Patient_Info values('"+s1+"','"+s2+"','"+s3+"','"+s4+"','"+s5+"','"+s6+"','"+s7+"','"+s8+"')";
                String q1 = "update room set Avaliablity = 'Occupied' where room_no ="+s6;
                c.statement.executeUpdate(q);
                c.statement.executeUpdate(q1);
                JOptionPane.showMessageDialog(null, "Patient Added Successfully");
                setVisible(false);

            }catch(Exception E) {
                E.printStackTrace();
            }



        }else {
            setVisible(false);
        }


    }
    public static void main(String[] args) {
        new New_Patient();
    }
}
