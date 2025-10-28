//UserScreen ฅ^>⩊<^ ฅ

//importwss :33
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

//Create cutesy Class
public class UserScreen extends JFrame implements ActionListener
{
    
    //Create private fields
    private JTextField usernameField;
    private JTextField nameField;
    private JTextField workplaceField;
    private JTextField hometownField;
    private JTextField passwordField;

    //ooo look a constructor, watch out!
    public UserScreen()
    {
        //set the flowww (layout)
        this.getContentPane().setLayout(new FlowLayout());
        this.setLayout(null);

        //Create elements for la menuuuu >w<

        //label stuff!!!!
        //create text b o x for homescreeennn
        JLabel title = new JLabel();
        title.setText("Twatter");
        title.setBounds(200, 0, 200, 150);
        title.setFont(new Font(title.getFont().getName(),title.getFont().getStyle(), 40));

        //boottennsss ⸜(｡˃ ᵕ ˂ )⸝♡
        //create back buttonnnn!!! (*ᴗ͈ˬᴗ͈)ꕤ*.ﾟ
        JButton back = new JButton();
        back.setText("Back");
        back.addActionListener(this);
        back.setBounds(450, 50, 100, 50);
        back.setLayout(null);

        //add text to frammmeee ૮ ˶ᵔ ᵕ ᵔ˶ ა
        add(title);

        //add boottenns to frameee (⸝⸝> ᴗ•⸝⸝)
        add(back);
        
        //WILL HAVE TO REVIST WITH SOMEONE TO GET THE DATA TO MATCH
        //Add text for all user account informatino
        //Create text for username
        JLabel username = new JLabel();
        username.setText("Username: ");
        username.setBounds(100, 200, 300, 50);
        username.setFont(new Font(username.getFont().getName(),username.getFont().getStyle(), 20));

        //Create text for name
        JLabel name = new JLabel();
        name.setText("Name: ");
        name.setBounds(100, 250, 300, 50);
        name.setFont(new Font(name.getFont().getName(),name.getFont().getStyle(), 20));

        //Create text for workplace
        JLabel workplace = new JLabel();
        workplace.setText("Workplace: ");
        workplace.setBounds(100, 300, 300, 50);
        workplace.setFont(new Font(workplace.getFont().getName(),workplace.getFont().getStyle(), 20));

        //Create text for hometown
        JLabel hometown = new JLabel();
        hometown.setText("Hometown: ");
        hometown.setBounds(100, 350, 300, 50);
        hometown.setFont(new Font(hometown.getFont().getName(),hometown.getFont().getStyle(), 20));

        //create text for password
        JLabel password = new JLabel();
        password.setText("Password: ");
        password.setBounds(100, 400, 300, 50);
        password.setFont(new Font(hometown.getFont().getName(),hometown.getFont().getStyle(), 20));
        
        //add all to frame
        add(username);
        add(name);
        add(workplace);
        add(hometown);
        add(password);

        /////////////
        
        //SET TEXTS NEEDED LATER
        //Create text fields
        usernameField = new JTextField("USERNAME", 16);
        usernameField.setBounds(250, 200, 150, 50);

        nameField = new JTextField("FULLNAME", 16);
        nameField.setBounds(250, 250, 150, 50);
        
        workplaceField = new JTextField("WORKPLACE", 16);
        workplaceField.setBounds(250, 300, 150, 50);

        hometownField = new JTextField("HOMETOWN", 16);
        hometownField.setBounds(250, 350, 150, 50);

        passwordField = new JTextField("PASSWORD", 16);
        passwordField.setBounds(250, 400, 150, 50);

        //add all text fields to frame
        add(usernameField);
        add(nameField);
        add(workplaceField);
        add(hometownField);
        add(passwordField);

        //Create button which confirms update
        JButton confirm = new JButton();
        confirm.setText("Confirm Updates");
        confirm.addActionListener(this);
        confirm.setBounds(250, 500, 150, 50);
        confirm.setLayout(null);

        add(confirm);

    }


    //super duper cool action listennnerr!!
    @Override
    public void actionPerformed(ActionEvent ae)
    {
        //Codeeeee for button action (damm these buttons get more action than you do)
        //CREATE FUNCTIONALLITY FOR GOING TO NEXT MENU
    }

    //sneaky little method to draw + display the itty bitty UserScreen
    public static void displayGUI()
    {
        //Create a new frame
        JFrame frame = new UserScreen();
        
        //Display frame
        frame.pack();
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        frame.setSize(600,600);
        frame.setTitle("Twatter");
    }

    //Run UwU (dun dun dun dun dun)
    public static void main(String[] args)
    {
        javax.swing.SwingUtilities.invokeLater(new Runnable()
        {
            public void run()
            {
                displayGUI();
            }
        });
    }

}