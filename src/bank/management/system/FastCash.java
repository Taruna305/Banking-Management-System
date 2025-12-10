package bank.management.system;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.util.Date;
public class FastCash extends JFrame implements ActionListener{
    JButton fc1,fc2,fc3,fc4,fc5,fc6,back;
    String pinnumber;
    FastCash(String pinnumber){
        this.pinnumber=pinnumber;
        setLayout(null);
        
        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));
        Image i2=i1.getImage().getScaledInstance(900,900,Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel image=new JLabel(i3);
        image.setBounds(0,0,900,900);
        add(image);
        
        JLabel text=new JLabel("Select Withdrawl Amount");
        text.setBounds(210,300,700,35);
        text.setForeground(Color.WHITE);
        text.setFont(new Font("System",Font.BOLD,16));
        image.add(text);
        
        fc1=new JButton("Rs 100");
        fc1.setBounds(170,415,150,30);
        fc1.addActionListener(this);
        image.add(fc1);
        
        fc2=new JButton("Rs 500");
        fc2.setBounds(355,415,150,30);
        fc2.addActionListener(this);
        image.add(fc2);
        
        fc3=new JButton("Rs 1000");
        fc3.setBounds(170,450,150,30);
        fc3.addActionListener(this);
        image.add(fc3);
        
        fc4=new JButton("Rs 2000");
        fc4.setBounds(355,450,150,30);
        fc4.addActionListener(this);
        image.add(fc4);
        
        fc5=new JButton("Rs 5000");
        fc5.setBounds(170,485,150,30);
        fc5.addActionListener(this);
        image.add(fc5);
        
        fc6=new JButton("Rs 10000");
        fc6.setBounds(355,485,150,30);
        fc6.addActionListener(this);
        image.add(fc6);
        
        back=new JButton("Back");
        back.setBounds(265,520,150,30);
        back.addActionListener(this);
        image.add(back);
        
        setSize(900,900);
        setLocation(300,0);
        setUndecorated(true);
        setVisible(true);
    }
    public void actionPerformed(ActionEvent ae){
        if(ae.getSource()==back){
            setVisible(false);
            new Transaction(pinnumber).setVisible(true);
        }else {
            String amount=((JButton)ae.getSource()).getText().substring(3);
            Conn c=new Conn();
            try{
                ResultSet rs=c.s.executeQuery("SELECT *FROM Bank WHERE Pin='"+pinnumber+"'");
                int balance=0;
                while(rs.next()){
                    if(rs.getString("type").equals("Deposit")){
                        balance += Integer.parseInt(rs.getString("amount"));
                    }else{
                        balance -= Integer.parseInt(rs.getString("amount"));
                    }
                }
                if(ae.getSource() != back && balance < Integer.parseInt(amount)){
                    JOptionPane.showMessageDialog(null,"Insufficient Balance");
                    return;
                }
                Date date=new Date();
                String query="insert into Bank values('"+pinnumber+"','"+date+"','Withdrawl','"+amount+"')";
                c.s.executeUpdate(query);
                JOptionPane.showMessageDialog(null,"Rs" + amount + "debited successfully");
                
                setVisible(false);
                new Transaction(pinnumber).setVisible(true);
            }catch(Exception e){
                System.out.println(e);
            }
        }
    }
    public static void main(String args[]) {
        new FastCash("");
    }
}
