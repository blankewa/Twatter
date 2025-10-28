//LoginScreen (｡- .•)

//importwss :33
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;



//Uh oh classy wassy
public class SignUpScreen extends JFrame implements ActionListener
{


    //Create variables for JComponentsa
    private JTextField name;
    private JTextField password;

    //Create varibles for errors
    private JLabel emptyString;

    //constwucta
    public SignUpScreen()
    {
        //set the flowww (˶ ˘ ³˘)ˆᵕ ˆ˶)
        this.getContentPane().setLayout(new FlowLayout());
        this.setLayout(null);

        //elelelelelements
        //create text b o x for Signup screennn
        JLabel title = new JLabel();
        title.setText("Twatter");
        title.setBounds(200, 50, 200, 150);
        title.setFont(new Font(title.getFont().getName(),title.getFont().getStyle(), 40));

        //Creatteeee booten ( ;´ - `;)
        JButton login = new JButton();
        login.setText("Sign Up");
        login.addActionListener(this);
        login.setBounds(225, 500, 100, 50);
        login.setLayout(null);

        //Create Sign Up Button
        JButton signUp = new JButton();
        signUp.setText("Login");
        signUp.addActionListener(this);
        signUp.setBounds(450, 25, 100, 25);
        signUp.setLayout(null);

        //Create text fwield for name
        name = new JTextField("Enter Username wanting to Use", 16);
        name.setBounds(200, 200, 150, 50);

        //Create text fwield for password
        password = new JTextField("Enter Password wanting to Use", 16);
        password.setBounds(200, 250, 150, 50);

        //creta text field for hometown
        JTextField hometown = new JTextField("Enter Hometown", 16);
        hometown.setBounds(200, 300, 150, 50);

        //create text field for currentWorkplace
        JTextField currentWorkplace = new JTextField("Enter Current Workplace", 16);
        currentWorkplace.setBounds(200, 350, 150, 50);

        //create text field for full name
        JTextField fullName = new JTextField("Enter Full Name", 16);
        fullName.setBounds(200, 400, 150, 50);


        //add shit to frame /ᐠ > ˕ <マ ₊˚⊹♡
        add(title);
        add(login);
        add(name);
        add(password);
        add(signUp);
        add(hometown);
        add(currentWorkplace);
        add(fullName);

        //Create error text
        JLabel emptyString = new JLabel();
        emptyString.setText("String cannot be Empty");
        emptyString.setBounds(200,450,200,100);
        emptyString.setForeground(Color.RED);

        //Add errors
        add(emptyString);
        
        //Hide Errors
        emptyString.setVisible(false);
    }


    //actionnssss ( ˶ˆᗜˆ˵ )
    @Override
    public void actionPerformed(ActionEvent ae)
    {
        System.out.println("Action Performed");
        
        String action = ae.getActionCommand();

        //Check if Login button pressed
        if (action.equals("Sign Up"))
        {
            //Print to the Console that Login button is pressed
            System.out.println("Login Button pressed: " + name.getText() + password.getText());
            
            //Store as varibles
            String inputtedName = name.getText();
            String inputtedPassword = password.getText();
            String inputtedHometown = name.getText();
            String inputtedCurrentWorkplace = name.getText();
            
            //Basic Verification to check if text is actually there
            if (inputtedName.isEmpty() || inputtedPassword.isEmpty() || inputtedHometown.isEmpty() || inputtedCurrentWorkplace.isEmpty())
            {
                //display the error
                emptyString.setVisible(true);
            }

            //CONNECT TO HAMISHS USER SHIT FOR VERIFICIATION BEFORE LETTING LOSE WITH HOMESCREEN
        }

        //Add button action for when sign up button pressed
        if (action.equals("Login"))
        {
            System.out.println("Login button pressed");

            //makie go loginscwiee
            LoginScreen.displayGUI();
            this.dispose();
        }
    }

    //draww!!! (˵ ¬ᴗ¬˵)
    public static void displayGUI()
    {
        //Create a new frame
        JFrame frame = new SignUpScreen();
        
        //Display frame
        frame.pack();
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        frame.setSize(600,600);
        frame.setTitle("Twatter");
    }
}