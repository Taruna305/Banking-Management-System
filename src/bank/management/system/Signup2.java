package bank.management.system;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class Signup2 extends JFrame implements ActionListener{
    
    JTextField pnoTextField, aadharTextField; 
    JButton next;
    JRadioButton syes,sno,eyes,eno;
    JComboBox religion,caste,salary,job,educate;
    String formno;
    
    Signup2(String formno){
        this.formno=formno;
        setLayout(null);
        setTitle("New Account Application Form - Page2");
        
        JLabel additionalDetails = new JLabel("Page2:Additional Details");
        additionalDetails.setFont(new Font("Raleway",Font.BOLD,22));
        additionalDetails.setBounds(290,80,400,30);
        add(additionalDetails);
        
        JLabel rel = new JLabel("Religion:");
        rel.setFont(new Font("Raleway",Font.BOLD,20));
        rel.setBounds(100,140,100,30);
        add(rel);
        
        String valReligion[]={"Select","Hindu","Christian","Muslim","Sikh","Other"};
        religion = new JComboBox(valReligion);
        religion.setBounds(300,140,400,30);
        religion.setBackground(Color.WHITE);
        add(religion);
        
        JLabel category = new JLabel("Category:");
        category.setFont(new Font("Raleway",Font.BOLD,20));
        category.setBounds(100,190,200,30);
        add(category);
        
        String valCategory[]={"Select","General","OBC","SC","ST","Other"};
        caste = new JComboBox(valCategory);
        caste.setBounds(300,190,400,30);
        caste.setBackground(Color.WHITE);
        add(caste);
        
        JLabel income = new JLabel("Income:");
        income.setFont(new Font("Raleway",Font.BOLD,20));
        income.setBounds(100,240,200,30);
        add(income);
        
        String incomecategory[]={"Select","0","< 1,50,000","< 3,50,000","< 5,00,000","Upto 10,00,000"};
        salary = new JComboBox(incomecategory);
        salary.setBounds(300,240,400,30);
        salary.setBackground(Color.WHITE);
        add(salary);
        
        JLabel education = new JLabel("Educational");
        education.setFont(new Font("Raleway",Font.BOLD,20));
        education.setBounds(100,290,200,30);
        add(education);
        
        JLabel qualification = new JLabel("Qualification:");
        qualification.setFont(new Font("Raleway",Font.BOLD,20));
        qualification.setBounds(100,320,200,30);
        add(qualification);
        
        String educationStatus[]={"Select","Non-Graduate","Under Graduate","Post Graduate","Doctarate","Other"};
        educate = new JComboBox(educationStatus);
        educate.setBounds(300,320,400,30);
        educate.setBackground(Color.WHITE);
        add(educate);
              
        JLabel occupation = new JLabel("Occupation:");
        occupation.setFont(new Font("Raleway",Font.BOLD,20));
        occupation.setBounds(100,390,200,30);
        add(occupation);
        
        String occupationStatus[]={"Select","Salaried","Self-Employed","Business","Student","Retired","Other"};
        job = new JComboBox(occupationStatus);
        job.setBounds(300,390,400,30);
        job.setBackground(Color.WHITE);
        add(job);
        
        JLabel pno = new JLabel("Pan Number:");
        pno.setFont(new Font("Raleway",Font.BOLD,20));
        pno.setBounds(100,440,200,30);
        add(pno);
        
        pnoTextField=new JTextField();
        pnoTextField.setFont(new Font("Raleway",Font.BOLD,14));
        pnoTextField.setBounds(300,440,400,30);
        add(pnoTextField);
        
        JLabel aadhar = new JLabel("Aadhar Number:");
        aadhar.setFont(new Font("Raleway",Font.BOLD,20));
        aadhar.setBounds(100,490,200,30);
        add(aadhar);
        
        aadharTextField=new JTextField();
        aadharTextField.setFont(new Font("Raleway",Font.BOLD,14));
        aadharTextField.setBounds(300,490,400,30);
        add(aadharTextField);
        
        JLabel citizen = new JLabel("Senior Citizen:");
        citizen.setFont(new Font("Raleway",Font.BOLD,20));
        citizen.setBounds(100,540,200,30);
        add(citizen);
        
        syes=new JRadioButton("Yes");
        syes.setBounds(300,540,100,30);
        syes.setBackground(Color.WHITE);
        add(syes);
        
        sno=new JRadioButton("No");
        sno.setBounds(450,540,100,30);
        sno.setBackground(Color.WHITE);
        add(sno);
        
        ButtonGroup citizengroup=new ButtonGroup();
        citizengroup.add(syes);
        citizengroup.add(sno);
        
        JLabel exist = new JLabel("Existing Account:");
        exist.setFont(new Font("Raleway",Font.BOLD,20));
        exist.setBounds(100,590,200,30);
        add(exist);
        
        eyes=new JRadioButton("Yes");
        eyes.setBounds(300,590,100,30);
        eyes.setBackground(Color.WHITE);
        add(eyes);
        
        eno=new JRadioButton("No");
        eno.setBounds(450,590,100,30);
        eno.setBackground(Color.WHITE);
        add(eno);
        
        ButtonGroup existgroup=new ButtonGroup();
        existgroup.add(eyes);
        existgroup.add(eno);
        
        next=new JButton("Next");
        next.setBackground(Color.BLACK);
        next.setForeground(Color.WHITE);
        next.setFont(new Font("Raleway",Font.BOLD,14));
        next.setBounds(620,660,80,30);
        next.addActionListener(this);
        add(next);
        
        getContentPane().setBackground(Color.WHITE);
        
        setSize(850,800);
        setLocation(350,10);
        setVisible(true);
    }
    public void actionPerformed(ActionEvent ae){
        String rel=(String)religion.getSelectedItem();
        String category=(String)caste.getSelectedItem();
        String income=(String)salary.getSelectedItem();
        String education=(String)educate.getSelectedItem();
        String occupation=(String)job.getSelectedItem();
        
        String citizen=null;
        if(syes.isSelected()){
            citizen="Yes";
        }else if(sno.isSelected()){
            citizen="No";
        }
        
        String exist=null;
        if(eyes.isSelected()){
            exist="Yes";
        }else if(eno.isSelected()){
            exist="No";
        }
        String pno=pnoTextField.getText();
        String aadhar=aadharTextField.getText();
        
        try{
                Conn c=new Conn();
                String query="insert into signup2 values('"+formno+"', '"+rel+"','"+category+"','"+income+"', '"+education+"', '"+occupation+"', '"+pno+"', '"+aadhar+"', '"+citizen+"', '"+exist+"')";
                c.s.executeUpdate(query);
                setVisible(false);
                new Signup3(formno).setVisible(true);
        }catch (Exception e){
            System.out.println(e);
        }
    }
    public static void main(String args[]){
        new Signup2("");
    }
}
        

